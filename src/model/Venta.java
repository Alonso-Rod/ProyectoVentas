package model;

public class Venta {
    private int idProducto;
    private int cantidad;

    public Venta(int idProducto, int cantidad) {
        this.idProducto = idProducto;
        this.cantidad = cantidad;
    }

    public int getIdProducto() { return idProducto; }
    public int getCantidad() { return cantidad; }
}
