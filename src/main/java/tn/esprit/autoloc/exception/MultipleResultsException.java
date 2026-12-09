package tn.esprit.autoloc.exception;

public class MultipleResultsException extends RuntimeException {

    public MultipleResultsException(String resource, String field, Object value, int count) {
        super(count + " " + resource + " trouvé(s) avec " + field + " = '" + value
                + "' : résultat non unique");
    }
}