import java.time.LocalDate;
import java.util.EnumMap;

public class Usuario {
    public int id;
    public String nome;
    public String email;
    public String cpf;
    public String nomeSocial;
    public Genero genero;
    public LocalDate dtNascimento;
    public String telefone;
    public String cep;
    public String senha;

    public Usuario(){

    }

    public Usuario(int id, String nome, String email, String cpf, String nomeSocial, Genero genero, LocalDate dtNascimento, String telefone, String cep, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.nomeSocial = nomeSocial;
        this.genero = genero;
        this.dtNascimento = dtNascimento;
        this.telefone = telefone;
        this.cep = cep;
        this.senha = senha;
    }
}
