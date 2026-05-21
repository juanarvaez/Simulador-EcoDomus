package ecodomus;

public class EcoDomus {

    public static void main(String[] args) throws InterruptedException {
        
        System.out.println("===== SIMULADOR ECODOMUS: PANEL DE CONTROL =====");

        // ====================================================================
        //                       BLOQUE 1: SEMANA 1
        // Conceptos: Clases, Objetos, Estado Independiente y Asociación
        // ====================================================================
        System.out.println("\n--- FASE 1: FUNDAMENTOS Y HARDWARE (SEMANA 1) ---");
        
        // 1. Instanciación de los dispositivos físicos que se van a instalar
        Fabricante Philips = new Fabricante("Philips", "123456");
        Fabricante Samurai = new Fabricante("Samurai", "56789");
        Actuador focoSala = new Actuador("Luz LED de techo", 100, Philips);
        Actuador ventilador = new Actuador("Ventilador de torre", 180, Samurai);
        PanelSolar panel = new PanelSolar("Policristalinos", Samurai, 80);
//        DispositivoBasico nevera = new DispositivoBasico("Nevera No-Frost");

        // 2. Se hace una prueba del comportamiento individual de cada dispositivo
        System.out.println("\n[SISTEMA] Verificando hardware de forma aislada...");
        focoSala.encender(); 
        focoSala.mostrarEstado();   // Muestra ENCENDIDO
        ventilador.mostrarEstado(); // Muestra APAGADO

        // 3. Asociación: El usuario interactúa de forma transitoria con un dispositivo
        Usuario residente = new Usuario("Estudiante FIET");
        //residente.operarDispositivo(nevera); 


        // ====================================================================
        //                       BLOQUE 2: SEMANA 2
        // Conceptos: Composición, Agregación y Listas Dinámicas (ArrayList)
        // ====================================================================
        System.out.println("\n\n--- FASE 2: ARQUITECTURA Y DEPENDENCIAS (SEMANA 2) ---");


        ModuloSeguridad modulo = new ModuloSeguridad();
        modulo.autorizarUsuario(residente);


        // 1. Composición
        // La Casa gestiona la creación de sus propias partes integrales
        Casa hogar = new Casa("Sede Tulcan", modulo);
        hogar.adicionarHabitacion(new Habitacion("Sala de Estar"));
        hogar.adicionarHabitacion(new Habitacion("Cocina"));

        // 2. Agregación
        // Se toma el hardware creado en la FASE 1 y se "instala" en la estructura de la FASE 2.
        System.out.println("\n[SISTEMA] Ubicando el hardware en la infraestructura...");
        
        Habitacion zonaSala = hogar.obtenerZona(0);
        zonaSala.instalarDispositivo(focoSala);
        zonaSala.instalarDispositivo(ventilador);

        //Habitacion zonaCocina = hogar.obtenerZona(1);
        //zonaCocina.instalarDispositivo(nevera);


        // ====================================================================
        //                       BLOQUE 3: SEMANA 3
        // Conceptos: Herencia, Polimorfismo y Sobrescritura de métodos
        // ====================================================================
        System.out.println("\n\n--- FASE 3: JERARQUIAS DE HARDWARE (SEMANA 3) ---");

        // 1. Ampliamos la infraestructura (Agregamos el Garaje a la casa real)
        hogar.adicionarHabitacion(new Habitacion("Garaje principal"));
        Habitacion zonaGaraje = hogar.obtenerZona(2);

        // 2. Instanciación de hardware especializado (Clases Hijas)
        Sensor tempGaraje = new Sensor("Termostato ambiental", "C", Philips);
        Actuador motorGaraje = new Actuador("Motor puerta levadiza", 800, Samurai);

        // 3. Prueba de métodos exclusivos y sobreescritos
        System.out.println("\n[SISTEMA] Probando hardware especializado...");
        tempGaraje.encender();
        tempGaraje.registrarLectura(18.5); // Método exclusivo del hijo (Sensor)
        
        motorGaraje.encender(); // Método sobreescrito (muestra advertencia de Watts)

        // 4. Polimorfismo en colecciones: 
        // Acepta objetos Sensor y Actuador en una lista diseñada para DispositivoBasico
        System.out.println("\n[SISTEMA] Instalando hardware en el garaje...");
        zonaGaraje.instalarDispositivo(tempGaraje);
        zonaGaraje.instalarDispositivo(motorGaraje);

        // 5. Polimorfismo en parámetros: 
        // El usuario opera un Actuador de la misma forma en que operó la nevera
        System.out.println("\n[SISTEMA] Interaccion del usuario con actuadores...");
        residente.operarDispositivo(motorGaraje);

        // ====================================================================
        //                       EJECUCIÓN FINAL
        // ====================================================================
        // 3. Se recorre la coleccion de habitaciones para mostrar los dispositivos instalados en cada una
        System.out.println("\n==========================================");
        System.out.println("REPORTE DE INVENTARIO - ECODOMUS");
        System.out.println("==========================================");
        
        // Se usa un bucle foreach para recorrer la estructura principal.
        // Aquí ocurre la magia de la vinculación dinámica (@Override).
        for (Habitacion zona : hogar.getHabitaciones()) {
            zona.mostrarInventario();
        }
        
        
        hogar.getSistemaSeguridad().protocoloAislamiento(panel);
        
        
    }
}


