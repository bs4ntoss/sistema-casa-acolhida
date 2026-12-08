
package br.com.casaacolhida.controller;

import br.com.casaacolhida.entity.Residente;
import br.com.casaacolhida.service.ResidenteService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/residentes")
public class ResidenteController {

    private final ResidenteService residenteService;

    public ResidenteController(ResidenteService residenteService) {
        this.residenteService = residenteService;
    }

    @GetMapping("/cadastro")
    public String cadastro(Model model) {
        model.addAttribute("residente", new Residente());
        return "residentes/cadastro";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("residente") Residente residente,
            BindingResult resultado) {

        if (resultado.hasErrors()) {
            return "residentes/cadastro";
        }

        residente.setId(null);
        residenteService.salvar(residente);
        return "redirect:/residentes";
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("residentes", residenteService.listarTodos());
        return "residentes/lista";
    }
}
