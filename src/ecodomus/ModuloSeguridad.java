
package ecodomus;
import java.util.ArrayList;

public class ModuloSeguridad {
    // Agregación con los usuarios
    private ArrayList<Usuario> usuariosAutorizados;

    public ModuloSeguridad() {
        this.usuariosAutorizados = new ArrayList<>();
    }

    public void autorizarUsuario(Usuario u) {
        this.usuariosAutorizados.add(u);
        System.out.println("[SEGURIDAD] Acceso concedido a: " + u.getNombre());
    }

    public boolean validarAcceso(String nombre) {
        for (Usuario u : usuariosAutorizados) {
            if (u.getNombre().equalsIgnoreCase(nombre)) return true;
        }
        return false;
    }

    public ArrayList<Usuario> getUsuariosAutorizados() {
        return usuariosAutorizados;
    }
    
    public void protocoloAislamiento(Conectable equipoInteligente) throws InterruptedException {
        System.out.println("[SEGURIDAD-CRITICA] Ejecutando aislamiento de hardware...");
        Thread.sleep(3000);
        equipoInteligente.desconectarWifi();
    }
}


