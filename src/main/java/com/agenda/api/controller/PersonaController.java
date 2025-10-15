package com.agenda.api.controller;

import com.agenda.api.model.Persona;
import com.agenda.api.repository.PersonaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/personas")
@CrossOrigin(origins = "*")
public class PersonaController {

    @Autowired
    private PersonaRepository personaRepository;

    /**
     * GET /api/personas - Listar todas las personas
     */
    @GetMapping
    public ResponseEntity<List<Persona>> listarTodas() {
        List<Persona> personas = personaRepository.findAll();
        return ResponseEntity.ok(personas);
    }

    /**
     * GET /api/personas/{id} - Obtener una persona por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        Optional<Persona> persona = personaRepository.findById(id);

        if (persona.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", "Persona no encontrada con id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }

        return ResponseEntity.ok(persona.get());
    }

    /**
     * POST /api/personas - Crear una nueva persona
     */
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Persona persona) {
        // Verificar si el email ya existe
        if (personaRepository.existsByEmail(persona.getEmail())) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", "Ya existe una persona con el email: " + persona.getEmail());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        Persona nuevaPersona = personaRepository.save(persona);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaPersona);
    }

    /**
     * PUT /api/personas/{id} - Actualizar una persona existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Persona personaActualizada) {
        Optional<Persona> personaExistente = personaRepository.findById(id);

        if (personaExistente.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", "Persona no encontrada con id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }

        Persona persona = personaExistente.get();

        // Verificar si el email está siendo cambiado y ya existe
        if (personaActualizada.getEmail() != null &&
            !persona.getEmail().equals(personaActualizada.getEmail()) &&
            personaRepository.existsByEmail(personaActualizada.getEmail())) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", "Ya existe una persona con el email: " + personaActualizada.getEmail());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        // Actualizar solo los campos que no sean nulos
        if (personaActualizada.getNombre() != null) {
            persona.setNombre(personaActualizada.getNombre());
        }
        if (personaActualizada.getApellido() != null) {
            persona.setApellido(personaActualizada.getApellido());
        }
        if (personaActualizada.getEmail() != null) {
            persona.setEmail(personaActualizada.getEmail());
        }
        if (personaActualizada.getTelefono() != null) {
            persona.setTelefono(personaActualizada.getTelefono());
        }
        if (personaActualizada.getDireccion() != null) {
            persona.setDireccion(personaActualizada.getDireccion());
        }

        Persona personaGuardada = personaRepository.save(persona);
        return ResponseEntity.ok(personaGuardada);
    }

    /**
     * DELETE /api/personas/{id} - Eliminar una persona
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<Persona> persona = personaRepository.findById(id);

        if (persona.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", "Persona no encontrada con id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }

        personaRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
