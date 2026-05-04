package pe.unas.plantas.application;

import java.util.ArrayList;
import java.util.*;
import org.springframework.stereotype.Service;

import pe.unas.plantas.domain.Citas;

@Service
public class CitasMedicas{
private List<Citas>citas=new ArrayList<>();
private int contador=4;
public CitasMedicas(){
    citas.add(new Citas(1, null, 0, 0));
}

public List<Citas>Listar(){
    return citas;
}
public void agregar(Citas citasn){
    citasn.setId(contador++);
    citas.add(citasn);

}
public void eliminar(int id){
    citas.removeIf(a->a.getId()==id);
}



}