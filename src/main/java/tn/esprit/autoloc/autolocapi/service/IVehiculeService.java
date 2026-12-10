package tn.esprit.autoloc.autolocapi.service;



import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.dto.VehiculeDTO;

public interface IVehiculeService {

    VehiculeDTO create(VehiculeDTO vehiculeDTO);

    VehiculeDTO findById(Long id);

    List<VehiculeDTO> findAll();

    VehiculeDTO update(Long id, VehiculeDTO vehiculeDTO);

    void deleteById(Long id);

    VehiculeDTO affecterVehiculeAEquipement(Long idVehicule, Long idEquipement);

    VehiculeDTO affecterMaintenanceAvehicule(String description, String immatriculation);

    List<VehiculeDTO> findDisponibles(String ville, CategorieVehicule categorie,
                                      LocalDate dateDebut, LocalDate dateFin);
}
