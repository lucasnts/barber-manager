package br.com.gerenciador.barbearia.barberonpalm.repository;


import br.com.gerenciador.barbearia.barberonpalm.model.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarbeiroRepository extends JpaRepository<Barbeiro, Long> {

    Barbeiro findByNome(String nome);
}
