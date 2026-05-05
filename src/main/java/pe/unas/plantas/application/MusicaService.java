package pe.unas.plantas.application;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import pe.unas.plantas.domain.Music;
import java.util.*;
@Service
public class MusicaService {
    private List<Music>musicas=new ArrayList<>();
    public int contador=4;

    public MusicaService(){
        musicas.add(new Music(1, "Trean al sur","Rock"));
    }

    public List<Music>Listar(){
        return musicas;
    }
    
    public void agregar(Music musicn){
        musicn.setId(contador++);
        musicas.add(musicn);

    }

    public void eliminar (int id){
        musicas.removeIf(a->a.getId()==id);
    }

    public int total(){
        return musicas.size();
    }

   public void actualizar(Music musicNueva){
      for(Music m: musicas){
        if(m.getId()==musicNueva.getId()){
            m.setNombre(musicNueva.getNombre());
            m.setGenero(musicNueva.getGenero());
            break;

        }
      }
   }

    


}