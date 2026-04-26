import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 * Clase encargada de generar los archivos de entrada del sistema:
 * productos.txt, vendedores.txt, ventas_*.txt y conslusion.txt.
 *
 * Estos archivos sirven como base para el procesamiento del programa principal.
 */
public class GenerateInfoFiles {

    private static final Random random = new Random();

    private static final String[] nombres = {"Carlos","Laura","Andres","Sofia","Juan"};
    private static final String[] apellidos = {"Ramirez","Gomez","Martinez","Rodriguez","Fernandez"};

    private static final String[] productos = {
            "Laptop Lenovo",
            "Mouse Logitech",
            "Teclado Redragon",
            "Monitor Samsung",
            "Disco SSD",
            "Memoria RAM",
            "Impresora HP"
    };

    private static final double[] precios = {
            3200000,65000,180000,850000,420000,310000,780000
    };

    /**
     * Método principal que ejecuta la generación de todos los archivos.
     *
     * @param args argumentos de ejecución (no utilizados)
     */
    public static void main(String[] args) {
        try {

            createProductsFile(productos.length);
            long[] ids = createSalesManInfoFile(5);

            for (long id : ids) {
                createSalesMenFile(15, "Vendedor", id);
            }

            createConclusionFile();

            System.out.println("Archivos generados correctamente");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Genera el archivo productos.txt con información de productos.
     *
     * @param productsCount cantidad de productos a generar
     * @throws IOException si ocurre un error de escritura
     */
    public static void createProductsFile(int productsCount) throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("productos.txt"));

        for (int i = 0; i < productsCount; i++) {
            writer.write((i + 1) + ";" + productos[i] + ";" + precios[i]);
            writer.newLine();
        }

        writer.close();
    }

    /**
     * Genera el archivo vendedores.txt con datos pseudoaleatorios.
     *
     * @param salesmanCount cantidad de vendedores
     * @return arreglo con los IDs generados
     * @throws IOException si ocurre un error de escritura
     */
    public static long[] createSalesManInfoFile(int salesmanCount) throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("vendedores.txt"));
        long[] ids = new long[salesmanCount];

        for (int i = 0; i < salesmanCount; i++) {

            long id = 1000000000L + random.nextInt(900000000);
            ids[i] = id;

            String nombre = nombres[random.nextInt(nombres.length)];
            String apellido = apellidos[random.nextInt(apellidos.length)];

            writer.write("CC;" + id + ";" + nombre + ";" + apellido);
            writer.newLine();
        }

        writer.close();
        return ids;
    }

    /**
     * Genera un archivo de ventas por vendedor.
     *
     * @param randomSalesCount cantidad de ventas
     * @param name nombre del vendedor
     * @param id identificador del vendedor
     * @throws IOException si ocurre un error de escritura
     */
    public static void createSalesMenFile(int randomSalesCount, String name, long id) throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("ventas_" + id + ".txt"));

        writer.write("CC;" + id);
        writer.newLine();

        for (int i = 0; i < randomSalesCount; i++) {

            int idProducto = random.nextInt(productos.length) + 1;
            int cantidad = random.nextInt(5) + 1;

            // ✔ Formato EXACTO del enunciado (con ; al final)
            writer.write(idProducto + ";" + cantidad + ";");
            writer.newLine();
        }

        writer.close();
    }

    /**
     * Genera el archivo conslusion.txt requerido por el taller.
     *
     * @throws IOException si ocurre un error de escritura
     */
    public static void createConclusionFile() throws IOException {

        BufferedWriter writer = new BufferedWriter(new FileWriter("conclusion.txt"));

        writer.write("CONCLUSIÓN DEL PROYECTO");
        writer.newLine();
        writer.newLine();

        writer.write("1. Lo aprendido:");
        writer.newLine();
        writer.write("Se aprendió el manejo de archivos en Java, incluyendo lectura y escritura, así como el uso de estructuras de datos.");
        writer.newLine();
        writer.newLine();

        writer.write("2. Aplicación profesional:");
        writer.newLine();
        writer.write("Este tipo de solución es útil en sistemas empresariales para análisis de ventas y generación de reportes.");
        writer.newLine();
        writer.newLine();

        writer.write("3. Dificultades:");
        writer.newLine();
        writer.write("Se presentaron dificultades en el manejo de múltiples archivos y en cumplir los requisitos exactos del enunciado.");
        writer.newLine();

        writer.close();
    }
}