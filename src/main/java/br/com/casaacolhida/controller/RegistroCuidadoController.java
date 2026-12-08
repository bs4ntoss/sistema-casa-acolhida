package br.com.casaacolhida.controller;

import br.com.casaacolhida.entity.RegistroCuidado;
import br.com.casaacolhida.entity.Residente;
import br.com.casaacolhida.service.RegistroCuidadoService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/cuidados")
public class RegistroCuidadoController {

    private final RegistroCuidadoService registroCuidadoService;

    public RegistroCuidadoController(
            RegistroCuidadoService registroCuidadoService) {

        this.registroCuidadoService = registroCuidadoService;
    }

    @GetMapping("/cadastro")
    public String cadastro(Model model) {

        model.addAttribute("registroCuidado", new RegistroCuidado());
        model.addAttribute("residentes",
                registroCuidadoService.listarResidentes());

        return "cuidados/cadastro";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("registroCuidado")
            RegistroCuidado registroCuidado,
            BindingResult resultado,
            Model model) {

        Residente residente = registroCuidado.getResidente();

        Optional<Residente> residenteEncontrado =
                registroCuidadoService.buscarResidente(
                        residente != null ? residente.getId() : null);

        if (residenteEncontrado.isEmpty()) {

            resultado.rejectValue(
                    "residente",
                    "residente.invalido",
                    "Selecione um residente válido.");
        }

        if (resultado.hasErrors()) {

            model.addAttribute(
                    "residentes",
                    registroCuidadoService.listarResidentes());

            return "cuidados/cadastro";
        }

        registroCuidado.setId(null);
        registroCuidado.setResidente(residenteEncontrado.orElseThrow());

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