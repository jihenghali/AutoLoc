package tn.esprit.autoloc.autolocapi.repository;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    List<Contrat> findByReservation_Client_NomIgnoreCaseAndReservation_Client_PrenomIgnoreCase(
            String nom, String prenom);

    @Query(value = "SELECT * FROM contrat WHERE date_signature = :dateSignature LIMIT 2 FOR UPDATE", nativeQuery = true)
    List<Contrat> findTop2ByDateSignature(LocalDate dateSignature);

    boolean existsByReservationIdReservation(Long idReservation);

    List<Contrat> findByValideTrueAndReservationDateFinBetween(LocalDate debut, LocalDate fin);

    @Query("""
            select c from Contrat c
            join c.reservation r
            where c.valide = true and r.dateFin between :debut and :fin
            order by r.dateFin, c.idContrat
            """)
    List<Contrat> findArrivantAEcheance(@Param("debut") LocalDate debut, @Param("fin") LocalDate fin);
}
