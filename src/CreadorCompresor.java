public abstract class CreadorCompresor {
    public abstract Compresor crearCompresor(); //Metodo fábrica: Las subclases deciden el compresor
    //Lógica de negocio central totalmente limpia (sin if/switch)
    public void ejecutarCompresion(String archivo){
        Compresor compresor = crearCompresor(); //Pide el objeto a la fábrica correspondiente
        System.out.println("Preparando entorno de archivos y permisos...");
        compresor.comprimir(archivo); //Usa el compresor de forma genérica
    }
}