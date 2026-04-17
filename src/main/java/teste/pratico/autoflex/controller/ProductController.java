package teste.pratico.autoflex.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import teste.pratico.autoflex.dto.ProductDTO;
import teste.pratico.autoflex.service.ProductService;

import java.util.UUID;

@Path("/product")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @POST
    public Response createProduct(ProductDTO productDTO) {
        return Response.ok(productService.createProduct(productDTO)).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateProduct(@PathParam("id") UUID id, ProductDTO productDTO) {
        return Response.ok(productService.updateProduct(id, productDTO)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteProduct(@PathParam("id") UUID id) {
        String mensagem = productService.deleteProduct(id);
        return Response.ok(mensagem).build();
    }

    @GET
    public Response findAll(@QueryParam("page") @DefaultValue("0") Integer page,
                            @QueryParam("pageSize") @DefaultValue("10") Integer pageSize) {
        return Response.ok(productService.findAll(page, pageSize)).build();
    }

    @GET
    @Path("/search")
    public Response findProduct(@QueryParam("name") String name) {
        return Response.ok(productService.findProduct(name)).build();
    }
    @GET
    @Path("/{name}/products")
    public Response getProductsByRawMaterial(@PathParam("name") String name) {
        return Response.ok(productService.findProductsByRawMaterial(name)).build();

    }

    @GET
    @Path("/calculate-production")
    public Response calculate() {
        return Response.ok(productService.calculateMaxProduction()).build();
    }
}
