package com.mb.common.service;





import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.mb.common.dto.PatientDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;



@Service
@Slf4j
@RequiredArgsConstructor
public class PatientService {

    private final WebClient webClient;
    private final MedplumAuthService authService;

 

    // CREATE
    public Map createPatient(PatientDTO dto) {
        Map<String, Object> fhirPatient = buildFhirPatient(dto);

        return webClient.post()
                .uri("/fhir/R4/Patient")
                .header("Authorization", "Bearer " + authService.getAccessToken())
                .bodyValue(fhirPatient)
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }

    // GET BY ID
    public Map getPatient(String id) {
        return webClient.get()
                .uri("/fhir/R4/Patient/" + id)
                .header("Authorization", "Bearer " + authService.getAccessToken())
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }

    // GET ALL / SEARCH
    public Map searchPatients(String name) {
        String uri = name != null
                ? "/fhir/R4/Patient?name=" + name
                : "/fhir/R4/Patient";

        return webClient.get()
                .uri(uri)
                .header("Authorization", "Bearer " + authService.getAccessToken())
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }

    // UPDATE
    public Map updatePatient(String id, PatientDTO dto) {
        Map<String, Object> fhirPatient = buildFhirPatient(dto);
        fhirPatient.put("id", id);

        return webClient.put()
                .uri("/fhir/R4/Patient/" + id)
                .header("Authorization", "Bearer " + authService.getAccessToken())
                .bodyValue(fhirPatient)
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }

    // DELETE
    public void deletePatient(String id) {
        webClient.delete()
                .uri("/fhir/R4/Patient/" + id)
                .header("Authorization", "Bearer " + authService.getAccessToken())
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }

    // Maps your DTO → FHIR Patient resource
    private Map<String, Object> buildFhirPatient(PatientDTO dto) {
        return Map.of(
            "resourceType", "Patient",
            "name", List.of(Map.of(
                "family", dto.getLastName(),
                "given", List.of(dto.getFirstName())
            )),
            "gender", dto.getGender(),
            "birthDate", dto.getBirthDate(),
            "telecom", List.of(Map.of(
                "system", "phone",
                "value", dto.getPhone()
            ))
        );
    }
}