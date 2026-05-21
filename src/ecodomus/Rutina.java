package ecodomus;
import java.util.ArrayList;

public class Rutina {
    private String nombre;
    // Agregación Dirigida a los dispositivos
    private ArrayList<DispositivoBasico> aparatosInvolucrados;

    public Rutina(String nombre) {
        this.nombre = nombre;
        this.aparatosInvolucrados = new ArrayList<>();
    }

    public void agregarDispositivo(DispositivoBasico d) {
        this.aparatosInvolucrados.add(d);
    }

    public void ejecutarRutina() {
        System.out.println("\n[RUTINA] Ejecutando: " + nombre + "...");
        // Bucle mágico: Enciende cualquier cosa (Sensor, Actuador, Panel) sin importar qué sea.
        for (DispositivoBasico d : aparatosInvolucrados) {
            d.encender();
        }
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
}

