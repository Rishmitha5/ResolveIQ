
package com.resolveiq.controller;


import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import com.resolveiq.entity.ServiceRequest;
import com.resolveiq.service.ServiceRequestService;
import com.resolveiq.entity.Incident;
import com.resolveiq.service.IncidentService;

@Controller
public class IncidentController {

    private final IncidentService incidentService;
    private final ServiceRequestService serviceRequestService;
    public IncidentController(
            IncidentService incidentService,
            ServiceRequestService serviceRequestService) {

        this.incidentService = incidentService;
        this.serviceRequestService = serviceRequestService;
    }


    @GetMapping("/dashboard")
    public String showDashboard(Model model) {

        List<Incident> allIncidents = incidentService.getAllIncidents();

        long total = allIncidents.size();

        long open = allIncidents.stream()
                .filter(i -> "OPEN".equals(i.getStatus()))
                .count();

        long inProgress = allIncidents.stream()
                .filter(i -> "IN_PROGRESS".equals(i.getStatus()))
                .count();

        long resolved = allIncidents.stream()
                .filter(i -> "RESOLVED".equals(i.getStatus()))
                .count();

        model.addAttribute("totalCount", total);
        model.addAttribute("openCount", open);
        model.addAttribute("inProgressCount", inProgress);
        model.addAttribute("resolvedCount", resolved);

        return "dashboard";
    }
    @GetMapping("/incidents")
    public String showIncidents(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            Model model) {

        List<Incident> allIncidents = incidentService.getAllIncidents();

        List<Incident> incidents = incidentService.searchIncidents(keyword);

        if (status != null && !status.isEmpty()) {
            incidents = incidents.stream()
                    .filter(i -> status.equals(i.getStatus()))
                    .toList();
        }

        long total = allIncidents.size();

        long open = allIncidents.stream()
                .filter(i -> "OPEN".equals(i.getStatus()))
                .count();

        long inProgress = allIncidents.stream()
                .filter(i -> "IN_PROGRESS".equals(i.getStatus()))
                .count();

        long resolved = allIncidents.stream()
                .filter(i -> "RESOLVED".equals(i.getStatus()))
                .count();

        model.addAttribute("incidents", incidents);
        model.addAttribute("incident", new Incident());
        model.addAttribute("totalCount", total);
        model.addAttribute("openCount", open);
        model.addAttribute("inProgressCount", inProgress);
        model.addAttribute("resolvedCount", resolved);
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedStatus", status);

        return "incidents";
    }

@PostMapping("/incidents")
public String createIncident(
        @Valid Incident incident,
        BindingResult result,
        Model model) {

    if (result.hasErrors()) {
        List<Incident> incidents = incidentService.getAllIncidents();

        model.addAttribute("incidents", incidents);
        model.addAttribute("totalCount", incidents.size());
        model.addAttribute("openCount", incidents.stream()
                .filter(i -> "OPEN".equals(i.getStatus())).count());
        model.addAttribute("inProgressCount", incidents.stream()
                .filter(i -> "IN_PROGRESS".equals(i.getStatus())).count());
        model.addAttribute("resolvedCount", incidents.stream()
                .filter(i -> "RESOLVED".equals(i.getStatus())).count());
        model.addAttribute("keyword", "");

        return "incidents";
    }

    incidentService.createIncident(incident);
    return "redirect:/incidents";
}

@PostMapping("/incidents/{id}/status")
public String updateIncidentStatus(
        @PathVariable Long id,
        @RequestParam String status) {

    incidentService.updateStatus(id, status);

    return "redirect:/incidents";
}
@PostMapping("/incidents/{id}/delete")
public String deleteIncident(@PathVariable Long id) {
    incidentService.deleteIncident(id);
    return "redirect:/incidents";
}		
@PostMapping("/service-requests")
public String createServiceRequest(
        @Valid ServiceRequest serviceRequest,
        BindingResult bindingResult,
        Model model) {

    if (bindingResult.hasErrors()) {
        model.addAttribute("requests", serviceRequestService.getAllRequests());
        return "service-requests";
    }

    serviceRequestService.createRequest(serviceRequest);
    return "redirect:/service-requests";
}
@GetMapping("/incidents/{id}")
public String viewIncident(@PathVariable Long id, Model model) {

    Incident incident = incidentService.getIncidentById(id);

    model.addAttribute("incident", incident);

    return "incident-details";
}
@GetMapping("/sla-monitoring")
public String slaMonitoring(Model model) {
    List<Incident> incidents = incidentService.getAllIncidents();
    model.addAttribute("incidents", incidents);
    return "sla-monitoring";
}
@GetMapping("/service-requests")
public String serviceRequests(Model model) {
    model.addAttribute("requests", serviceRequestService.getAllRequests());
    model.addAttribute("serviceRequest", new ServiceRequest());
    return "service-requests";
}
@GetMapping("/teams")
public String teams() {
    return "teams";
}
@GetMapping("/settings")
public String settings() {
    return "settings";
}
@PostMapping("/service-requests/{id}/status")
public String updateServiceRequestStatus(
        @PathVariable Long id,
        @RequestParam String status) {

    ServiceRequest request = serviceRequestService.getRequestById(id);
    request.setStatus(status);
    serviceRequestService.createRequest(request);

    return "redirect:/service-requests";
}
@PostMapping("/service-requests/{id}/delete")
public String deleteServiceRequest(@PathVariable Long id) {
    serviceRequestService.deleteRequest(id);
    return "redirect:/service-requests";
}
}
