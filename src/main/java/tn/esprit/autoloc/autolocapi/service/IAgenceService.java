
package tn.esprit.autoloc.autolocapi.service;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.autolocapi.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.dto.ChiffreAffairesAgenceDTO;

public interface IAgenceService {

    AgenceDTO create(AgenceDTO agence);

    AgenceDTO findById(Long id);

    List<AgenceDTO> findAll();
    List<AgenceDTO> findByMontantContrat(BigDecimal montantMin);

    AgenceDTO update(Long id, AgenceDTO agence);

    void deleteById(Long id);

    List<ChiffreAffairesAgenceDTO> findChiffreAffairesParAgence();
}
