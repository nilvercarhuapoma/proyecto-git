package pe.unas.plantas.presentation;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.unas.plantas.application.BebidasService;
import pe.unas.plantas.domain.Bebidas;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/bebidas")
public class BebidasController{
 private final BebidasService bebidasService;
 public BebidasController(BebidasService bebidasService){
    this.bebidasService=bebidasService;
 }

 @GetMapping("/listar")
 public List<Bebidas>Listar(){
    return bebidasService.Listar();
 }

 @PostMapping("/agregar")
 public String agregar(@RequestBody Bebidas bebidasn) {
     bebidasService.agregar(bebidasn);
     
     return "Bebida agregada";
 }
 @DeleteMapping("/eliminar")
 public String eliminar(@RequestParam String nombre){
    bebidasService.eliminar(nombre);
    return "Bebida elinada";
 }
 



 }
 




