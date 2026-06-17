package SENAI.IPIRANGA.com.Cinema.Security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import SENAI.IPIRANGA.com.Cinema.Model.Usuario;

public class UserDeteilmpl implements UserDetails {
	
	private static final long serialVersionID = 1L;
	
	private String userName;
	private String passWord;
	private List<GrantedAuthority> authorities;
	
	public UserDeteilmpl(Usuario user) {
		this.userName = user.getusuario();
		this.passWord = user.getsenha();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
