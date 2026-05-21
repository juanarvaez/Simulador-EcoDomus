package ecodomus;

import java.util.ArrayList;

public class Habitacion {
    private String nombre;
    private ArrayList<DispositivoBasico> dispositivos; 

    public Habitacion(String nombre) {
        this.nombre = nombre;
        // El constructor solo inicializa la colección vacía
        this.dispositivos = new ArrayList<>();
    }

    public String getNombre() { 
        return nombre; 
    }
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public ArrayList<DispositivoBasico> getDispositivos() { 
        return dispositivos; 
    }

    // Método que permite agregar dispositivos a la colección
    public void instalarDispositivo(DispositivoBasico dispositivo) {
        this.dispositivos.add(dispositivo);
        System.out.println("[LOG] '" + dispositivo.getNombre() + "' instalado en " + this.nombre);
    }

    public void mostrarInventario() {
        System.out.println("\n--- ZONA: " + nombre.toUpperCase() + " ---");
        if (dispositivos.isEmpty()) {
            System.out.println("   (Zona sin dispositivos)");
        }
        else {
            for (DispositivoBasico d : dispositivos) {
                d.mostrarEstado();
            }
        }
    }
}

