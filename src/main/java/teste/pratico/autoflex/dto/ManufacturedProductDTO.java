package teste.pratico.autoflex.dto;

import java.math.BigDecimal;

public class ManufacturedProductDTO {
    public String productName;
    public int quantityToProduce;
    public BigDecimal subtotalValue;

    public ManufacturedProductDTO() {}

    public ManufacturedProductDTO(String productName, int quantityToProduce, BigDecimal subtotalValue) {
        this.productName = productName;
        this.quantityToProduce = quantityToProduce;
        this.subtotalValue = subtotalValue;
    }
}