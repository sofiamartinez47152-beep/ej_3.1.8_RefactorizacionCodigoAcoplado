public class CompresorZIP implements Compresor {
    @Override
    public void comprimir(String archivo){
        System.out.println("Comprimiendo el archivo '" +archivo+ "' en formato .ZIP (Compresión estándar).");
    }
}