
package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.autolocapi.dto.ContratDTO;
import tn.esprit.autoloc.autolocapi.service.IContratService;

@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;

    @PostMapping
    public ContratDTO create(@Valid @RequestBody ContratDTO contrat) {
        return contratService.create(contrat);
    }

    @GetMapping("/{id}")
    public ContratDTO findById(@PathVariable Long id) {
        return contratService.findById(id);
    }

    @GetMapping
    public List<ContratDTO> findAll() {
        return contratService.findAll();
    }

    @GetMapping("/par-client")
    public List<ContratDTO> findByClient(@RequestParam String nom, @RequestParam String prenom) {
        return contratService.findByClient(nom, prenom);
    }

    @PutMapping("/{id}")
    public ContratDTO update(@PathVariable Long id,
                          @Valid @RequestBody ContratDTO contrat) {
        return contratService.update(id, contrat);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        contratService.deleteById(id);
    }

    @PutMapping("/reservation")
    public ContratDTO affecterContratAReservation(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateSignature,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return contratService.affecterContratAReservation(dateSignature, dateDebut, dateFin);
    }

    @Operation(
            summary = "Lister les contrats valides qui arrivent à échéance dans les prochaines heures",
            description = "L'échéance tombe à minuit après le dernier jour de réservation, dans le fuseau de l'application."
    )
    @GetMapping("/echeance")
    public List<ContratDTO> findArrivantAEcheance(
            @Parameter(description = "Nombre d'heures strictement positif à partir de maintenant")
            @RequestParam int heures) {
        return contratService.findArrivantAEcheance(heures);
    }
}
