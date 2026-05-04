package pe.unas.plantas.domain;

public class Citas{
private int id;
public String nombre;
public int dni;
public int telefono;

public Citas(int id, String nombre, int dni, int telefono){
    this.id=id;
    this.nombre=nombre;
    this.dni=dni;
    this.telefono=telefono;
}

public int getId(){
return id;

}
public void setId(int id){
    this.id=id;
}
public String getNombre(){
    return nombre;

}
public int getDni(){
    return dni;
}
public int getTelefono(){
    return telefono;
}
}