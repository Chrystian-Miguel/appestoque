package teste.pratico.autoflex.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
@Schema
public class ProductResponseDTO {
    public UUID id;
    public String name;
    public BigDecimal price;
    public List<ProductRawMaterialResponseDTO> materialsRequired;
}
