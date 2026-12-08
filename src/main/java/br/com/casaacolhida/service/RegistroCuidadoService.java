package br.com.casaacolhida.service;

import br.com.casaacolhida.entity.RegistroCuidado;
import br.com.casaacolhida.entity.Residente;
import br.com.casaacolhida.repository.RegistroCuidadoRepository;
import br.com.casaacolhida.repository.ResidenteRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistroCuidadoService {

    private final RegistroCuidadoRepository registroCuidadoRepository;
    private final ResidenteRepository residenteRepository;

    public RegistroCuidadoService(
            RegistroCuidadoRepository registroCuidadoRepository,
            ResidenteRepository residenteRepository) {

        this.registroCuidadoRepository = registroCuidadoRepository;
        this.residenteRepository = residenteRepository;
    }

    public RegistroCuidado salvar(RegistroCuidado registroCuidado) {
        return registroCuidadoRepository.save(registroCuidado);
    }

    public List<RegistroCuidado> listarTodos() {
        return registroCuidadoRepository.findAll();
    }

    public List<Residente> listarResidentes() {
        return residenteRepository.findAll();
    }

    public Optional<Residente> buscarResidente(Long id) {
        if (id == null) {
            return Optional.empty();
        }

        return residenteRepository.findById(id);
    }
}