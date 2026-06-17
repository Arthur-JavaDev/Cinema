package SENAI.IPIRANGA.com.Cinema.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import SENAI.IPIRANGA.com.Cinema.Model.Filmes;
import SENAI.IPIRANGA.com.Cinema.Repository.FilmesRepository;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/filmes")
public class FilmesController {

	@Autowired
	private FilmesRepository repository;
	
	@GetMapping
	public ResponseEntity<List<Filmes>> getAll() {
		return ResponseEntity.ok(repository.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Optional<Filmes>> getById(@PathVariable Long id) {
		return ResponseEntity.ok(repository.findById(id));
	}
	
	@GetMapping("/cartaz/{emCartaz}")
	public ResponseEntity<List<Filmes>> getByemCartaz(@PathVariable String Emcartaz) {
		return ResponseEntity.ok(repository.findByALLemcartazContainingIgnoreCase(Emcartaz));
	}
	
	@GetMapping("/prevenda/{preVenda}")
	public ResponseEntity<List<Filmes>> getByPreVenda(@PathVariable String preVenda) {
		return ResponseEntity.ok(repository.findByALLprevendaContainingIgnoreCase(preVenda));
	}	
	
	@GetMapping("/embreve/{emBreve}")
	public ResponseEntity<List<Filmes>> getByEmbreve(@PathVariable String emBreve) {
		return ResponseEntity.ok(repository.findByALLembreveContainingIgnoreCase(emBreve));
	}
	
	@PostMapping
	public ResponseEntity<Filmes> post(@RequestBody Filmes filmes) {
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(repository.save(filmes));
	}
	
	@PutMapping
	public ResponseEntity<Filmes> put(@RequestBody Filmes filmes) {
		return ResponseEntity.ok(repository.save(filmes));
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		repository.deleteById(id);
	}
}
