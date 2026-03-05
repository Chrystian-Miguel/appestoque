package teste.pratico.autoflex.mapper;
import jakarta.enterprise.context.ApplicationScoped;
import teste.pratico.autoflex.dto.ProductRawMaterialResponseDTO;
import teste.pratico.autoflex.dto.ProductResponseDTO;
import teste.pratico.autoflex.model.ProductModel;
import teste.pratico.autoflex.model.ProductRawMaterialModel;

import java.util.ArrayList;

@ApplicationScoped
public class ProductMapper {

    public ProductResponseDTO toDTO(ProductModel model) {
        if (model == null) {
            return null;
        }

        ProductResponseDTO dto = new ProductResponseDTO();
        dto.id = model.id;
        dto.name = model.name;
        dto.price = model.price;
        dto.materialsRequired = new ArrayList<>();

        if (model.materialsRequired != null) {
            for (ProductRawMaterialModel item : model.materialsRequired) {
                ProductRawMaterialResponseDTO itemDto = new ProductRawMaterialResponseDTO();
                itemDto.id = item.id;
                itemDto.quantityRequired = item.quantityRequired;
                if (item.rawMaterial != null) {
                    itemDto.rawMaterialName = item.rawMaterial.name;
                }
                dto.materialsRequired.add(itemDto);
            }
        }
        return dto;
    }
}