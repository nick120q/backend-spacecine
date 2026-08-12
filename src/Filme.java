import java.time.LocalDate;
public class Filme {
    private int id;
    private String titulo;
    private GeneroFilme genero;
    private int duracao;
    private String idioma;
    private String sinopse;
    private String distribuidora;
    private LocalDate estreia;
    private String elenco;

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public int getDuracao(){
        return duracao;
    }

    public void setDuracao(int duracao) {
        if (duracao < 0) {
            IO.println("Duracao invalida");
        } else {
            this.duracao = duracao;
        }
    }
    public LocalDate getEstreia(){
        return estreia;
    }

    public void setEstreia(LocalDate estreia){
        this.estreia = estreia;
    }


}





