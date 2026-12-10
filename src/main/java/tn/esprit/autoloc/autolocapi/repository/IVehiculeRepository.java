package tn.esprit.autoloc.autolocapi.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Query(value = "SELECT * FROM vehicule WHERE id_vehicule = :idVehicule FOR UPDATE", nativeQuery = true)
    Optional<Vehicule> findForUpdateByIdVehicule(Long idVehicule);

    Optional<Vehicule> findByImmatriculation(String immatriculation);

    @Query("""
            select v from Vehicule v
            where lower(v.agence.ville) = lower(:ville)
              and v.categorie = :categorie
              and v.statut = tn.esprit.autoloc.autolocapi.domain.StatutVehicule.DISPONIBLE
              and not exists (
                  select r.idReservation from Reservation r
                  where r.vehicule = v
                    and (r.statut is null or r.statut in (
                        tn.esprit.autoloc.autolocapi.domain.StatutReservation.EN_ATTENTE,
                        tn.esprit.autoloc.autolocapi.domain.StatutReservation.CONFIRMEE
                    ))
                    and r.dateDebut <= :dateFin
                    and r.dateFin >= :dateDebut
              )
            order by v.idVehicule
            """)
    List<Vehicule> findDisponibles(@Param("ville") String ville,
                                   @Param("categorie") CategorieVehicule categorie,
                                   @Param("dateDebut") LocalDate dateDebut,
                                   @Param("dateFin") LocalDate dateFin);
}
