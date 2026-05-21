package ecodomus;

public class Actuador extends DispositivoBasico implements Conectable {
    
    // Atributo exclusivo
    private int consumoWatts;

    // Constructor del Actuador
    public Actuador(String nombre, int consumoWatts, Fabricante fabricante) {
        super(nombre, fabricante); // Inicializa el nombre en la clase Padre
        this.consumoWatts = consumoWatts;
    }

    // Getter y Setter
    public int getConsumoWatts() {
         return consumoWatts;
    }
    public void setConsumoWatts(int consumoWatts) {
         this.consumoWatts = consumoWatts;
    }

    // EXPLICACIÓN: Se modifica cómo se enciende un actuador
    @Override
    public void encender() {
        // En lugar de repetir el código del padre para cambiar el estado, se invoca directamente
        super.encender(); 
        // Y se le agrega el comportamiento extra del hijo
        System.out.println("   -> [ADVERTENCIA] Consumo ennnergetico subiendo en " + consumoWatts + "W.");
    }

    @Override
    public void mostrarEstado() {
        String estado = estadoEncendido ? "ENCENDIDO" : "APAGADO";
        System.out.println("   >> [A] Actuador: " + this.nombre + 
                           " | Estado: " + estado + 
                           " | Consumo: " + this.consumoWatts + "W");
    }

    @Override
    public void conectarWifi() {
        System.out.println("[WIFI-ALERTA] Actuador '" + nombre + "' conectado a la red domotica.");
    }

    @Override
    public void desconectarWifi() {
        System.out.println("[WIFI-ALERTA] Actuador '" + nombre + "' desconectado de la red.");
    }

    
}

