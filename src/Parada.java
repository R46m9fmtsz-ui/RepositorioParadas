public class Parada {
    private String nombre;
    private double latitud;
    private double longitud;
    private String tiempoEstimadoLlegada;
    private String descripcion;

    public Parada(String nombre, double latitud, double longitud, String tiempoEstimadoLlegada, String descripcion) {
        this.nombre = nombre;
        this.latitud = latitud;
        this.longitud = longitud;
        this.tiempoEstimadoLlegada = tiempoEstimadoLlegada;
        this.descripcion = descripcion;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getLatitud() { return latitud; }
    public void setLatitud(double latitud) { this.latitud = latitud; }

    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }

    public String getTiempoEstimadoLlegada() { return tiempoEstimadoLlegada; }
    public void setTiempoEstimadoLlegada(String tiempoEstimadoLlegada) { this.tiempoEstimadoLlegada = tiempoEstimadoLlegada; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return "Parada{" +
                "nombre='" + nombre + '\'' +
                ", latitud=" + latitud +
                ", longitud=" + longitud +
                ", tiempoEstimadoLlegada='" + tiempoEstimadoLlegada + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
