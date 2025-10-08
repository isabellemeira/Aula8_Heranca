package HerancaP;

public class PessoaFJ {
	String nome;
	String telefone; 
	
	public PessoaFJ(String nome, String telefone) {
		this.nome = nome;
		this.telefone = telefone;
	}

	public PessoaFJ(String nome2, String cpf, String rg) {
		
	}

	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
}