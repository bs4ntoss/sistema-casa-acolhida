package br.com.casaacolhida.service;

import br.com.casaacolhida.entity.RegistroCuidado;
import br.com.casaacolhida.repository.RegistroCuidadoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RegistroCuidadoService {

    private final RegistroCuidadoRepository registroCuidadoRepository;

    public RegistroCuidadoService(
            RegistroCuidadoRepository registroCuidadoRepository) {

        this.registroCuidadoRepository = registroCuidadoRepository;
    }

    public RegistroCuidado salvar(RegistroCuidado registroCuidado) {
        return registroCuidadoRepository.save(registroCuidado);
    }

    public List<RegistroCuidado> listarTodos() {
        return registroCuidadoRepository.findAll();
    }
}