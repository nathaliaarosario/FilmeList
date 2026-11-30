package br.com.gamelist.gamelist.repository;

// Importa a classe que representa os jogos. 
import br.com.gamelist.gamelist.model.Jogo;
// Importa a interface responsável pelas operações com o banco. 

import org.springframework.data.jpa.repository.JpaRepository;

// COMENTE AQUI 
public interface JogoRepository extends JpaRepository<Jogo, Long> {

}