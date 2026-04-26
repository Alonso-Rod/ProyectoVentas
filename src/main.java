import model.Producto;
import model.Vendedor;

import java.io.*;
import java.util.*;

/**
 * Clase principal encargada de procesar los archivos generados
 * y crear los reportes de vendedores y productos.
 */
public class main {

    public static void main(String[] args) {
        try {

            Map<Integer, Producto> productos = cargarProductos();
            Map<Long, Vendedor> vendedores = cargarVendedores();

            Map<Long, Double> ventas = new HashMap<>();
            Map<Integer, Integer> vendidos = new HashMap<>();

            procesarVentas(productos, vendedores, ventas, vendidos);

            generarReporteVendedores(vendedores, ventas);
            generarReporteProductos(productos, vendidos);

            System.out.println("Proceso completado correctamente");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Lee el archivo productos.txt y carga los productos en memoria.
     */
    public static Map<Integer, Producto> cargarProductos() throws IOException {

        Map<Integer, Producto> productos = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader("productos.txt"));
        String linea;

        while ((linea = br.readLine()) != null) {
            String[] d = linea.split(";");
            productos.put(Integer.parseInt(d[0]),
                    new Producto(Integer.parseInt(d[0]), d[1], Double.parseDouble(d[2])));
        }

        br.close();
        return productos;
    }

    /**
     * Lee el archivo vendedores.txt y carga los vendedores.
     */
    public static Map<Long, Vendedor> cargarVendedores() throws IOException {

        Map<Long, Vendedor> vendedores = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader("vendedores.txt"));
        String linea;

        while ((linea = br.readLine()) != null) {
            String[] d = linea.split(";");
            long id = Long.parseLong(d[1]);

            vendedores.put(id,
                    new Vendedor(d[0], id, d[2], d[3]));
        }

        br.close();
        return vendedores;
    }

    /**
     * Procesa los archivos de ventas y acumula la información.
     */
    public static void procesarVentas(Map<Integer, Producto> productos,
                                      Map<Long, Vendedor> vendedores,
                                      Map<Long, Double> ventas,
                                      Map<Integer, Integer> vendidos) throws IOException {

        for (Long id : vendedores.keySet()) {

            BufferedReader br = new BufferedReader(new FileReader("ventas_" + id + ".txt"));
            br.readLine();

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] d = linea.split(";");
                int idProducto = Integer.parseInt(d[0]);
                int cantidad = Integer.parseInt(d[1]);

                if (!productos.containsKey(idProducto)) continue;

                double precio = productos.get(idProducto).getPrecio();

                ventas.put(id,
                        ventas.getOrDefault(id, 0.0) + (cantidad * precio));

                vendidos.put(idProducto,
                        vendidos.getOrDefault(idProducto, 0) + cantidad);
            }

            br.close();
        }
    }

    /**
     * Genera el archivo reporte_vendedores.csv ordenado por ventas.
     */
    public static void generarReporteVendedores(Map<Long, Vendedor> vendedores,
                                                Map<Long, Double> ventas) throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("reporte_vendedores.csv"));

        ventas.entrySet().stream()
                .sorted((a,b) -> Double.compare(b.getValue(), a.getValue()))
                .forEach(e -> {
                    try {
                        writer.write(vendedores.get(e.getKey()).getNombreCompleto() + ";" + String.format("%.2f", e.getValue()));
                        writer.newLine();
                    } catch (IOException ex) {}
                });

        writer.close();
    }

    /**
     * Genera el archivo reporte_productos.csv.
     */
    public static void generarReporteProductos(Map<Integer, Producto> productos,
                                               Map<Integer, Integer> vendidos) throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("reporte_productos.csv"));

        vendidos.entrySet().stream()
                .sorted((a,b) -> b.getValue() - a.getValue())
                .forEach(e -> {
                    try {
                        Producto p = productos.get(e.getKey());
                        writer.write(p.getNombre() + ";" + p.getPrecio());
                        writer.newLine();
                    } catch (IOException ex) {}
                });

        writer.close();
    }
}