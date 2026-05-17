import java.util.ArrayList;
import java.util.List;

public class DatoDelTiempo implements Subject {
    private float temperatura;
    private float humedad;
    private float presion;
    private List<Observer> observers;

    public DatoDelTiempo() {
        observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update("");
        }
    }

    public void setMedidas(float temperatura, float humedad, float presion) {
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.presion = presion;
        notifyObservers();
    }

    public float getTemperatura() {
        return temperatura;
    }

    public float getHumedad() {
        return humedad;
    }

    public float getPresion() {
        return presion;
    }
}