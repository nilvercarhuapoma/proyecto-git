package pe.unas.plantas.application;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import pe.unas.plantas.domain.Bebidas;
import java.util.*;
@Service
public class BebidasService{
    private List<Bebidas>bebidas=new ArrayList<>();
    public BebidasService(){
        bebidas.add(new Bebidas("Vino", 12));
    }

    public List<Bebidas>Listar(){
        return bebidas;
    }

    public void agregar(Bebidas bebidasn){
        bebidas.add(bebidasn);
    }

    public void eliminar (String nombre){
        bebidas.remove(nombre);
    }


}