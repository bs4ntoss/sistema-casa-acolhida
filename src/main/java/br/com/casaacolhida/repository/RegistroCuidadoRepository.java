package br.com.casaacolhida.repository;

import br.com.casaacolhida.entity.RegistroCuidado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroCuidadoRepository
        extends JpaRepository<RegistroCuidado, Long> {

}