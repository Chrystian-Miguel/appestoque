package teste.pratico.autoflex.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;


@Entity
@Table(name = "raw_material")
public class RawMaterialModel extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(nullable = false, length = 100)
    public String name;

    @Column(name = "stock_quantity", nullable = false, precision = 10, scale = 2)
    public BigDecimal stockQuantity;


}