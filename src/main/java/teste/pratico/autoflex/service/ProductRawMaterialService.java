package teste.pratico.autoflex.service;

import jakarta.enterprise.context.ApplicationScoped;
import teste.pratico.autoflex.model.RawMaterialModel;

import java.util.List;

@ApplicationScoped
public class ProductRawMaterialService {



    public List<RawMaterialModel> findAll(Integer page, Integer pageSize){

        return RawMaterialModel.findAll().page(page, pageSize).list();
    }
}
