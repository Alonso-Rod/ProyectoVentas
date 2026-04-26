package model;

public class Vendedor {
    private String tipoDoc;
    private long numeroDoc;
    private String nombre;
    private String apellido;

    public Vendedor(String tipoDoc, long numeroDoc, String nombre, String apellido) {
        this.tipoDoc = tipoDoc;
        this.numeroDoc = numeroDoc;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public long getNumeroDoc() { return numeroDoc; }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}
