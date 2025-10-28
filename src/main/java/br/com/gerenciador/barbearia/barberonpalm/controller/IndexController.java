package br.com.gerenciador.barbearia.barberonpalm.controller;

import br.com.gerenciador.barbearia.barberonpalm.repository.BarbeiroRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    private final BarbeiroRepository barbeiroRepository;

    public IndexController(BarbeiroRepository barbeiroRepository) {
        this.barbeiroRepository = barbeiroRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("barbeiros", barbeiroRepository.findAll());
        return "index"; // index.html
    }
}
