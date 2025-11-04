package com.example.veterinaria.controller;

import com.example.veterinaria.model.Persona;
import com.example.veterinaria.services.PersonaService;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityReturnValueHandler;

import java.util.List;
@RestController
@RequestMapping("/api/persona")
public class PersonaController {
    private final PersonaService personaService;

    public PersonaController(PersonaService personaService){
        this.personaService = personaService;
    }

    @GetMapping
    public List<Persona> obtenerPersonas(){
        return personaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Persona>
    obtenerPersonaPorId(@PathVariable Integer id){
        return personaService.buscarPorID(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<?> crearPersona(@RequestBody Persona persona){


        if(persona.getNombre()== null ){
            return ResponseEntity.badRequest().body("el campo Nombre es obligatorio");
        }

        if(persona.getApellidos()== null){
            return ResponseEntity.badRequest().body("el campo Apellido es obligatorio");
        }

        if(persona.getDni() == null){
            return ResponseEntity.badRequest().body("el campo Dni es obligatorio");
        }

        if(persona.getTelefono() == null){
            return ResponseEntity.badRequest().body("el campo Telefono es obligatorio");
        }

        return ResponseEntity.ok(personaService.crearPersona(persona));

    }

}