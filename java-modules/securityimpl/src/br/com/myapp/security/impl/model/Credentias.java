package br.com.myapp.security.impl.model;

import java.util.List;

public class Credentias {
    private List<Credential> credentias = List.of();

    public String  getPasswordByUsername(String username    ) {
         return credentias
                .stream()
                .filter(c -> c.username().equals(username))
                .findFirst()
                .map(Credential::password)
                .orElse(null);
    }
}
