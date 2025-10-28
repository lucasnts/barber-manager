package br.com.gerenciador.barbearia.barberonpalm.controller;

import br.com.gerenciador.barbearia.barberonpalm.model.Barbeiro;
import br.com.gerenciador.barbearia.barberonpalm.repository.BarbeiroRepository;

import br.com.gerenciador.barbearia.barberonpalm.repository.ClienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/barbeiro")
public class LoginBarbeiroController {

    private final BarbeiroRepository barbeiroRepository;
    private final ClienteRepository clienteRepository;

    public LoginBarbeiroController(BarbeiroRepository barbeiroRepository, ClienteRepository clienteRepository) {
        this.barbeiroRepository = barbeiroRepository;
        this.clienteRepository = clienteRepository;
    }

    @GetMapping("/login")
    public String telaLogin() {
        return "login-barbeiro";
    }

    @PostMapping("/login")
    public String autenticarBarbeiro(@RequestParam String nome, @RequestParam String senha, Model model) {
        Barbeiro barbeiro = barbeiroRepository.findByNome(nome);

        if (barbeiro == null || !barbeiro.getSenha().equals(senha)) {
            model.addAttribute("erro", "Nome ou senha incorretos!");
            return "login-barbeiro";
        }

        long atendidos = clienteRepository.countByBarbeiroAndConcluidoTrue(barbeiro);

        model.addAttribute("barbeiro", barbeiro);
        model.addAttribute("atendidos", atendidos);
        return "dashboard-barbeiro";
    }
}