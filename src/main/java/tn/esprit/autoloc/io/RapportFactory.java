package tn.esprit.autoloc.io;

public class RapportFactory {

    private RapportFactory() {
    }

    public static Rapport creer(Class<? extends Rapport> type) {
        try {
            Rapport r = type.getDeclaredConstructor().newInstance();
            return type.isAnnotationPresent(AfficheEntete.class)
                    ? new ConsoleRapportDecorator(r)
                    : r;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Impossible de créer le rapport " + type.getSimpleName(), e);
        }
    }
}