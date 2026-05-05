package pe.unas.plantas.presentation;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.unas.plantas.application.MusicaService;
import pe.unas.plantas.domain.Music;

import java.util.*;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/music")
public class MusicaController {
    private final MusicaService musicaService;
    public MusicaController(MusicaService musicaService){
        this.musicaService=musicaService;
    }
    @GetMapping("/listar")
    public List<Music>Listar(){
       return musicaService.Listar();

    }

    @PostMapping("/agregar")
    public String agregar(@RequestBody Music musicn) {
        musicaService.agregar(musicn);
        
        return "Musica agregada";
    }
    
    @DeleteMapping("/Eliminar")
    public String eliminar(@PathVariable int id){
          musicaService.eliminar(id);
          return "Musica eliminada";
    }
    @GetMapping("/total")
    public int total(){
       return  musicaService.total();
    }
    
    @PutMapping("/actualizar")
    public String actualizar(@RequestBody Music musicn){
        musicaService.actualizar(musicn);
        return "Musica actualizada";

    }

    
    

}
