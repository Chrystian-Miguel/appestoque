package teste.pratico.autoflex.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import teste.pratico.autoflex.dto.ProductDTO;
import teste.pratico.autoflex.dto.ProductRawMaterialDTO;
import teste.pratico.autoflex.dto.ProductResponseDTO;
import teste.pratico.autoflex.mapper.ProductMapper;
import teste.pratico.autoflex.model.ProductModel;
import teste.pratico.autoflex.model.ProductRawMaterialModel;
import teste.pratico.autoflex.model.RawMaterialModel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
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

        ProductModel product = new ProductModel();
        product.name = dto.name;
        product.price = dto.price;
        product.materialsRequired = new ArrayList<>();

        if (dto.materialsRequired != null) {
            for (ProductRawMaterialDTO itemDto : dto.materialsRequired) {

                if (itemDto.rawMaterialName == null || itemDto.rawMaterialName.isBlank()) {
                    throw new IllegalArgumentException("The name of the raw material is required.");
                }

                ProductRawMaterialModel itemModel = new ProductRawMaterialModel();
                itemModel.product = product;
                itemModel.quantityRequired = itemDto.quantityRequired;

                RawMaterialModel existingMaterial = RawMaterialService.findRawMaterial(itemDto.rawMaterialName);

                if ( existingMaterial!= null) {
                    itemModel.rawMaterial = existingMaterial;
                } else {
                    RawMaterialModel newMaterial = new RawMaterialModel();
                    newMaterial.name = itemDto.rawMaterialName;
                    newMaterial.stockQuantity = BigDecimal.ZERO;
                    newMaterial.persist();
                    itemModel.rawMaterial = newMaterial;
                }
                product.materialsRequired.add(itemModel);
            }
        }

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

        if (dto.materialsRequired != null) {
            for (ProductRawMaterialDTO itemDto : dto.materialsRequired) {
                if (itemDto.rawMaterialName == null || itemDto.rawMaterialName.isBlank()) {
                    throw new IllegalArgumentException("The name of the raw material is required.");
                }

                ProductRawMaterialModel itemModel = new ProductRawMaterialModel();
                itemModel.product = product;
                itemModel.quantityRequired = itemDto.quantityRequired;

                RawMaterialModel existingMaterial = RawMaterialService.findRawMaterial(itemDto.rawMaterialName);

                if ( existingMaterial!= null) {
                    itemModel.rawMaterial = existingMaterial;
                } else {
                    RawMaterialModel newMaterial = new RawMaterialModel();
                    newMaterial.name = itemDto.rawMaterialName;
                    newMaterial.stockQuantity = BigDecimal.ZERO;
                    newMaterial.persist();
                    itemModel.rawMaterial = newMaterial;
                }
                product.materialsRequired.add(itemModel);
            }
        }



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








}


