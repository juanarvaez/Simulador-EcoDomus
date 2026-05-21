
package ecodomus;

import java.util.ArrayList;

public class Casa {
    private String direccion;
    private ArrayList<Habitacion> habitaciones;
    private ArrayList<String> bitacora; 
    private ModuloSeguridad sistemaSeguridad;


    public Casa(String direccion, ModuloSeguridad ms) {
        this.direccion = direccion;
        this.sistemaSeguridad = ms; 
        this.habitaciones = new ArrayList<>();
        this.bitacora = new ArrayList<>();
    }


    public String getDireccion() { 
        return direccion; 
    }
    
    public void setDireccion(String direccion) { 
        this.direccion = direccion;
    }
    
    public ArrayList<Habitacion> getHabitaciones() { 
        return habitaciones; 
    }
    
    public void registrarEvento(String mensaje) { 
        this.bitacora.add(mensaje); 
    }

    public ModuloSeguridad getSistemaSeguridad() {
        return sistemaSeguridad;
    }

    public void setSistemaSeguridad(ModuloSeguridad sistemaSeguridad) {
        this.sistemaSeguridad = sistemaSeguridad;
    }

    // Método que permite agregar habitaciones a la colección
    public void adicionarHabitacion(Habitacion zona) {
        habitaciones.add(zona);
        System.out.println("[SISTEMA] Nueva zona registrada: " + zona.getNombre());
    }
    
    public Habitacion obtenerZona(int indice) {
        if (indice >= 0 && indice < habitaciones.size()) {
            return habitaciones.get(indice);
        }
        return null;
    }

    // --- PUNTO 5: REVISIÓN GLOBAL DEL HARDWARE ACTIVO ---
    public int contarTotalDispositivosActivos() {
        int totalActivos = 0;
        for (Habitacion zona : habitaciones) {
            for(int i = 0; i<zona.getDispositivos().size(); i++) {
                if(zona.getDispositivos().get(i).isEstadoEncendido()) {
                    totalActivos++;
                }
            }
        }
        return totalActivos;
    }

}
