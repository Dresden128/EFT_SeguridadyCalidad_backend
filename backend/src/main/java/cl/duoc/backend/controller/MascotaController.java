package cl.duoc.backend.controller;

import cl.duoc.backend.model.Mascota;
import cl.duoc.backend.service.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin(origins = "*")
public class MascotaController {
    
    @Autowired
    private MascotaService mascotaService;
    
    // API PÚBLICA - Listar todas las mascotas disponibles
    @GetMapping
    public ResponseEntity<List<Mascota>> listar() {
        return ResponseEntity.ok(mascotaService.listarTodas());
    }
    
    // API PÚBLICA - Buscar por criterios
    @GetMapping("/buscar")
    public ResponseEntity<List<Mascota>> buscar(
            @RequestParam(required = false) String especie,
            @RequestParam(required = false) Integer edad,
            @RequestParam(required = false) String ubicacion,
            @RequestParam(required = false) String genero) {
        return ResponseEntity.ok(mascotaService.buscarPorCriterios(especie, edad, ubicacion, genero));
    }
    
    // API PÚBLICA - Obtener una mascota por ID
    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtener(@PathVariable Long id) {
        Mascota mascota = mascotaService.obtenerPorId(id);
        if (mascota != null) {
            return ResponseEntity.ok(mascota);
        }
        return ResponseEntity.notFound().build();
    }
    
    // API PRIVADA - Crear nueva mascota
    @PostMapping
    public ResponseEntity<Mascota> crear(@RequestBody Mascota mascota) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mascotaService.guardar(mascota));
    }
    
    // API PRIVADA - Actualizar mascota
    @PutMapping("/{id}")
    public ResponseEntity<Mascota> actualizar(@PathVariable Long id, @RequestBody Mascota mascota) {
        Mascota existente = mascotaService.obtenerPorId(id);
        if (existente != null) {
            mascota.setId(id);
            return ResponseEntity.ok(mascotaService.guardar(mascota));
        }
        return ResponseEntity.notFound().build();
    }
    
    // API PRIVADA - Eliminar mascota
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        mascotaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}