package cl.duoc.backend.service;

import cl.duoc.backend.model.Mascota;
import cl.duoc.backend.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MascotaService {
    
    @Autowired
    private MascotaRepository mascotaRepository;
    
    public List<Mascota> listarTodas() {
        return mascotaRepository.findByDisponibleTrue();
    }
    
    public Mascota obtenerPorId(Long id) {
        return mascotaRepository.findById(id).orElse(null);
    }
    
    public Mascota guardar(Mascota mascota) {
        return mascotaRepository.save(mascota);
    }
    
    public void eliminar(Long id) {
        Mascota mascota = obtenerPorId(id);
        if (mascota != null) {
            mascota.setDisponible(false);
            mascotaRepository.save(mascota);
        }
    }
    
    public List<Mascota> buscarPorCriterios(String especie, Integer edad, String ubicacion, String genero) {
        return mascotaRepository.buscarPorCriterios(especie, edad, ubicacion, genero);
    }
}