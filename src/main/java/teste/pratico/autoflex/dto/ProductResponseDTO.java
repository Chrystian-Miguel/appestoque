package teste.pratico.autoflex.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class ProductResponseDTO {
    public UUID id;
    public String name;
    public BigDecimal price;
    public List<ProductRawMaterialResponseDTO> materialsRequired;
}
