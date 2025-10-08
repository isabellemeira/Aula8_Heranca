package HerancaP;
public class PessoaFisica extends PessoaFJ {
    public String cpf;
    public String rg;

    public PessoaFisica(String nome, String telefone, String cpf, String rg) {
        super(nome, telefone);
        this.cpf = cpf;
        this.rg = rg;
    }

    public PessoaFisica(String nome, String cpf, String rg) {
        super(nome, cpf, rg);
        this.cpf = cpf;
        this.rg = rg;
    }

    public String getCpf() {
        return this.cpf;
    }

    public String getRg() {
        return this.rg;
    }
}