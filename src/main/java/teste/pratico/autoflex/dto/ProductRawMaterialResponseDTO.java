package teste.pratico.autoflex.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.UUID;
@Schema
public class ProductRawMaterialResponseDTO {
    public UUID id;
    public String rawMaterialName;
    public BigDecimal quantityRequired;
}
