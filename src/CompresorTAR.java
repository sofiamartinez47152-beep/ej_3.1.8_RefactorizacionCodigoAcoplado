public class CompresorTAR implements Compresor {
    @Override
    public void comprimir(String archivo){
        System.out.println("Empaquetando el archivo '" +archivo+ "' en formato .TAR (Sin compresión pesada).");
    }
}