package teste.pratico.autoflex.exception.rawMaterialException;


import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;


import java.util.HashMap;
import java.util.Map;

@Provider
public class RawMaterialErrorHandler implements ExceptionMapper<RawMaterialError>  {

    @Override
    public Response toResponse(RawMaterialError exception) {

        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "Bad Request");
        errorResponse.put("message", exception.getMessage());

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(errorResponse)
                .build();
    }
}