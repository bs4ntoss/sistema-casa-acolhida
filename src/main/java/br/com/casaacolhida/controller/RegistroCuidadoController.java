package br.com.casaacolhida.controller;

import br.com.casaacolhida.entity.RegistroCuidado;
import br.com.casaacolhida.entity.Residente;
import br.com.casaacolhida.repository.ResidenteRepository;
import br.com.casaacolhida.service.RegistroCuidadoService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cuidados")
public class RegistroCuidadoController {

    private final RegistroCuidadoService registroCuidadoService;
    private final ResidenteRepository residenteRepository;

    public RegistroCuidadoController(
            RegistroCuidadoService registroCuidadoService,
            ResidenteRepository residenteRepository) {

        this.registroCuidadoService = registroCuidadoService;
        this.residenteRepository = residenteRepository;
    }

    @GetMapping("/cadastro")
    public String cadastro(Model model) {

        model.addAttribute("registroCuidado", new RegistroCuidado());
        model.addAttribute("residentes", residenteRepository.findAll());

        return "cuidados/cadastro";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("registroCuidado")
            RegistroCuidado registroCuidado,
            BindingResult resultado,
            Model model) {

        Residente residente = registroCuidado.getResidente();

        if (residente == null
                || residente.getId() == null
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

            return "cuidados/cadastro";
        }

        registroCuidado.setId(null);

        registroCuidado.setResidente(
                residenteRepository.findById(
                        residente.getId()).orElseThrow());

        registroCuidadoService.salvar(registroCuidado);

        return "redirect:/cuidados";
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "cuidados",
                registroCuidadoService.listarTodos());

        return "cuidados/lista";
    }
}