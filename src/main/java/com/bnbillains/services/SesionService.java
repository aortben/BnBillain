package com.bnbillains.services;

import com.bnbillains.entities.Villano;
import com.bnbillains.repositories.VillanoRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Set;

/**
 * Datos del villano que ha iniciado sesión y permisos que tiene.
 */
@Service
public class SesionService {

    private static final Set<String> ROLES_GESTION = Set.of("ROLE_ADMIN", "ROLE_MANAGER");

    private final VillanoRepository villanoRepository;

    public SesionService(VillanoRepository villanoRepository) {
        this.villanoRepository = villanoRepository;
    }

    /** Villano que ha iniciado sesión. */
    public Villano villanoActual() {
        String username = autenticacion().getName();
        return villanoRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("Villano no encontrado: " + username));
    }

    /** Indica si puede gestionar los datos de cualquier villano. */
    public boolean esGestor() {
        return autenticacion().getAuthorities().stream()
                .anyMatch(a -> ROLES_GESTION.contains(a.getAuthority()));
    }

    /** Indica si puede ver los datos privados del villano: es él mismo o un gestor. */
    public boolean puedeVer(Villano villano) {
        return esGestor() || (villano != null && villano.getId().equals(villanoActual().getId()));
    }

    private Authentication autenticacion() {
        return SecurityContextHolder.getContext().getAuthentication();
    }
}
