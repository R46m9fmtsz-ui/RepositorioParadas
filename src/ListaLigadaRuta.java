import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ListaLigadaRuta {
    private NodoParada cabeza;
    private int tamanio;

    public ListaLigadaRuta() {
        this.cabeza = null;
        this.tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void agregarParada(Parada parada) {
        NodoParada nuevo = new NodoParada(parada);
        if (estaVacia()) {
            cabeza = nuevo;
        } else {
            NodoParada actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
        tamanio++;
    }

    public Parada seleccionarParada(String nombre) {
        NodoParada actual = cabeza;
        while (actual != null) {
            if (actual.getParada().getNombre().equalsIgnoreCase(nombre)) {
                return actual.getParada();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    public boolean modificarParada(String nombreActual, Parada nuevaParada) {
        NodoParada actual = cabeza;
        while (actual != null) {
            if (actual.getParada().getNombre().equalsIgnoreCase(nombreActual)) {
                actual.setParada(nuevaParada);
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public boolean eliminarParada(String nombre) {
        if (estaVacia()) {
            return false;
        }

        if (cabeza.getParada().getNombre().equalsIgnoreCase(nombre)) {
            cabeza = cabeza.getSiguiente();
            tamanio--;
            return true;
        }

        NodoParada anterior = cabeza;
        NodoParada actual = cabeza.getSiguiente();

        while (actual != null) {
            if (actual.getParada().getNombre().equalsIgnoreCase(nombre)) {
                anterior.setSiguiente(actual.getSiguiente());
                tamanio--;
                return true;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }
        return false;
    }

    public void mostrarParadas() {
        if (estaVacia()) {
            System.out.println("No hay paradas registradas en la ruta.");
            return;
        }

        NodoParada actual = cabeza;
        int contador = 1;
        while (actual != null) {
            Parada p = actual.getParada();
            System.out.println("\nParada #" + contador);
            System.out.println("Nombre: " + p.getNombre());
            System.out.println("Latitud: " + p.getLatitud());
            System.out.println("Longitud: " + p.getLongitud());
            System.out.println("Tiempo estimado de llegada: " + p.getTiempoEstimadoLlegada());
            System.out.println("Descripcion: " + p.getDescripcion());
            actual = actual.getSiguiente();
            contador++;
        }
    }

    public double calcularDistanciaTotalAproximada() {
        if (cabeza == null || cabeza.getSiguiente() == null) {
            return 0.0;
        }

        double distanciaTotal = 0.0;
        NodoParada actual = cabeza;
        while (actual.getSiguiente() != null) {
            Parada origen = actual.getParada();
            Parada destino = actual.getSiguiente().getParada();
            distanciaTotal += calcularDistanciaHaversine(
                    origen.getLatitud(), origen.getLongitud(),
                    destino.getLatitud(), destino.getLongitud()
            );
            actual = actual.getSiguiente();
        }
        return distanciaTotal;
    }

    private double calcularDistanciaHaversine(double lat1, double lon1, double lat2, double lon2) {
        final double RADIO_TIERRA_KM = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return RADIO_TIERRA_KM * c;
    }

    public void guardarRuta(String rutaArchivo) throws IOException {
        File archivo = new File(rutaArchivo);
        File carpeta = archivo.getParentFile();
        if (carpeta != null && !carpeta.exists()) {
            carpeta.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            writer.write("[\n");
            NodoParada actual = cabeza;
            int contador = 0;
            while (actual != null) {
                Parada p = actual.getParada();
                writer.write("  {\n");
                writer.write("    \"nombre\": \"" + escaparJson(p.getNombre()) + "\",\n");
                writer.write("    \"latitud\": " + p.getLatitud() + ",\n");
                writer.write("    \"longitud\": " + p.getLongitud() + ",\n");
                writer.write("    \"tiempoEstimadoLlegada\": \"" + escaparJson(p.getTiempoEstimadoLlegada()) + "\",\n");
                writer.write("    \"descripcion\": \"" + escaparJson(p.getDescripcion()) + "\"\n");
                writer.write("  }");
                contador++;
                actual = actual.getSiguiente();
                if (actual != null) {
                    writer.write(",");
                }
                writer.write("\n");
            }
            writer.write("]");
        }
    }

    public void cargarRuta(String rutaArchivo) throws IOException {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            throw new IOException("No existe el archivo: " + rutaArchivo);
        }

        StringBuilder contenido = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                contenido.append(linea.trim());
            }
        }

        cabeza = null;
        tamanio = 0;

        List<String> objetos = extraerObjetosJson(contenido.toString());
        for (String objeto : objetos) {
            String nombre = obtenerValorTexto(objeto, "nombre");
            double latitud = obtenerValorDouble(objeto, "latitud");
            double longitud = obtenerValorDouble(objeto, "longitud");
            String tiempo = obtenerValorTexto(objeto, "tiempoEstimadoLlegada");
            String descripcion = obtenerValorTexto(objeto, "descripcion");
            agregarParada(new Parada(nombre, latitud, longitud, tiempo, descripcion));
        }
    }

    private List<String> extraerObjetosJson(String json) {
        List<String> objetos = new ArrayList<>();
        int inicio = -1;
        int nivel = 0;
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '{') {
                if (nivel == 0) inicio = i;
                nivel++;
            } else if (c == '}') {
                nivel--;
                if (nivel == 0 && inicio != -1) {
                    objetos.add(json.substring(inicio, i + 1));
                    inicio = -1;
                }
            }
        }
        return objetos;
    }

    private String obtenerValorTexto(String objeto, String clave) {
        String patron = "\"" + clave + "\":\"";
        int inicio = objeto.indexOf(patron);
        if (inicio == -1) return "";
        inicio += patron.length();
        int fin = objeto.indexOf("\"", inicio);
        if (fin == -1) return "";
        return objeto.substring(inicio, fin).replace("\\\"", "\"").replace("\\\\", "\\");
    }

    private double obtenerValorDouble(String objeto, String clave) {
        String patron = "\"" + clave + "\":";
        int inicio = objeto.indexOf(patron);
        if (inicio == -1) return 0.0;
        inicio += patron.length();
        int fin = inicio;
        while (fin < objeto.length() && "-0123456789.".indexOf(objeto.charAt(fin)) != -1) {
            fin++;
        }
        return Double.parseDouble(objeto.substring(inicio, fin));
    }

    private String escaparJson(String texto) {
        if (texto == null) return "";
        return texto.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
