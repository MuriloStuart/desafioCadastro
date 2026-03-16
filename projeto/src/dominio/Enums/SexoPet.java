package dominio.Enums;

public enum SexoPet {
    MASCULINO ("Macho"),
    FEMININO("Femea");

    public final String label;

    private SexoPet (String label) {
        this.label = label;
    }
}
