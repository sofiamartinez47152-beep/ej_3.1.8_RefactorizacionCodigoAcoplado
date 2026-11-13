public class CompresorGZ implements Compresor {
    @Override
    public void comprimir(String archivo){
        System.out.println("Comprimiendo el archivo '" +archivo+ "' en formato GZ (Alta eficiencia GZIP).");
    }
}