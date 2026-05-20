package teste.pratico.autoflex.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import teste.pratico.autoflex.dto.ProductDTO;
import teste.pratico.autoflex.dto.RawMaterialDTO;
import teste.pratico.autoflex.model.RawMaterialModel;
import teste.pratico.autoflex.service.RawMaterialService;

import java.util.UUID;

@Path("/product/raw")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RawMaterialController {




        private RawMaterialService  rawMaterialService;

        public RawMaterialController(RawMaterialService rawMaterialService) {
            this.rawMaterialService = rawMaterialService;


        }





    @POST
    public Response createRawMaterial(RawMaterialDTO rawMaterialDTO) {


        return Response.ok(rawMaterialService.createRawMaterial(rawMaterialDTO)).build();
    }



    @PUT
    @Path("/{id}")
    public Response updateRawMaterial(@PathParam("id") UUID id, RawMaterialDTO rawMaterialDTO) {
        return Response.ok(rawMaterialService.updateRawMaterial(id, rawMaterialDTO)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteRawMaterial(@PathParam("id") UUID id, @QueryParam("force") @DefaultValue("false") boolean force) {

        String message = rawMaterialService.deleteRawMaterial(id, force);

        return Response.ok(message).build();
    }

    @GET
    public Response findAll(@QueryParam("page") @DefaultValue("0") Integer page,
                            @QueryParam("pageSize") @DefaultValue("10") Integer pageSize) {
        return Response.ok(rawMaterialService.findAll(page, pageSize)).build();
    }

    @GET
    @Path("/search")
    public Response findRawMaterial(@QueryParam("name") String name) {
        return Response.ok(rawMaterialService.findRawMaterial(name)).build();
    }

    @GET
    @Path("/{name}/raw-materials")
    public Response getRawMaterialsByProduct(@PathParam("name") String name) {
        return Response.ok(rawMaterialService.findRawMaterialsByProduct(name)).build();
    }


}
