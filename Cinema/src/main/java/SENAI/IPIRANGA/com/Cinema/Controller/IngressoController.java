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

import SENAI.IPIRANGA.com.Cinema.Model.Ingressos;
import SENAI.IPIRANGA.com.Cinema.Repository.IngressosRepository;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/Ingresso")
public class IngressoController {
	@Autowired
	private IngressosRepository repository;
	
	@GetMapping
	public ResponseEntity<List<Ingressos>> getAll() {
		return ResponseEntity.ok(repository.findAll());
	}
	@GetMapping("/{id}")
	public ResponseEntity<Optional<Ingressos>> getById (@PathVariable Long id) {
		return ResponseEntity.ok(repository.findById(id));
	}
	@GetMapping("/pagamento/{Pagamentos}")
	public ResponseEntity<Optional<Ingressos>> getByPagamento(@PathVariable String pagamentos) {
		return ResponseEntity.ok(repository.findBypagamentos(pagamentos));
	}
	@PostMapping
	public ResponseEntity<Ingressos> post(@RequestBody Ingressos ingressos) {
		return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(ingressos));
	}
	@PutMapping
	public ResponseEntity<Ingressos> put(@RequestBody Ingressos ingressos) {
		return ResponseEntity.ok(repository.save(ingressos));
	}
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		repository.deleteById (id);
	}
}
