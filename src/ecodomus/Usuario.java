package ecodomus;
import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private ArrayList<Rutina> rutinas; // Agregación

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.rutinas = new ArrayList<>();
    }

    public void crearRutina(Rutina r) {
        this.rutinas.add(r);
    }

    public void operarDispositivo(DispositivoBasico d) {
        System.out.println("\n[USUARIO] " + nombre + " acciona " + d.getNombre());
        d.encender();
    }

    public String getNombre() { return nombre; }
}


