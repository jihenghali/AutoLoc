
package tn.esprit.autoloc.autolocapi.service;

import java.time.LocalDate;

import java.util.List;
import tn.esprit.autoloc.autolocapi.dto.ContratDTO;

public interface IContratService {

    ContratDTO create(ContratDTO contrat);

    ContratDTO findById(Long id);

    List<ContratDTO> findAll();
    List<ContratDTO> findByClient(String nom, String prenom);

    ContratDTO update(Long id, ContratDTO contrat);

    void deleteById(Long id);

    ContratDTO affecterContratAReservation(LocalDate dateSignature, LocalDate dateDebut, LocalDate dateFin);

    List<ContratDTO> findArrivantAEcheance(int heures);
}
