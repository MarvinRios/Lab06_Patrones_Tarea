public class MuestraPronostico implements Observer, ElementoDespliegue {
    private DatoDelTiempo datoDelTiempo;
    private float ultimaPresion;
    private String pronostico;

    public MuestraPronostico(DatoDelTiempo datoDelTiempo) {
        this.datoDelTiempo = datoDelTiempo;
        this.ultimaPresion = 0;  // valor inicial para la primera lectura
        datoDelTiempo.registerObserver(this);
    }

    @Override
    public void update(String message) {
        float presionActual = datoDelTiempo.getPresion();
        if (ultimaPresion == 0) {
            pronostico = "Mejorando el tiempo a pasar el dia!";
        } else if (presionActual > ultimaPresion) {
            pronostico = "Mejorando el tiempo a pasar el dia!";
        } else if (presionActual < ultimaPresion) {
            pronostico = "Tenga cuidado: dia frio y lluvioso";
        } else {
            pronostico = "Todo el dias se mantendra equlibrado";
        }
        ultimaPresion = presionActual;
        mostrar();
    }

    @Override
    public void mostrar() {
        System.out.println("Pronostico del tiempo: " + pronostico);
    }
}