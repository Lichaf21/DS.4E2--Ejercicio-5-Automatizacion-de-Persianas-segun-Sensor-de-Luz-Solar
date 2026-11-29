import java.util.ArrayList;
import java.util.List;

// 1. Interfaz del Observador
interface ObservadorLuz {
    void actualizarNivelLuz(int lux, String estadoLuz);
}

// 2. Interfaz del Sujeto
interface SujetoSensorLuz {
    void registrarObservador(ObservadorLuz o);
    void desvincularObservador(ObservadorLuz o);
    void notificarObservadores();
}

// 3. Sujeto Concreto
class SensorLuzSolar implements SujetoSensorLuz {
    private List<ObservadorLuz> observadores;
    private int nivelLux;
    private String estadoLuz;

    public SensorLuzSolar() {
        this.observadores = new ArrayList<>();
        this.nivelLux = 0;
        this.estadoLuz = "Oscuro";
    }

    public int getNivelLux() {
        return nivelLux;
    }

    public String getEstadoLuz() {
        return estadoLuz;
    }

    @Override
    public void registrarObservador(ObservadorLuz o) {
        observadores.add(o);
        System.out.println("[SISTEMA] Dispositivo actuador vinculado al sensor de luz.");
    }

    @Override
    public void desvincularObservador(ObservadorLuz o) {
        observadores.remove(o);
        System.out.println("[SISTEMA] Dispositivo actuador desvinculado del sensor de luz.");
    }

    @Override
    public void notificarObservadores() {
        for (ObservadorLuz o : observadores) {
            o.actualizarNivelLuz(nivelLux, estadoLuz);
        }
    }

    // Simulacion de variacion de luminosidad exterior
    public void cambiarLuminosidad(int nuevosLux) {
        this.nivelLux = nuevosLux;
        if (nuevosLux >= 40000) {
            this.estadoLuz = "Sol Intenso";
        } else if (nuevosLux >= 10000) {
            this.estadoLuz = "Luz Moderada";
        } else {
            this.estadoLuz = "Baja Luminosidad";
        }
        System.out.println("\n[SENSOR LUZ SOLAR] Nueva lectura: " + nuevosLux + " Lux (" + estadoLuz + ")");
        notificarObservadores();
    }
}

// 4. Observadores Concretos
class PersianasMotorizadas implements ObservadorLuz {
    @Override
    public void actualizarNivelLuz(int lux, String estadoLuz) {
        if ("Sol Intenso".equals(estadoLuz)) {
            System.out.println("[PERSIANAS MOTORIZADAS] Cerrando persianas completamente para evitar sobrecalentamiento.");
        } else if ("Luz Moderada".equals(estadoLuz)) {
            System.out.println("[PERSIANAS MOTORIZADAS] Ajustando persianas a posicion intermedia (50%).");
        } else {
            System.out.println("[PERSIANAS MOTORIZADAS] Abriendo persianas totalmente para aprovechar luz natural.");
        }
    }
}

class LucesInteriores implements ObservadorLuz {
    @Override
    public void actualizarNivelLuz(int lux, String estadoLuz) {
        if ("Sol Intenso".equals(estadoLuz)) {
            System.out.println("[LUCES INTERIORES] Apagando luces interiores por abundante luz solar.");
        } else if ("Luz Moderada".equals(estadoLuz)) {
            System.out.println("[LUCES INTERIORES] Atenuando luces interiores al 30% de intensidad.");
        } else {
            System.out.println("[LUCES INTERIORES] Encendiendo luces interiores al 100% de potencia.");
        }
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   AUTOMATIZACION DE PERSIANAS Y LUZ - OBSERVER   ");
        System.out.println("==================================================\n");

        SensorLuzSolar sensor = new SensorLuzSolar();

        ObservadorLuz persianas = new PersianasMotorizadas();
        ObservadorLuz luces = new LucesInteriores();

        System.out.println("--- Vinculando dispositivos actuadores ---");
        sensor.registrarObservador(persianas);
        sensor.registrarObservador(luces);

        // Lectura 1: Sol Intenso (50000 Lux)
        sensor.cambiarLuminosidad(50000);

        // Lectura 2: Luz Moderada (15000 Lux)
        sensor.cambiarLuminosidad(15000);

        // Lectura 3: Baja Luminosidad / Atardecer (2000 Lux)
        sensor.cambiarLuminosidad(2000);
    }
}