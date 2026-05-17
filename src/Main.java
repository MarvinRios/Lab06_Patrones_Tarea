public class Main {
    public static void main(String[] args) {
        DatoDelTiempo dato = new DatoDelTiempo();

        MuestraTiempoActual actual = new MuestraTiempoActual(dato);
        MuestraEstadistica estadisticas = new MuestraEstadistica(dato);
        MuestraPronostico pronostico = new MuestraPronostico(dato);

        System.out.println("SISTEMA DE MONITOREO DEL TIEMPO\n");
        dato.setMedidas(28.0f, 65.0f, 1013.0f);
        System.out.println();  // línea en blanco como separación

        dato.setMedidas(32.0f, 70.0f, 1009.0f);
        System.out.println();

        dato.setMedidas(30.0f, 90.0f, 1009.0f);
    }
}