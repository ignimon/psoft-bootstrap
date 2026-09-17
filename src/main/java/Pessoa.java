
import java.util.List;

public abstract class Pessoa {
    String nome;
    List<Endereco> endereco;
    Cpf cpf;
    String idade;

    public Pessoa(String nome, Endereco endereco, Cpf cpf, String idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.endereco.add(endereco);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(List<Endereco> endereco) {
        this.endereco = endereco;
    }

    public void setCpf(Cpf cpf) {
        this.cpf = cpf;
    }

    public void setIdade(String idade) {
        this.idade = idade;
    }

    
    
}
