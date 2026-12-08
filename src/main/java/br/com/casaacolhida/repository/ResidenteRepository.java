
package br.com.casaacolhida.repository;

import br.com.casaacolhida.entity.Residente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResidenteRepository extends JpaRepository<Residente, Long> {

}
