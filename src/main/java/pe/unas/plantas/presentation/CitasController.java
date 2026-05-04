package pe.unas.plantas.presentation;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.unas.plantas.application.CitasMedicas;
import pe.unas.plantas.domain.Citas;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/citas")
public class CitasController{
    private CitasMedicas citasMedicas;
    public CitasController(CitasMedicas citasMedicas){
        this.citasMedicas=citasMedicas;
    }

    @GetMapping("/listar")
    public List<Citas>Listar(){
        return citasMedicas.Listar();

    }

    @PostMapping("/agregar")
    public String agreagr(@RequestBody Citas citas) {
        citasMedicas.agregar(citas);
        
        return "Cita agregada";
    }

    @DeleteMapping
    public String eliminar(int id){
        citasMedicas.eliminar(id);
        return "Cita eliminada";
    }
    
    
    
}

