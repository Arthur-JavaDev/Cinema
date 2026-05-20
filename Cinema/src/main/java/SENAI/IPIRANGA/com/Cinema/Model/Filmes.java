package SENAI.IPIRANGA.com.Cinema.Model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name="Filmes")
public class Filmes {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String emcartaz;
	private String prevenda;
	private String embreve;
	private String sessoes;
	private String horarios;
	private String salas;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date data = new java.sql.Date(System.currentTimeMillis());
	
	@OneToMany
	@JsonIgnoreProperties("Filmes")
	private List<Ingressos> ingressos;
	
	@ManyToOne
	@JsonIgnoreProperties("Usuario")
	private Usuario Usuario;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getEmcartaza() {
		return emcartaz;
	}

	public void setEmcartaza(String emcartaza) {
		this.emcartaz = emcartaza;
	}

	public String getPrevenda() {
		return prevenda;
	}

	public void setPrevenda(String prevenda) {
		this.prevenda = prevenda;
	}

	public String getEmbreve() {
		return embreve;
	}

	public void setEmbreve(String embreve) {
		this.embreve = embreve;
	}

	public String getSessoes() {
		return sessoes;
	}

	public void setSessoes(String sessoes) {
		this.sessoes = sessoes;
	}

	public String getHorarios() {
		return horarios;
	}

	public void setHorarios(String horarios) {
		this.horarios = horarios;
	}

	public String getSalas() {
		return salas;
	}

	public void setSalas(String salas) {
		this.salas = salas;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public List<Ingressos> getIngressos() {
		return ingressos;
	}

	public void setIngressos(List<Ingressos> ingressos) {
		this.ingressos = ingressos;
	}

	public Usuario getUsuario() {
		return Usuario;
	}

	public void setUsuario(Usuario usuario) {
		Usuario = usuario;
	}
}
