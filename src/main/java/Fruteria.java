import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class Fruteria {


    // Clase Fruta
    static class Fruta {

    int idFruta;
    String nombreFruta;
    double precioKg;
    int stock;

        // Constructores
        public Fruta(int idFruta, String nombreFruta, double precioKg, int stock) {
            this.idFruta = idFruta;
            this.nombreFruta = nombreFruta;
            this.precioKg = precioKg;
            this.stock = stock;
        }

        @Override
        public String toString() {
            return idFruta + ";" + nombreFruta + ";" + precioKg + ";" + stock;
        }
    }

    //Inventario

    static ArrayList<Fruta> inventario = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int siguienteIdFruta = 1;

    public static void main(String[] args) {
        int opcion = 0;
        while (opcion != 5) {
            System.out.println("-----Fruteria Bonana SMR. Seleccione Opción-----");
            System.out.println("1. Añadir Fruta");
            System.out.println("2. Mostrar Inventario Actual");
            System.out.println("3. Exportar inventario Actual");
            System.out.println("4. Importar inventario desde archivo");
            System.out.println("5. Salir");
            System.out.print("Elige opcion: ");
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                opcion = 0;
            }
            switch (opcion) {
                case 1: anadirFruta(); break;
                case 2: inventarioActual(); break;
                case 3: exportarArchivo(); break;
                case 4: importarArchivo(); break;
                case 5: System.out.println("Se ha finalizado el programa"); break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
    }

    static void anadirFruta() {
        try {
            int idFruta = siguienteIdFruta;
            System.out.println("Ingrese el nombre del fruta: ");
            String nombreFruta = sc.nextLine();
            System.out.println("Ingrese el precio/kg de la fruta: " + "€");
            double precioKg = Double.parseDouble(sc.nextLine());
            System.out.println("Ingrese el stock del fruta (kg): " + "€/Kg");
            int stock = Integer.parseInt(sc.nextLine());

            Fruta fruta = new Fruta(idFruta, nombreFruta, precioKg, stock);
            inventario.add(fruta);
            System.out.println("Fruta agregada con exito. Su id es: " + idFruta);

        } catch (Exception e) {
            System.out.println("Error al ingresar el nombre del fruta");
        }
    }

    static void inventarioActual() {
        if (inventario.isEmpty()) {
            System.out.println("No hay frutas en el inventario");
        } else {
            for (Fruta f : inventario) {
                System.out.println(f.idFruta + " - " + f.nombreFruta + " - " + f.precioKg + " - " + f.stock);
            }
        }

    }
    static void exportarArchivo() {
        // Crear carpeta "datos" si no existe
        File carpeta = new File("datos");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream("Inventario.txt")))) {
            for (Fruta f : inventario) {
                bw.write(f.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Inventario exportado a Inventario.txt");
    }

    static void importarArchivo() {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("Inventario.txt")));
            String linea;
            inventario.clear();
            int maxId = 0;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length == 4) {
                    int id = Integer.parseInt(partes[0]);
                    String nombre = partes[1];
                    double precioKg = Double.parseDouble(partes[2]);
                    int stockKg = Integer.parseInt(partes[3]);
                    inventario.add(new Fruta(id, nombre, precioKg, stockKg));
                    if (id > maxId) maxId = id;

                }
            }
            br.close();
            siguienteIdFruta = maxId + 1;
            System.out.println("Inventario importado a Inventario.txt");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            System.out.println("No se pudo importar el archivo");;
        }
    }

}
