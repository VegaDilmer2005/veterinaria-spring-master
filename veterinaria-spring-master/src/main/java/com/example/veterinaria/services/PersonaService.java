package com.example.veterinaria.services;

import com.example.veterinaria.model.Persona;
import com.example.veterinaria.repository.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonaService {
    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository){
        this.personaRepository = personaRepository;
    }
    //1. listar todas las Personas
    public List<Persona> listarTodas(){
        return personaRepository.findAll();
    }
    //2. obtener persona por id
    public Optional<Persona> buscarPorID(Integer id){
        return personaRepository.findById(id);
    }
    //3. crear persona
    public Persona crearPersona(Persona persona){
        return  personaRepository.save(persona);
    }
    //4. actualizar persona
    public Persona actualizarPersona(Integer id, Persona persona){
        persona.setId(id);
        return personaRepository.save(persona);
    }
    //5. eliminar pérsona
    public void eliminarPersona(Integer id){
        personaRepository.deleteById(id);
    }
}
