package teste.pratico.autoflex.dto;

import java.math.BigDecimal;
import java.util.List;

public class ProductDTO {
    public String name;
    public BigDecimal price;
    public List<ProductRawMaterialDTO> materialsRequired;
}
