public class Raton_Secuencial {
    private String nombre;
    private int tiempoAlimentacion;

    public Raton_Secuencial(String nombre, int tiempoAlimentacion) {
        this.nombre = nombre;
        this.tiempoAlimentacion = tiempoAlimentacion;
    }
    public void comer() {
        try {
            System.out.println("El ratón " + this.nombre + " ha empezado a comer");
            Thread.sleep(this.tiempoAlimentacion * 1000);
            System.out.println("El ratón " + this.nombre + " ya ha terminado de comer");
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        RatonSecuencial raton1 = new RatonSecuencial("1", 4);
        RatonSecuencial raton2 = new RatonSecuencial("2", 5);
        RatonSecuencial raton3 = new RatonSecuencial("3", 3);
        RatonSecuencial raton4 = new RatonSecuencial("4", 6);
        raton1.comer();
        raton2.comer();
    }

}
