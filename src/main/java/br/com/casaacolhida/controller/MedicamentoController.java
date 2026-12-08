package br.com.casaacolhida.controller;

import br.com.casaacolhida.entity.Medicamento;
import br.com.casaacolhida.entity.Residente;
import br.com.casaacolhida.service.MedicamentoService;
import br.com.casaacolhida.repository.ResidenteRepository;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/medicamentos")
public class MedicamentoController {

    private final MedicamentoService medicamentoService;
    private final ResidenteRepository residenteRepository;

    public MedicamentoController(
            MedicamentoService medicamentoService,
            ResidenteRepository residenteRepository) {

        this.medicamentoService = medicamentoService;
        this.residenteRepository = residenteRepository;
    }

    @GetMapping("/cadastro")
    public String cadastro(Model model) {

        model.addAttribute("medicamento", new Medicamento());
        model.addAttribute("residentes", residenteRepository.findAll());

        return "medicamentos/cadastro";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("medicamento") Medicamento medicamento,
            BindingResult resultado,
            Model model) {

        Residente residente = medicamento.getResidente();

        if (residente == null || residente.getId() == null
                || !residenteRepository.existsById(residente.getId())) {

            resultado.rejectValue(
                    "residente",
                    "residente.invalido",
                    "Selecione um residente válido.");
        }

        if (resultado.hasErrors()) {

            model.addAttribute(
                    "residentes",
                    residenteRepository.findAll());

            return "medicamentos/cadastro";
        }

        medicamento.setId(null);

        medicamento.setResidente(
                residenteRepository.findById(residente.getId())
                        .orElseThrow());

        medicamentoService.salvar(medicamento);

        return "redirect:/medicamentos";
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "medicamentos",
                medicamentoService.listarTodos());

        return "medicamentos/lista";
    }
}