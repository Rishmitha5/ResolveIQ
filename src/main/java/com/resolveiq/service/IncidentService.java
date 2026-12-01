
package com.resolveiq.service;

import java.util.List;

import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import com.resolveiq.entity.Incident;
import com.resolveiq.repository.IncidentRepository;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public Incident createIncident(Incident incident) {
        return incidentRepository.save(incident);
    }

    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

public Incident updateStatus(Long id, String status) {
    Incident incident = incidentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Incident not found"));

    incident.setStatus(status);

    return incidentRepository.save(incident);
}

public Incident getIncidentById(Long id) {
    return incidentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Incident not found"));
}

public List<Incident> searchIncidents(String keyword) {

    List<Incident> incidents = incidentRepository.findAll();

    if (keyword == null || keyword.trim().isEmpty()) {
        return incidents;
    }

    String search = keyword.toLowerCase().trim();

    return incidents.stream()
            .filter(incident ->
                    incident.getTitle().toLowerCase().contains(search)
                    || incident.getCategory().toLowerCase().contains(search)
                    || incident.getDescription().toLowerCase().contains(search))
            .collect(Collectors.toList());
}
public void deleteIncident(Long id) {
    incidentRepository.deleteById(id);
}

}
