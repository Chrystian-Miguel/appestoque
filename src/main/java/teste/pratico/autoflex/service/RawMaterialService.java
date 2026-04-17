package teste.pratico.autoflex.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import teste.pratico.autoflex.dto.*;
import teste.pratico.autoflex.exception.proudctException.ProductError;
import teste.pratico.autoflex.exception.rawMaterialException.RawMaterialError;
import teste.pratico.autoflex.mapper.RawMaterialMapper;
import teste.pratico.autoflex.model.ProductModel;
import teste.pratico.autoflex.model.ProductRawMaterialModel;
import teste.pratico.autoflex.model.RawMaterialModel;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@ApplicationScoped
public class RawMaterialService {

    @Inject
    RawMaterialMapper rawMaterialMapper;


    @Transactional
    public RawMaterialResponseDTO createRawMaterial(RawMaterialDTO dto) {

        RawMaterialModel rawMaterialExists = RawMaterialModel
                .find("UPPER(name)", dto.name.trim().toUpperCase())
                .firstResult();
        if (rawMaterialExists != null) {
            throw new RawMaterialError("A Raw Material with the name '" + dto.name + "' is already registered!");
        }

        RawMaterialModel rawMaterialModel = new RawMaterialModel();
        rawMaterialModel.name = dto.name;
        rawMaterialModel.stockQuantity = dto.stockQuantity;

        rawMaterialModel.persist();
        return rawMaterialMapper.toDTO(rawMaterialModel);

    }


    @Transactional
    public RawMaterialResponseDTO updateRawMaterial(UUID id, RawMaterialDTO dto) {
        RawMaterialModel rawMaterialModel = RawMaterialModel.findById(id);
        if (rawMaterialModel == null) {
            throw new RawMaterialError("Product not found");
        }

        rawMaterialModel.name = dto.name.trim();
        rawMaterialModel.stockQuantity = dto.stockQuantity;

        return  rawMaterialMapper.toDTO(rawMaterialModel);
    }

    @Transactional
    public String deleteRawMaterial(UUID id, boolean forceDelete) {
        RawMaterialModel rawMaterial = RawMaterialModel.findById(id);
        if (rawMaterial == null) {
            throw new RawMaterialError("Raw Material not found");
        }

        List<ProductRawMaterialModel> links = ProductRawMaterialModel.list("rawMaterial.id", id);

        if (!links.isEmpty()) {
            if (!forceDelete) {
                List<String> productNames = links.stream()
                        .map(link -> link.product.name)
                        .distinct()
                        .collect(Collectors.toList());

                throw new ProductError("This raw material is linked to the following products: "
                        + String.join(", ", productNames)
                        + ". Send force=true to confirm deletion.");


            } else {
                for (ProductRawMaterialModel link : links) {
                    link.delete();
                }
            }
        }

        rawMaterial.delete();

        return "Raw material deleted successfully";
    }

    public List<RawMaterialResponseDTO> findAll(Integer page, Integer pageSize) {

        List<RawMaterialModel> rawMaterialModels = RawMaterialModel
                .findAll()
                .page(page, pageSize)
                .list();

        return rawMaterialModels
                .stream()
                .map(rawMaterialMapper::toDTO)
                .collect(Collectors.toList());
    }


    public RawMaterialResponseDTO findRawMaterial(String name) {

        RawMaterialModel rawMaterialModel  = RawMaterialModel
                .find("UPPER(name)", name.trim().toUpperCase()).firstResult();


        return rawMaterialMapper.toDTO(rawMaterialModel);


    }

    public List<RawMaterialResponseDTO> findRawMaterialsByProduct(String productName) {
                List<ProductRawMaterialModel> links = ProductRawMaterialModel.list(
                "UPPER(product.name)",
                productName.trim().toUpperCase()
        );
        if (links.isEmpty()) {
            throw new RawMaterialError ("No raw materials found for the product: " + productName);
        }

        return links.stream()
                .map(link -> rawMaterialMapper.toDTO(link.rawMaterial))
                .collect(Collectors.toList());
    }

}
