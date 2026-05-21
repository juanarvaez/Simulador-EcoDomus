
package ecodomus;

public class PanelSolar extends DispositivoBasico implements Conectable {
    private int capacidadGeneracion;

    public PanelSolar(String nombre, Fabricante fabricante, int capacidadGeneracion) {
        super(nombre, fabricante);
        this.capacidadGeneracion = capacidadGeneracion;
    }

    public int getCapacidadGeneracion() {
        return capacidadGeneracion;
    }

    public void setCapacidadGeneracion(int capacidadGeneracion) {
        this.capacidadGeneracion = capacidadGeneracion;
    }

    @Override
    public boolean isEstadoEncendido() {
        return estadoEncendido;
    }

    @Override
    public void setEstadoEncendido(boolean estadoEncendido) {
        System.out.println("El dispositivo ha cambiado su estado");
        this.estadoEncendido = estadoEncendido;
    }

    
    
    @Override
    public void mostrarEstado() {
        String estado = estadoEncendido ? "GENERANDO" : "INACTIVO";
        System.out.println("   >> [P] " + nombre + " | Estado: " + estado + " | Generación: " + capacidadGeneracion + "W");
    }

    @Override
    public void conectarWifi() {
        System.out.println("[WIFI] Panel Solar '" + nombre + "' reportando metricas a la red.");
    }

    @Override
    public void desconectarWifi() {
        System.out.println("[WIFI-ALERTA] Panel Solar '" + nombre + "' aislado del sistema central.");
    }
}