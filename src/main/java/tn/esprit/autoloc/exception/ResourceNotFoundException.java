package tn.esprit.autoloc.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, String id) {
        super(resource + " introuvable avec l'identifiant : " + id);
    }

    public ResourceNotFoundException(String resource, String field, Object value) {
        super(resource + " introuvable avec " + field + " = '" + value + "'");
    }
}