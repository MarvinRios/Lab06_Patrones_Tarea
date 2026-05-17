import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MuestraEstadistica implements Observer, ElementoDespliegue {
    private DatoDelTiempo datoDelTiempo;
    private List<Float> temperaturas;

    public MuestraEstadistica(DatoDelTiempo datoDelTiempo) {
        this.datoDelTiempo = datoDelTiempo;
        this.temperaturas = new ArrayList<>();
        datoDelTiempo.registerObserver(this);
    }

    @Override
    public void update(String message) {
        temperaturas.add(datoDelTiempo.getTemperatura());
        mostrar();
    }

    @Override
    public void mostrar() {
        float promedio = 0;
        float max = 0;
        float min = 0;
        if (!temperaturas.isEmpty()) {
            float suma = 0;
            for (Float t : temperaturas) {
                suma += t;
            }
            promedio = suma / temperaturas.size();
            max = Collections.max(temperaturas);
            min = Collections.min(temperaturas);
        }
        System.out.println("Estadisticas del Tiempo");
        System.out.println("Temperatura promedio: " + promedio);
        System.out.println("Temperatura maxima " + max);
        System.out.println("Temperatura minima " + min);
    }
}