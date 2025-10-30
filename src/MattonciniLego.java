public class MattonciniLego {
    private double lunghezza;
    private double larghezza;
    private double altezza;
    private double peso;
    private int rosso;
    private int verde;
    private int blu;

    public MattonciniLego(double lunghezza, double larghezza, double altezza, double peso, int rosso, int verde, int blu) {
        this.lunghezza = lunghezza;
        this.larghezza = larghezza;
        this.altezza = altezza;
        this.peso = peso;
        this.rosso = rosso;
        this.verde = verde;
        this.blu = blu;
        if (rosso > 255 || rosso < 0) {
            System.out.println("cambia il colore del rosso");
        }
        if (verde > 255 || verde < 0) {
            System.out.println("cambia il colore del verde");
        }
        if (blu > 255 || blu < 0) {
            System.out.println("cambia il colore del blu");
        }
    }
}

