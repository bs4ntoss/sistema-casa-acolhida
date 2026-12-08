package br.com.casaacolhida.service;

import br.com.casaacolhida.entity.Medicamento;
import br.com.casaacolhida.repository.MedicamentoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;

    public MedicamentoService(
            MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    public Medicamento salvar(Medicamento medicamento) {
        return medicamentoRepository.save(medicamento);
    }

    public List<Medicamento> listarTodos() {
        return medicamentoRepository.findAll();
    }
}