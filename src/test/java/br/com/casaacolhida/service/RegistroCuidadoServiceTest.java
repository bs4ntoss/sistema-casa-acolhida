package br.com.casaacolhida.service;

import br.com.casaacolhida.entity.RegistroCuidado;
import br.com.casaacolhida.entity.Residente;
import br.com.casaacolhida.repository.RegistroCuidadoRepository;
import br.com.casaacolhida.repository.ResidenteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RegistroCuidadoServiceTest {

    private RegistroCuidadoRepository repository;
    private ResidenteRepository residenteRepository;
    private RegistroCuidadoService service;

    @BeforeEach
    void configurar() {
        repository = mock(RegistroCuidadoRepository.class);
        residenteRepository = mock(ResidenteRepository.class);

        service = new RegistroCuidadoService(
                repository, residenteRepository);
    }

    @Test
    void deveSalvarRegistroCuidado() {
        RegistroCuidado cuidado = new RegistroCuidado();
        cuidado.setTipoCuidado("Banho");

        when(repository.save(cuidado)).thenReturn(cuidado);

        RegistroCuidado resultado = service.salvar(cuidado);

        assertNotNull(resultado);
        assertEquals("Banho", resultado.getTipoCuidado());
        verify(repository).save(cuidado);
    }

    @Test
    void deveListarCuidados() {
        RegistroCuidado cuidado = new RegistroCuidado();
        cuidado.setTipoCuidado("Alimentação");

        when(repository.findAll()).thenReturn(List.of(cuidado));

        List<RegistroCuidado> resultado = service.listarTodos();

        assertEquals(1, resultado.size());
        assertEquals("Alimentação", resultado.get(0).getTipoCuidado());
        verify(repository).findAll();
    }

    @Test
    void deveListarResidentes() {
        Residente residente = new Residente();
        residente.setNome("Residente Teste");

        when(residenteRepository.findAll())
                .thenReturn(List.of(residente));

        assertEquals(1, service.listarResidentes().size());
        verify(residenteRepository).findAll();
    }

    @Test
    void deveEncontrarResidenteExistente() {
        Residente residente = new Residente();

        when(residenteRepository.findById(1L))
                .thenReturn(Optional.of(residente));

        assertEquals(Optional.of(residente),
                service.buscarResidente(1L));

        verify(residenteRepository).findById(1L);
    }

    @Test
    void deveRetornarVazioParaResidenteInexistente() {
        when(residenteRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertTrue(service.buscarResidente(999L).isEmpty());
        verify(residenteRepository).findById(999L);
    }

    @Test
    void deveRetornarVazioParaIdNulo() {
        assertTrue(service.buscarResidente(null).isEmpty());
        verifyNoInteractions(residenteRepository);
    }
}