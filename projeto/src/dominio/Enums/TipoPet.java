package dominio.Enums;

public enum TipoPet {
    CACHORRO ("Cachorro"),
    GATO("Gato");

    public final String label;

    private TipoPet (String label) {
        this.label = label;
    }


}
