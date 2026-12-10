package tn.esprit.autoloc.autolocapi.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.dto.ClientReservationsDTO;

public interface IClientRepository extends JpaRepository<Client, Long> {

    List<Client> findTop2ByNomIgnoreCaseAndPrenomIgnoreCase(String nom, String prenom);

    @Query("""
            select new tn.esprit.autoloc.autolocapi.dto.ClientReservationsDTO(
                c.idClient, c.nom, c.prenom, count(r.idReservation)
            )
            from Client c join c.reservations r
            group by c.idClient, c.nom, c.prenom
            order by count(r.idReservation) desc, c.idClient asc
            """)
    List<ClientReservationsDTO> findTopClientsParReservations(Pageable pageable);
}
