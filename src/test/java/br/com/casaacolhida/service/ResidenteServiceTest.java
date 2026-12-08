package br.com.casaacolhida.service;

import br.com.casaacolhida.entity.Residente;
import br.com.casaacolhida.repository.ResidenteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ResidenteServiceTest {

    private ResidenteRepository repository;
    private ResidenteService service;

    @BeforeEach
    void configurar() {
        repository = mock(ResidenteRepository.class);
        service = new ResidenteService(repository);
    }

    @Test
    void deveSalvarResidente() {
        Residente residente = new Residente();
        residente.setNome("Residente Teste");

        when(repository.save(residente)).thenReturn(residente);

        Residente resultado = service.salvar(residente);

        assertNotNull(resultado);
        assertEquals("Residente Teste", resultado.getNome());
        verify(repository).save(residente);
    }

    @Test
    void deveListarResidentes() {
        Residente residente = new Residente();
        residente.setNome("Residente Teste");

        when(repository.findAll()).thenReturn(List.of(residente));

        List<Residente> resultado = service.listarTodos();

        assertEquals(1, resultado.size());
        assertEquals("Residente Teste", resultado.get(0).getNome());
        verify(repository).findAll();
    }

    @Test
    void deveRetornarListaVazia() {
        when(repository.findAll()).thenReturn(List.of());

        List<Residente> resultado = service.listarTodos();

        assertTrue(resultado.isEmpty());
        verify(repository).findAll();
    }
}