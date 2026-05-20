package SENAI.IPIRANGA.com.Cinema.Service;

import java.nio.charset.Charset;
import java.util.Optional;

import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import SENAI.IPIRANGA.com.Cinema.Model.Usuario;
import SENAI.IPIRANGA.com.Cinema.Model.UsuarioLogin;
import SENAI.IPIRANGA.com.Cinema.Repository.UsuarioRepository;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository repository;
	
	public Usuario cadastrarUsuario(Usuario usuario) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String senhaEncoder = encoder .encode(usuario.getsenha());
		usuario.setsenha(senhaEncoder);
		return repository.save(usuario);
		
		}
		
		public Optional<UsuarioLogin> Logar(Optional<UsuarioLogin>user){
			BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
			Optional<Usuario> usuario = repository.findByUsuario(user.get().getUsuario());
			
			if(usuario.isPresent()) {
				if (encoder.matches(user.get().getSenha(), usuario.get().getsenha())) {
					String auth = user.get().getUsuario()+":"+user.get().getSenha();
					byte[] encodedAuth = Base64.encodeBase64(auth.getBytes(Charset.forName("US-ASCII")));
					String authHeader = "Basic " + new String(encodedAuth);
					user.get().setToken(authHeader);
					user.get().setId(usuario.get().getId());
					user.get().setNome(usuario.get().getNome());
					user.get().setFoto(usuario.get().getfoto());
					user.get().setTipo(usuario.get().gettipo());
					return user;
				}		
			}	
		return null;
	}
}
