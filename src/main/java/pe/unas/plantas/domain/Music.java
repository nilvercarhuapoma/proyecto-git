package pe.unas.plantas.domain;

public class Music {
    private int id;
    public String nombre;
    public String genero;

    public Music(int id, String nombre, String genero){
        this.id=id;
        this.nombre=nombre;
        this.genero=genero;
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
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public String getGenero(){
        return genero;
    }
    public void setGenero(String genero){
        this.genero=genero;
    }


}
