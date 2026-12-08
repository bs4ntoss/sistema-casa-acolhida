package br.com.casaacolhida.integration;

import br.com.casaacolhida.entity.Residente;
import br.com.casaacolhida.entity.Medicamento;
import br.com.casaacolhida.entity.RegistroCuidado;
import br.com.casaacolhida.repository.ResidenteRepository;
import br.com.casaacolhida.repository.MedicamentoRepository;
import br.com.casaacolhida.repository.RegistroCuidadoRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class CadastroIntegrationTest {

    @Autowired
    private ResidenteRepository residenteRepository;

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    @Autowired
    private RegistroCuidadoRepository registroCuidadoRepository;

    private Residente criarResidente() {
        Residente residente = new Residente();
        residente.setNome("Residente Teste Integracao");
        residente.setDataNascimento(LocalDate.of(1945, 5, 15));
        residente.setDataEntrada(LocalDate.now());

        return residenteRepository.saveAndFlush(residente);
    }

    @Test
    void deveCadastrarEConsultarResidente() {
        Residente residente = criarResidente();

        assertNotNull(residente.getId());

        Residente encontrado = residenteRepository
                .findById(residente.getId())
                .orElseThrow();

        assertEquals("Residente Teste Integracao",
                encontrado.getNome());
    }

    @Test
    void deveCadastrarMedicamentoVinculadoAoResidente() {
        Residente residente = criarResidente();

        Medicamento medicamento = new Medicamento();
        medicamento.setResidente(residente);
        medicamento.setNome("Medicamento Teste");
        medicamento.setDosagem("Dosagem de teste");
        medicamento.setHorario("08:00");
        medicamento.setObservacoes("Registro ficticio");

        Medicamento salvo =
                medicamentoRepository.saveAndFlush(medicamento);

        assertNotNull(salvo.getId());

        Medicamento encontrado = medicamentoRepository
                .findById(salvo.getId())
                .orElseThrow();

        assertEquals("Medicamento Teste", encontrado.getNome());
        assertEquals(residente.getId(),
                encontrado.getResidente().getId());
    }

    @Test
    void deveCadastrarCuidadoVinculadoAoResidente() {
        Residente residente = criarResidente();

        RegistroCuidado cuidado = new RegistroCuidado();
        cuidado.setResidente(residente);
        cuidado.setTipoCuidado("Banho");
        cuidado.setData(LocalDate.now());
        cuidado.setHorario(LocalTime.of(8, 0));
        cuidado.setObservacoes("Registro ficticio");

        RegistroCuidado salvo =
                registroCuidadoRepository.saveAndFlush(cuidado);

        assertNotNull(salvo.getId());

        RegistroCuidado encontrado = registroCuidadoRepository
                .findById(salvo.getId())
                .orElseThrow();

        assertEquals("Banho", encontrado.getTipoCuidado());
        assertEquals(residente.getId(),
                encontrado.getResidente().getId());
    }
}