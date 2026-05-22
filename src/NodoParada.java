public class NodoParada {
    private Parada parada;
    private NodoParada siguiente;

    public NodoParada(Parada parada) {
        this.parada = parada;
        this.siguiente = null;
    }

    public Parada getParada() { return parada; }
    public void setParada(Parada parada) { this.parada = parada; }

    public NodoParada getSiguiente() { return siguiente; }
    public void setSiguiente(NodoParada siguiente) { this.siguiente = siguiente; }
}
