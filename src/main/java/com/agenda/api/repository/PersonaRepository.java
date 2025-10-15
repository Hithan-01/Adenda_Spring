package com.agenda.api.repository;

import com.agenda.api.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {

    /**
     * Busca una persona por su email
     * @param email el email a buscar
     * @return Optional con la persona si existe
     */
    Optional<Persona> findByEmail(String email);

    /**
     * Verifica si existe una persona con el email dado
     * @param email el email a verificar
     * @return true si existe, false si no
     */
    boolean existsByEmail(String email);
}
