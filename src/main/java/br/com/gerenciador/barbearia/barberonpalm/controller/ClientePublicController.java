package br.com.gerenciador.barbearia.barberonpalm.controller;

import br.com.gerenciador.barbearia.barberonpalm.model.Barbeiro;
import br.com.gerenciador.barbearia.barberonpalm.model.Cliente;
import br.com.gerenciador.barbearia.barberonpalm.repository.BarbeiroRepository;
import br.com.gerenciador.barbearia.barberonpalm.repository.ClienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cliente")
public class ClientePublicController {

    private final ClienteRepository clienteRepository;
    private final BarbeiroRepository barbeiroRepository;

    public ClientePublicController(ClienteRepository clienteRepository, BarbeiroRepository barbeiroRepository) {
        this.clienteRepository = clienteRepository;
        this.barbeiroRepository = barbeiroRepository;
    }

    @GetMapping("/consulta")
    public String formularioConsulta(Model model) {
        model.addAttribute("barbeiros", barbeiroRepository.findAll());
        return "consulta";
    }

    @PostMapping("/consulta")
    public String consultarPosicao(@RequestParam Long barbeiroId, @RequestParam String nome, Model model) {
        Barbeiro b = barbeiroRepository.findById(barbeiroId).orElseThrow();
        List<Cliente> fila = clienteRepository.findByBarbeiroAndConcluidoFalseOrderByIdAsc(b);

        // Normaliza para comparação (ignora maiúsculas e acentuação simples)
        Cliente cliente = fila.stream()
                .filter(c -> c.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);

        if (cliente == null) {
            model.addAttribute("mensagem", "Você não está mais na fila ou o nome não foi encontrado.");
            model.addAttribute("barbeiro", b);
            return "resultado";
        }

        int posicao = fila.indexOf(cliente) + 1;
        model.addAttribute("barbeiro", b);
        model.addAttribute("cliente", cliente);
        model.addAttribute("posicao", posicao);
        model.addAttribute("total", fila.size());
        return "resultado";
    }
}