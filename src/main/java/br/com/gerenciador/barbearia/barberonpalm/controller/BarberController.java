package br.com.gerenciador.barbearia.barberonpalm.controller;

import br.com.gerenciador.barbearia.barberonpalm.model.Barbeiro;
import br.com.gerenciador.barbearia.barberonpalm.repository.BarbeiroRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/barbeiros")
public class BarberController {

    private final BarbeiroRepository barbeiroRepository;

    public BarberController(BarbeiroRepository barbeiroRepository) {
        this.barbeiroRepository = barbeiroRepository;
    }

    // GET /barbeiros — abre a tela de cadastro/lista
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("barbeiros", barbeiroRepository.findAll());
        return "barbeiros"; // template novo
    }

    // POST /barbeiros — cadastra novo barbeiro com senha
    @PostMapping
    public String salvar(@RequestParam String nome, @RequestParam String senha) {
        Barbeiro b = new Barbeiro();
        b.setNome(nome);
        b.setSenha(senha); // salva a senha como hash
        barbeiroRepository.save(b);
        return "redirect:/barbeiros";
    }
}

