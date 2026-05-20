package SENAI.IPIRANGA.com.Cinema.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.IPIRANGA.com.Cinema.Model.Ingressos;

@Repository
public interface IngressosRepository extends JpaRepository<Ingressos, Long>{
	public List<Ingressos>findByassentosContainingIgnoreCase(String assentos);
	public List<Ingressos>findByalimentosContainingIgnoreCase(String alimentos);
	public Optional<Ingressos>findBypagamentos(String pagamentos);
}
