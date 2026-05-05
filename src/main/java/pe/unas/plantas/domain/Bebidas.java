package pe.unas.plantas.domain;

public class Bebidas{
    public String nombre;
    public int precio;

    public Bebidas(String nombre, int precio){
        this.nombre=nombre;
        this.precio=precio;
    }
    
    public String setNombre(){
        return nombre;
    }
    public int setPrecio(){
        return precio;
    }
}