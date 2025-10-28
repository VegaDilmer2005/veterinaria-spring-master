package com.example.veterinaria.services;

import com.example.veterinaria.model.Mascota;
import com.example.veterinaria.repository.MascotaRepositoy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaService {
    private final  MascotaRepositoy mascotaRepositoy;

    public MascotaService(MascotaRepositoy mascotaRepositoy){
        this.mascotaRepositoy = mascotaRepositoy;
    }
    //1. listar todas las mascotas
    public List<Mascota> listarTodas(){
        return mascotaRepositoy.findAll();
    }
    //2. obtener mascota por id
    public Optional<Mascota> buscarPorID(Integer id){
        return mascotaRepositoy.findById(id);
    }
    //3. crear mascota
    public Mascota crearMascota(Mascota mascota){
        return  mascotaRepositoy.save(mascota);
    }
    //4. actualizar mascota
    public Mascota actualizarMascota(Integer id, Mascota mascota){
        mascota.setId(id);
        return mascotaRepositoy.save(mascota);
    }
    //5. eliminar mascota
    public void eliminarMascota(Integer id){
        mascotaRepositoy.deleteById(id);
    }
}
