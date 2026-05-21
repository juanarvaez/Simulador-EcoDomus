package ecodomus;

// 'extends DispositivoBasico' hace que el Sensor herede los métodos y atributos de DispositivoBasico
public class Sensor extends DispositivoBasico {
    
    // Atributos EXCLUSIVOS del hijo (El padre no los tiene)
    private double valorMedido;
    private String unidadMedida;

    // Constructor del Sensor
    public Sensor(String nombre, String unidadMedida, Fabricante fabricante) {
        // EXPLICACIÓN: super() llama al constructor del DispositivoBasico y debe ser la primera línea en el constructor.
        super(nombre, fabricante);
        this.unidadMedida = unidadMedida;
        this.valorMedido = 0.0; // Inicia con lectura cero
    }

    // Getters y Setters exclusivos del hijo
    public double getValorMedido() {
        return valorMedido;
    }
    public void setValorMedido(double valorMedido) {
        this.valorMedido = valorMedido;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }
    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    // Comportamiento exclusivo: Solo los sensores pueden registrar lecturas
    public void registrarLectura(double nuevoValor) {
        this.valorMedido = nuevoValor;
        System.out.println("[SENSOR] " + this.nombre + " registro lectura: " + valorMedido + unidadMedida);
    }

    // EXPLICACIÓN: @Override le avisa a Java que se va a SOBRE ESCRIBIR el método del Padre
    @Override
    public void mostrarEstado() {
        String estado = estadoEncendido ? "ENCENDIDO" : "APAGADO";
        // Gracias al uso de 'protected' en el Padre, aquí se puede usar 'this.nombre'
        System.out.println("   >> [S] Sensor: " + this.nombre + 
                           " | Estado: " + estado + 
                           " | Lectura actual: " + this.valorMedido + this.unidadMedida);
    }
}
