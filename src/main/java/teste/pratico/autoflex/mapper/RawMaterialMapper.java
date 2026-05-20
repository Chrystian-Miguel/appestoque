package teste.pratico.autoflex.mapper;



import jakarta.enterprise.context.ApplicationScoped;
import teste.pratico.autoflex.dto.RawMaterialDTO;
import teste.pratico.autoflex.dto.RawMaterialResponseDTO;
import teste.pratico.autoflex.model.RawMaterialModel;

@ApplicationScoped
public class RawMaterialMapper  {


    public RawMaterialResponseDTO toDTO(RawMaterialModel model) {
        if (model == null) {
            return null;
        }
        RawMaterialResponseDTO dto = new RawMaterialResponseDTO();
        dto.id = model.id;
        dto.name = model.name;
        dto.stockQuantity = model.stockQuantity;
        return dto;
    }

}
