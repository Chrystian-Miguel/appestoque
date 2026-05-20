package teste.pratico.autoflex.service;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.panache.mock.PanacheMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import teste.pratico.autoflex.dto.ProductionReportDTO;
import teste.pratico.autoflex.model.ProductModel;
import teste.pratico.autoflex.model.ProductRawMaterialModel;
import teste.pratico.autoflex.model.RawMaterialModel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@QuarkusTest
public class ProductServiceTest {

    @Inject
    ProductService productService;

    @Test
    @DisplayName("Deve calcular produção priorizando lucro usando Mockito em cadeia")
    void testCalculateProductionWithMocks() {

        PanacheMock.mock(ProductModel.class);
        PanacheMock.mock(RawMaterialModel.class);


        RawMaterialModel madeira = new RawMaterialModel();
        madeira.id = UUID.randomUUID();
        madeira.name = "Madeira";
        madeira.stockQuantity = new BigDecimal("3.0");

        ProductModel sofa = new ProductModel();
        sofa.name = "Sofá";
        sofa.price = new BigDecimal("1000.0");
        sofa.materialsRequired = new ArrayList<>();

        ProductRawMaterialModel linkSofa = new ProductRawMaterialModel();
        linkSofa.rawMaterial = madeira;
        linkSofa.quantityRequired = new BigDecimal("2.0");
        sofa.materialsRequired.add(linkSofa);

        ProductModel cadeira = new ProductModel();
        cadeira.name = "Cadeira";
        cadeira.price = new BigDecimal("500.0");
        cadeira.materialsRequired = new ArrayList<>();

        ProductRawMaterialModel linkCadeira = new ProductRawMaterialModel();
        linkCadeira.rawMaterial = madeira;
        linkCadeira.quantityRequired = new BigDecimal("1.0");
        cadeira.materialsRequired.add(linkCadeira);




        PanacheQuery<?> queryMock = Mockito.mock(PanacheQuery.class);


        Mockito.when(ProductModel.find("order by price desc")).thenReturn((PanacheQuery) queryMock);


        Mockito.when(queryMock.list()).thenReturn((List) List.of(sofa, cadeira));


        Mockito.when(RawMaterialModel.listAll()).thenReturn(List.of(madeira));


        ProductionReportDTO report = productService.calculateMaxProduction();


        Assertions.assertEquals(new BigDecimal("1500.0"), report.totalEstimatedValue);
        Assertions.assertEquals(2, report.manufacturedProducts.size());
        Assertions.assertEquals("Sofá", report.manufacturedProducts.get(0).productName);
        Assertions.assertEquals(1, report.manufacturedProducts.get(0).quantityToProduce);
    }
}