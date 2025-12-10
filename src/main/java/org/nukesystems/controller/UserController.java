package org.nukesystems.controller;

import org.jboss.resteasy.reactive.NoCache;

import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("users")
public class UserController {
    
    @Inject
    SecurityIdentity identity;

    public static class User {

        private final String userName;

        User(SecurityIdentity identity) {
            this.userName = identity.getPrincipal().getName();
        }

        public String getUserName() {
            return userName;
        }
    }

    @GET
    @RolesAllowed("User")
    @Path("/me")
    @NoCache
    public User me() {
        return new User(identity);
    }


}