public class Main {
    public static void main(String[] args) {
        System.out.println("\nUsando Compresor ZIP...");
        CreadorCompresor gestorZIP = new CreadorZIP();
        gestorZIP.ejecutarCompresion("documento.pdf");

        System.out.println("\nUsando Compresor TAR...");
        CreadorCompresor gestorTAR = new CreadorTAR();
        gestorTAR.ejecutarCompresion("carpeta_fotos");

        System.out.println("\nUsando Compresor GZ...");
        CreadorCompresor gestorGZ = new CreadorGZ();
        gestorGZ.ejecutarCompresion("base_datos.sql");
    }
}