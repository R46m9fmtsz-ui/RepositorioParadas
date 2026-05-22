import java.util.Scanner;

public class Main {
    private static final String ARCHIVO_JSON = "data/ruta_guardada.json";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaLigadaRuta ruta = new ListaLigadaRuta();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    agregarParada(sc, ruta);
                    break;
                case 2:
                    seleccionarParada(sc, ruta);
                    break;
                case 3:
                    modificarParada(sc, ruta);
                    break;
                case 4:
                    eliminarParada(sc, ruta);
                    break;
                case 5:
                    ruta.mostrarParadas();
                    break;
                case 6:
                    guardarRuta(ruta);
                    break;
                case 7:
                    cargarRuta(ruta);
                    break;
                case 8:
                    double distancia = ruta.calcularDistanciaTotalAproximada();
                    System.out.printf("Distancia total aproximada de la ruta: %.2f km%n", distancia);
                    break;
                case 9:
                    cargarRutaEjemplo(ruta);
                    System.out.println("Ruta turistica de Medellin cargada correctamente.");
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion no disponible.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== SISTEMA DE RUTAS CON LISTA LIGADA =====");
        System.out.println("1. Agregar parada");
        System.out.println("2. Seleccionar parada");
        System.out.println("3. Modificar parada");
        System.out.println("4. Eliminar parada");
        System.out.println("5. Mostrar paradas de la ruta");
        System.out.println("6. Guardar ruta");
        System.out.println("7. Cargar ruta guardada");
        System.out.println("8. Calcular distancia total aproximada");
        System.out.println("9. Cargar ruta de ejemplo");
        System.out.println("0. Salir");
    }

    private static void agregarParada(Scanner sc, ListaLigadaRuta ruta) {
        System.out.println("\n--- Agregar parada ---");
        Parada parada = leerDatosParada(sc);
        ruta.agregarParada(parada);
        System.out.println("Parada agregada correctamente.");
    }

    private static void seleccionarParada(Scanner sc, ListaLigadaRuta ruta) {
        System.out.println("\n--- Seleccionar parada ---");
        System.out.print("Ingrese el nombre de la parada: ");
        String nombre = sc.nextLine();
        Parada parada = ruta.seleccionarParada(nombre);

        if (parada == null) {
            System.out.println("No se encontro una parada con ese nombre.");
        } else {
            System.out.println("Parada encontrada:");
            System.out.println(parada);
        }
    }

    private static void modificarParada(Scanner sc, ListaLigadaRuta ruta) {
        System.out.println("\n--- Modificar parada ---");
        System.out.print("Ingrese el nombre de la parada que desea modificar: ");
        String nombreActual = sc.nextLine();

        if (ruta.seleccionarParada(nombreActual) == null) {
            System.out.println("No se encontro una parada con ese nombre.");
            return;
        }

        System.out.println("Ingrese los nuevos datos de la parada:");
        Parada nuevaParada = leerDatosParada(sc);
        boolean modificada = ruta.modificarParada(nombreActual, nuevaParada);

        if (modificada) {
            System.out.println("Parada modificada correctamente.");
        } else {
            System.out.println("No fue posible modificar la parada.");
        }
    }

    private static void eliminarParada(Scanner sc, ListaLigadaRuta ruta) {
        System.out.println("\n--- Eliminar parada ---");
        System.out.print("Ingrese el nombre de la parada que desea eliminar: ");
        String nombre = sc.nextLine();
        boolean eliminada = ruta.eliminarParada(nombre);

        if (eliminada) {
            System.out.println("Parada eliminada correctamente.");
        } else {
            System.out.println("No se encontro una parada con ese nombre.");
        }
    }

    private static void guardarRuta(ListaLigadaRuta ruta) {
        try {
            ruta.guardarRuta(ARCHIVO_JSON);
            System.out.println("Ruta guardada correctamente en: " + ARCHIVO_JSON);
        } catch (Exception e) {
            System.out.println("Error al guardar la ruta: " + e.getMessage());
        }
    }

    private static void cargarRuta(ListaLigadaRuta ruta) {
        try {
            ruta.cargarRuta(ARCHIVO_JSON);
            System.out.println("Ruta cargada correctamente desde: " + ARCHIVO_JSON);
        } catch (Exception e) {
            System.out.println("Error al cargar la ruta: " + e.getMessage());
        }
    }

    private static void cargarRutaEjemplo(ListaLigadaRuta ruta) {
        ruta.eliminarParada("Parque Berrio");
        ruta.eliminarParada("Museo de Antioquia");
        ruta.eliminarParada("Plaza Botero");
        ruta.eliminarParada("Estacion Universidad");
        ruta.eliminarParada("Jardin Botanico");

        ruta.agregarParada(new Parada("Parque Berrio", 6.25184, -75.56359, "08:00", "Inicio de la ruta turistica."));
        ruta.agregarParada(new Parada("Museo de Antioquia", 6.25305, -75.56809, "08:15", "Parada cultural."));
        ruta.agregarParada(new Parada("Plaza Botero", 6.25250, -75.56840, "08:30", "Zona de esculturas."));
        ruta.agregarParada(new Parada("Estacion Universidad", 6.26910, -75.56580, "09:00", "Conexion con transporte masivo."));
        ruta.agregarParada(new Parada("Jardin Botanico", 6.27055, -75.56459, "09:20", "Fin de la ruta."));
    }

    private static Parada leerDatosParada(Scanner sc) {
        System.out.print("Nombre de la parada: ");
        String nombre = sc.nextLine();
        double latitud = leerDouble(sc, "Latitud: ");
        double longitud = leerDouble(sc, "Longitud: ");
        System.out.print("Tiempo estimado de llegada: ");
        String tiempo = sc.nextLine();
        System.out.print("Descripcion opcional: ");
        String descripcion = sc.nextLine();
        return new Parada(nombre, latitud, longitud, tiempo, descripcion);
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero valido.");
            }
        }
    }

    private static double leerDouble(Scanner sc, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(sc.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero decimal valido.");
            }
        }
    }
}
