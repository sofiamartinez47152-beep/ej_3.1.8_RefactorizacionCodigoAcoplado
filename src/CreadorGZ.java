public class CreadorGZ extends CreadorCompresor {
    @Override
    public Compresor crearCompresor(){
        return new CompresorGZ(); //Fábrica especializada en GZ
    }
}