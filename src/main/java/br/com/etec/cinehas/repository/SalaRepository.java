package br.com.etec.cinehas.repository;

import br.com.etec.cinehas.entity.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaRepository extends JpaRepository<Sala, Long> {

    /* Sala é a entidade mapeada com @Enity
    * Long é o tipo de campo ID */
}
