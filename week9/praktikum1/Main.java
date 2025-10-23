public class Main {
    public static void main(String[] args) {
        Sapi sapi = new Sapi("Sapi Perah", 4, false);
        Burung burung = new Burung("Elang", 2, true);

        sapi.isHewan();
        sapi.bersuara();

        burung.isHewan();
        burung.bersuara();
    }
}
