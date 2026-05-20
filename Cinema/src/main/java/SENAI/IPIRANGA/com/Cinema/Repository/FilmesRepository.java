package SENAI.IPIRANGA.com.Cinema.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.IPIRANGA.com.Cinema.Model.Filmes;

@Repository
public interface FilmesRepository extends JpaRepository<Filmes, Long>{
	public List<Filmes> findByALLemcartazContainingIgnoreCase(String emcartaz);
	public List<Filmes> findByALLprevendaContainingIgnoreCase(String prevenda);
	public List<Filmes> findByALLembreveContainingIgnoreCase(String embreve);
	public List<Filmes> findByALLsessoesContainingIgnoreCase(String sessoes);
	public Optional<Filmes> findByhorarios(String horarios);
	public Optional<Filmes> findBysalas(String salas);
}
