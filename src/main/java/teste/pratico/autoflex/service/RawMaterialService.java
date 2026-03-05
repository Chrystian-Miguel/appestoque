package teste.pratico.autoflex.service;

import jakarta.enterprise.context.ApplicationScoped;
import teste.pratico.autoflex.model.RawMaterialModel;

import java.util.List;

@ApplicationScoped
public class RawMaterialService {

    public RawMaterialModel createRawMaterial(RawMaterialModel rawMaterialModel) {

        RawMaterialModel.persist(rawMaterialModel);
        return rawMaterialModel;

    }

    public  RawMaterialModel findRawMaterial(String name) {
        return RawMaterialModel
                .find("name", name)
                .firstResult();
    }


    public List<RawMaterialModel> findAll(Integer page, Integer pageSize) {

        return RawMaterialModel.findAll().page(page, pageSize).list();
    }
}
