package br.com.gerenciador.barbearia.barberonpalm.controller;

import br.com.gerenciador.barbearia.barberonpalm.model.Barbeiro;
import br.com.gerenciador.barbearia.barberonpalm.model.Cliente;
import br.com.gerenciador.barbearia.barberonpalm.repository.BarbeiroRepository;
import br.com.gerenciador.barbearia.barberonpalm.repository.ClienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Controller
@RequestMapping("/fila")
public class ClienteController {

    private final ClienteRepository clienteRepository;
    private final BarbeiroRepository barbeiroRepository;

    public ClienteController(ClienteRepository cRepo, BarbeiroRepository bRepo) {
        this.clienteRepository = cRepo;
        this.barbeiroRepository = bRepo;
    }

    @GetMapping("/{barbeiroId}")
    public String verFila(@PathVariable Long barbeiroId, Model model) {
        Barbeiro b = barbeiroRepository.findById(barbeiroId).orElseThrow();
        model.addAttribute("barbeiro", b);
        model.addAttribute("clientes", clienteRepository.findByBarbeiroAndConcluidoFalseOrderByIdAsc(b));
        return "fila";
    }

    @PostMapping("/add")
    public String adicionarCliente(@RequestParam Long barbeiroId, @RequestParam String nome) {
        System.out.println("barbeiro " + barbeiroId);
        System.out.println("nomeCliente " + nome);

        Barbeiro b = barbeiroRepository.findById(barbeiroId).orElseThrow();
        Cliente c = new Cliente();
        c.setNome(nome);
        c.setBarbeiro(b);
        clienteRepository.save(c);
        return "redirect:/fila/" + barbeiroId;
    }

    @PostMapping("/concluir/{clienteId}")
    public String concluirCliente(@PathVariable Long clienteId,
                                  @RequestParam String senha,
                                  Model model) {
        // Encontrar o cliente e o barbeiro correspondente
        Cliente cliente = clienteRepository.findById(clienteId).orElse(null);
        if (cliente == null) {
            model.addAttribute("erro", "Cliente não encontrado");
            return "index";
        }

        Barbeiro barbeiro = cliente.getBarbeiro();

        // Verifica a senha do barbeiro
        if (!senha.equalsIgnoreCase(barbeiro.getSenha())) {
            model.addAttribute("barbeiro", barbeiro);
            model.addAttribute("clientes", barbeiro.getFila());
            model.addAttribute("erroSenha", "Senha incorreta!");
            return "fila";
        }

        // Remove o cliente da fila
        barbeiro.getFila().remove(cliente);
        clienteRepository.delete(cliente);

        return "redirect:/fila/" + barbeiro.getId();
    }

    @PostMapping("/sem-preferencia")
    public String adicionarClienteSemPreferencia(@RequestParam String nome, Model model) {
        List<Barbeiro> barbeiros = barbeiroRepository.findAll();

        if (barbeiros.isEmpty()) {
            model.addAttribute("erro", "Nenhum barbeiro disponível no momento.");
            return "index";
        }

        // Calcula quantidade de clientes na fila de cada barbeiro
        Map<Barbeiro, Long> filas = new HashMap<>();
        for (Barbeiro b : barbeiros) {
            long count = clienteRepository.countByBarbeiroAndConcluidoFalse(b);
            filas.put(b, count);
        }

        // Descobre a menor fila
        long minFila = filas.values().stream().min(Long::compareTo).orElse(0L);

        // Filtra barbeiros com menor fila
        List<Barbeiro> candidatos = filas.entrySet().stream()
                .filter(e -> e.getValue() == minFila)
                .map(Map.Entry::getKey)
                .toList();

        // Escolhe aleatoriamente caso haja mais de um
        Barbeiro escolhido = candidatos.get(new Random().nextInt(candidatos.size()));

        // Cria cliente
        Cliente c = new Cliente();
        c.setNome(nome);
        c.setBarbeiro(escolhido);
        c.setConcluido(false);
        clienteRepository.save(c);
        escolhido.setMinutos(candidatos.size() * 20 ); //media de tempo de atendimento


        model.addAttribute("barbeiro", escolhido);
        model.addAttribute("nomeCliente", nome);
        return "confirmacao-fila"; // nova página para mostrar a confirmação
    }

    @PostMapping("/reiniciar")
    public String reiniciarTudo(@RequestParam String nomeBarbeiro,
                                @RequestParam String senha,
                                Model model) {

        // Busca barbeiro pelo nome
        Barbeiro barbeiro = barbeiroRepository.findByNome(nomeBarbeiro);
        if (barbeiro == null) {
            model.addAttribute("erro", "Barbeiro não encontrado!");
            return "index";
        }

        // Verifica senha usando BCrypt
        if (senha.equals(barbeiro.getSenha())) {
            model.addAttribute("erro", "Senha incorreta!");
            return "index";
        }

        // Limpa todas as filas de clientes
        List<Barbeiro> barbeiros = barbeiroRepository.findAll();
        for (Barbeiro b : barbeiros) {
            b.getFila().clear();
            barbeiroRepository.save(b);
        }

        // Se houver entidade Cliente separada, também deletar todos
        clienteRepository.deleteAll();

        model.addAttribute("sucesso", "Contadores reiniciados com sucesso!");
        return "index";
    }
}