public class CreadorTAR extends CreadorCompresor {
    @Override
    public Compresor crearCompresor(){
        return new CompresorTAR(); //Fábrica especializada en TAR
    }
}