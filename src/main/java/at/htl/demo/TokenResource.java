package at.htl.demo;

import java.util.LinkedHashMap;
import java.util.Map;

import io.quarkus.oidc.AccessTokenCredential;
import io.quarkus.oidc.IdToken;
import io.quarkus.oidc.RefreshToken;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.jwt.JsonWebToken;

@Path("/tokens")
@Authenticated
public class TokenResource {

    @Inject
    @IdToken
    JsonWebToken idToken;

    @Inject
    JsonWebToken accessToken;

    @Inject
    AccessTokenCredential accessTokenCredential;

    @Inject
    RefreshToken refreshToken;

    // Teaching example: a real app would NOT hand its tokens to the browser like this
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Map<String, Object> tokens() {
        var result = new LinkedHashMap<String, Object>();
        result.put("access_token", accessTokenCredential.getToken());
        result.put("id_token", idToken.getRawToken());
        result.put("refresh_token", refreshToken.getToken());
        result.put("expires_at", accessToken.getExpirationTime());
        return result;
    }
}
