package exerciciosPoo.exePoo;

public class Usuario implements Autenticavel{
private String login;
private String senha;

public Usuario(String login, String senha) {
	this.login = login;
	this.senha = senha;
}

	@Override
	public boolean autenticar(String login, String senha) {
		return this.login.equals(login) && this.senha.equals(senha);
		
		
	}

	
	
	
	
	
	
	
}
