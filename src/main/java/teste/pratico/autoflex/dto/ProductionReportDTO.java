package teste.pratico.autoflex.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductionReportDTO {
    public List<ManufacturedProductDTO> manufacturedProducts = new ArrayList<>();
    public BigDecimal totalEstimatedValue = BigDecimal.ZERO;
}