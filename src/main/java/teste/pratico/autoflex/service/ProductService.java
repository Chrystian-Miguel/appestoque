package teste.pratico.autoflex.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import teste.pratico.autoflex.dto.*;
import teste.pratico.autoflex.exception.proudctException.ProductError;
import teste.pratico.autoflex.exception.rawMaterialException.RawMaterialError;
import teste.pratico.autoflex.mapper.ProductMapper;
import teste.pratico.autoflex.model.ProductModel;
import teste.pratico.autoflex.model.ProductRawMaterialModel;
import teste.pratico.autoflex.model.RawMaterialModel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@ApplicationScoped
public class ProductService {

    @Inject
    ProductMapper productMapper;
    @Inject
    RawMaterialService RawMaterialService;


    @Transactional
    public ProductResponseDTO createProduct(ProductDTO dto) {

        ProductModel productExists = ProductModel.find("UPPER(name)", dto.name.trim().toUpperCase()).firstResult();
        if (productExists != null) {
            throw new ProductError("A product with the name '" + dto.name + "' is already registered!");

        }

        ProductModel product = new ProductModel();
        product.name = dto.name.trim();
        product.price = dto.price;
        product.materialsRequired = new ArrayList<>();

        processRawMaterials(dto.materialsRequired, product);

        product.persist();
        return productMapper.toDTO(product);
    }


    @Transactional
    public ProductResponseDTO updateProduct(UUID id, ProductDTO dto) {
        ProductModel product = ProductModel.findById(id);
        if (product == null) {
            throw new ProductError("Product not found");
        }

        product.name = dto.name.trim();
        product.price = dto.price;

        product.materialsRequired.clear();

        processRawMaterials(dto.materialsRequired, product);


        return productMapper.toDTO(product);
    }

    @Transactional
    public String deleteProduct(UUID id) {
        boolean deleted = ProductModel.deleteById(id);
        if (!deleted) {
            throw new ProductError("Product not found");
        }
        return "Raw Material deleted successfully";
    }


    public List<ProductResponseDTO> findAllLAZY(Integer page, Integer pageSize) {
        List<ProductModel> products = ProductModel.findAll().page(page, pageSize).list();
        return products.stream().map(productMapper::toDTO).collect(Collectors.toList());
    }

    public List<ProductResponseDTO> findAll(Integer page, Integer pageSize) {
        List<ProductModel> products = ProductModel.find("SELECT DISTINCT p FROM ProductModel p " + "LEFT JOIN FETCH p.materialsRequired m " + "LEFT JOIN FETCH m.rawMaterial").page(page, pageSize).list();

        return products.stream().map(productMapper::toDTO).collect(Collectors.toList());
    }

    public ProductResponseDTO findProduct(String name) {

        ProductModel productModel = ProductModel.find("UPPER(name)", name.trim().toUpperCase()).firstResult();


        return productMapper.toDTO(productModel);


    }

    public List<ProductResponseDTO> findProductsByRawMaterial(String rawMaterialName) {
        List<ProductRawMaterialModel> links = ProductRawMaterialModel.list("UPPER(rawMaterial.name)", rawMaterialName.trim().toUpperCase());
        if (links.isEmpty()) {
            throw new ProductError("No products found using the raw material: " + rawMaterialName);
        }

        return links.stream().map(link -> productMapper.toDTO(link.product)).collect(Collectors.toList());
    }


    private void processRawMaterials(List<ProductRawMaterialDTO> materialsDtoList, ProductModel product) {


        if (materialsDtoList == null || materialsDtoList.isEmpty()) {
            throw new ProductError("unnamed product or unnamed material");
        }
        long nomesUnicos = materialsDtoList.stream().filter(dto -> dto.rawMaterialName != null && !dto.rawMaterialName.isBlank()).map(dto -> dto.rawMaterialName.trim().toUpperCase()).distinct().count();
        if (nomesUnicos < materialsDtoList.size()) {

            throw new RawMaterialError("The recipe contains duplicate raw materials. Please consolidate them");
        }

        List<String> rawMaterialNames = materialsDtoList.stream().filter(dto -> dto.rawMaterialName != null && !dto.rawMaterialName.isBlank()).map(dto -> dto.rawMaterialName.trim().toUpperCase()).toList();

        List<RawMaterialModel> existingMaterialsList = RawMaterialModel.list(" UPPER(name) IN ?1", rawMaterialNames);


        Map<String, RawMaterialModel> existingMaterialsMap = existingMaterialsList.stream().collect(Collectors.toMap(m -> m.name.trim().toUpperCase(), m -> m));

        for (ProductRawMaterialDTO itemDto : materialsDtoList) {
            if (itemDto.rawMaterialName == null || itemDto.rawMaterialName.isBlank()) {
                throw new IllegalArgumentException("The name of the raw material is required.");
            }

            ProductRawMaterialModel itemModel = new ProductRawMaterialModel();
            itemModel.product = product;
            itemModel.quantityRequired = itemDto.quantityRequired;

            String searchKey = itemDto.rawMaterialName.trim().toUpperCase();
            RawMaterialModel existingMaterial = existingMaterialsMap.get(searchKey);

            if (existingMaterial != null) {

                System.out.println("======> ACHOU NO MAPA: " + existingMaterial.name + " | ID: " + existingMaterial.id);
                itemModel.rawMaterial = RawMaterialModel.findById(existingMaterial.id);

            } else {
                System.out.println("======> NÃO ACHOU, VAI CRIAR UM NOVO: " + itemDto.rawMaterialName);
                RawMaterialModel newMaterial = new RawMaterialModel();
                newMaterial.name = itemDto.rawMaterialName.trim();
                newMaterial.stockQuantity = BigDecimal.ZERO;
                newMaterial.persistAndFlush();

                existingMaterialsMap.put(searchKey, newMaterial);

                itemModel.rawMaterial = newMaterial;
            }

            product.materialsRequired.add(itemModel);
        }
    }


    public ProductionReportDTO calculateMaxProduction() {
        ProductionReportDTO report = new ProductionReportDTO();

        List<ProductModel> products = ProductModel.find("order by price desc").list();

        List<RawMaterialModel> allMaterials = RawMaterialModel.listAll();
        Map<UUID, java.math.BigDecimal> virtualStock = allMaterials.stream().collect(Collectors.toMap(m -> m.id, m -> m.stockQuantity));

        for (ProductModel product : products) {

            int maxPossibleForThisProduct = Integer.MAX_VALUE;

            for (var item : product.materialsRequired) {

                java.math.BigDecimal available = virtualStock.get(item.rawMaterial.id);

                if (available == null) available = java.math.BigDecimal.ZERO;

                int possibleWithThisMaterial = available.divide(item.quantityRequired, 0, java.math.RoundingMode.FLOOR).intValue();

                if (possibleWithThisMaterial < maxPossibleForThisProduct) {

                    maxPossibleForThisProduct = possibleWithThisMaterial;

                }
            }

            if (maxPossibleForThisProduct > 0) {
                for (var item : product.materialsRequired) {
                    java.math.BigDecimal consumed = item.quantityRequired.multiply(new java.math.BigDecimal(maxPossibleForThisProduct));
                    virtualStock.put(item.rawMaterial.id, virtualStock.get(item.rawMaterial.id).subtract(consumed));
                }

                java.math.BigDecimal subtotal = product.price.multiply(new java.math.BigDecimal(maxPossibleForThisProduct));

                report.manufacturedProducts.add(new ManufacturedProductDTO(product.name, maxPossibleForThisProduct, subtotal));
                report.totalEstimatedValue = report.totalEstimatedValue.add(subtotal);
            }
        }

        return report;
    }


}


