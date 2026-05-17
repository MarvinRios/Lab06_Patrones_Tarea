public class MuestraTiempoActual implements Observer, ElementoDespliegue {
    private DatoDelTiempo datoDelTiempo;
    private float temperatura;
    private float humedad;

    public MuestraTiempoActual(DatoDelTiempo datoDelTiempo) {
        this.datoDelTiempo = datoDelTiempo;
        datoDelTiempo.registerObserver(this);
    }

    @Override
    public void update(String message) {
        this.temperatura = datoDelTiempo.getTemperatura();
        this.humedad = datoDelTiempo.getHumedad();
        mostrar();
    }

    @Override
    public void mostrar() {
        System.out.println("Condiciones del Tiempo Ahora: " + temperatura + " grados C " + humedad + "% humedad");
    }
}