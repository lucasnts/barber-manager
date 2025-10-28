package br.com.gerenciador.barbearia.barberonpalm.repository;

import br.com.gerenciador.barbearia.barberonpalm.model.Barbeiro;
import br.com.gerenciador.barbearia.barberonpalm.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    List<Cliente> findByBarbeiroAndConcluidoFalseOrderByIdAsc(Barbeiro barbeiro);

    long countByBarbeiroAndConcluidoTrue(Barbeiro barbeiro);

    long countByBarbeiroAndConcluidoFalse(Barbeiro barbeiro);

}