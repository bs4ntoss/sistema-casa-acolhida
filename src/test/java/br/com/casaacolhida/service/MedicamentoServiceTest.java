package br.com.casaacolhida.service;

import br.com.casaacolhida.entity.Medicamento;
import br.com.casaacolhida.repository.MedicamentoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MedicamentoServiceTest {

    private MedicamentoRepository repository;
    private MedicamentoService service;

    @BeforeEach
    void configurar() {
        repository = mock(MedicamentoRepository.class);
        service = new MedicamentoService(repository);
    }

    @Test
    void deveSalvarMedicamento() {
        Medicamento medicamento = new Medicamento();
        medicamento.setNome("Medicamento Teste");
        medicamento.setDosagem("Dosagem de teste");
        medicamento.setHorario("08:00");

        when(repository.save(medicamento)).thenReturn(medicamento);

        Medicamento resultado = service.salvar(medicamento);

        assertNotNull(resultado);
        assertEquals("Medicamento Teste", resultado.getNome());
        assertEquals("Dosagem de teste", resultado.getDosagem());
        assertEquals("08:00", resultado.getHorario());

        verify(repository).save(medicamento);
    }

    @Test
    void deveListarMedicamentos() {
        Medicamento medicamento = new Medicamento();
        medicamento.setNome("Medicamento Teste");

        when(repository.findAll()).thenReturn(List.of(medicamento));

        List<Medicamento> resultado = service.listarTodos();

        assertEquals(1, resultado.size());
        assertEquals("Medicamento Teste", resultado.get(0).getNome());

        verify(repository).findAll();
    }

    @Test
    void deveRetornarListaVazia() {
        when(repository.findAll()).thenReturn(List.of());

        List<Medicamento> resultado = service.listarTodos();

        assertTrue(resultado.isEmpty());

        verify(repository).findAll();
    }
}