import java.time.LocalDate;
public class Filme {
    public int id;
    public String titulo;
    public GeneroFilme genero;
    public int duracao;
    public String idioma;
    public String sinopse;
    public String distribuidora;
    public LocalDate estreia;
    public String elenco;

    // CONSTRUTOR VAZIO!!!!!!!
    public Filme(){
    }

    // CONSTRUTOR COM ARGUMENTOS!!!!!!!
    public Filme(int id, String titulo, GeneroFilme genero, int duracao, String idioma, String sinopse, String distribuidora, LocalDate estreia, String elenco) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.duracao = duracao;
        this.idioma = idioma;
        this.sinopse = sinopse;
        this.distribuidora = distribuidora;
        this.estreia = estreia;
        this.elenco = elenco;
    }
}
