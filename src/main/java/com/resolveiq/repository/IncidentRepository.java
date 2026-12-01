
package com.resolveiq.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resolveiq.entity.Incident;

public interface IncidentRepository
        extends JpaRepository<Incident, Long> {

}
