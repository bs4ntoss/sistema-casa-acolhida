
package br.com.casaacolhida.service;

import br.com.casaacolhida.entity.Residente;
import br.com.casaacolhida.repository.ResidenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResidenteService {

    private final ResidenteRepository residenteRepository;

    public ResidenteService(ResidenteRepository residenteRepository) {
        this.residenteRepository = residenteRepository;
    }

    public Residente salvar(Residente residente) {
        return residenteRepository.save(residente);
    }

    public List<Residente> listarTodos() {
        return residenteRepository.findAll();
    }
}
