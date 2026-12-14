package at.htl.demo;

import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/")
public class RoleResource {

    @Inject
    SecurityIdentity identity;

    @GET
    @Path("/pupil")
    @RolesAllowed("pupil")
    @Produces(MediaType.TEXT_PLAIN)
    public String forPupils() {
        return "Hello pupil " + identity.getPrincipal().getName();
    }

    @GET
    @Path("/teacher")
    @RolesAllowed("teacher")
    @Produces(MediaType.TEXT_PLAIN)
    public String forTeachers() {
        return "Hello teacher " + identity.getPrincipal().getName();
    }
}
