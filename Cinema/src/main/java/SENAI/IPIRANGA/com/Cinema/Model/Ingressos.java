package SENAI.IPIRANGA.com.Cinema.Model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="ingressos")
public class Ingressos {
	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private long id;
	private String assentos;
	private String alimentos;
	private String pagamentos;
	
	@ManyToOne
	@JsonIgnoreProperties("ingressos")
	private Filmes filmes;
	
	@ManyToOne
	@JsonIgnoreProperties("ingressos")
	private Usuario usuario;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getAssentos() {
		return assentos;
	}

	public void setAssentos(String assentos) {
		this.assentos = assentos;
	}

	public String getAlimentos() {
		return alimentos;
	}

	public void setAlimentos(String alimentos) {
		this.alimentos = alimentos;
	}

	public String getPagamentos() {
		return pagamentos;
	}

	public void setPagamentos(String pagamentos) {
		this.pagamentos = pagamentos;

	}

	public Filmes getFilmes() {
		return filmes;
	}

	public void setFilmes(Filmes filmes) {
		this.filmes = filmes;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
}
