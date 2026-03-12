package teste.pratico.autoflex.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import teste.pratico.autoflex.dto.ProductDTO;
import teste.pratico.autoflex.dto.ProductRawMaterialDTO;
import teste.pratico.autoflex.dto.ProductResponseDTO;
import teste.pratico.autoflex.exception.ProductError;
import teste.pratico.autoflex.exception.RawMaterialError;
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

        ProductModel productExists = ProductModel.find("name", dto.name).firstResult();
        if (productExists != null) {
            throw new ProductError("A product with the name '" + dto.name + "' is already registered!");

        }

        ProductModel product = new ProductModel();
        product.name = dto.name;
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
            throw new WebApplicationException("Product not found", 404);
        }

        product.name = dto.name;
        product.price = dto.price;

        product.materialsRequired.clear();

        processRawMaterials(dto.materialsRequired, product);



        return  productMapper.toDTO(product);
    }

    @Transactional
    public void deleteProduct(UUID id) {
        boolean deleted = ProductModel.deleteById(id);
        if (!deleted) {
            throw new WebApplicationException("Product not found", 404);
        }
    }





    public List<ProductResponseDTO> findAllLAZY(Integer page, Integer pageSize) {
        List<ProductModel> products = ProductModel
                .findAll()
                .page(page, pageSize)
                .list();
        return products
                .stream()
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProductResponseDTO> findAll(Integer page, Integer pageSize) {
        List<ProductModel> products = ProductModel
                .find("SELECT DISTINCT p FROM ProductModel p " +
                        "LEFT JOIN FETCH p.materialsRequired m " +
                        "LEFT JOIN FETCH m.rawMaterial")
                .page(page, pageSize)
                .list();

        return products
                .stream()
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }






    private void processRawMaterials(List<ProductRawMaterialDTO> materialsDtoList, ProductModel product) {


        if (materialsDtoList == null || materialsDtoList.isEmpty()) {
            throw new ProductError("unnamed product or unnamed material");
        }
        long nomesUnicos = materialsDtoList.stream()
                .map(dto -> dto.rawMaterialName)
                .filter(name -> name != null && !name.isBlank())
                .distinct()
                .count();

        if (nomesUnicos < materialsDtoList.size()) {

            throw new RawMaterialError("The recipe contains duplicate raw materials. Please consolidate them");
        }

        List<String> rawMaterialNames = materialsDtoList.stream()
                .map(dto -> dto.rawMaterialName.toUpperCase())
                .filter(name -> name != null && !name.isBlank())
                .toList();

        List<RawMaterialModel> existingMaterialsList = RawMaterialModel.list(" UPPER(name) IN ?1", rawMaterialNames);


        Map<String, RawMaterialModel> existingMaterialsMap = existingMaterialsList.stream()
                .collect(Collectors.toMap(m -> m.name.toUpperCase(), m -> m));


        for (ProductRawMaterialDTO itemDto : materialsDtoList) {
            if (itemDto.rawMaterialName == null || itemDto.rawMaterialName.isBlank()) {
                throw new IllegalArgumentException("The name of the raw material is required.");
            }

            ProductRawMaterialModel itemModel = new ProductRawMaterialModel();
            itemModel.product = product;
            itemModel.quantityRequired = itemDto.quantityRequired;

            String searchKey = itemDto.rawMaterialName.toUpperCase();
            RawMaterialModel existingMaterial = existingMaterialsMap.get(searchKey);

            if (existingMaterial != null) {

                System.out.println("======> ACHOU NO MAPA: " + existingMaterial.name + " | ID: " + existingMaterial.id);
                itemModel.rawMaterial = RawMaterialModel.findById(existingMaterial.id);

            } else {
                System.out.println("======> NÃO ACHOU, VAI CRIAR UM NOVO: " + itemDto.rawMaterialName);
                RawMaterialModel newMaterial = new RawMaterialModel();
                newMaterial.name = itemDto.rawMaterialName;
                newMaterial.stockQuantity = BigDecimal.ZERO;
                newMaterial.persistAndFlush();

                existingMaterialsMap.put(newMaterial.name, newMaterial);

                itemModel.rawMaterial = newMaterial;
            }

            product.materialsRequired.add(itemModel);
        }
    }


}


