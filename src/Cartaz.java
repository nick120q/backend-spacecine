import java.time.LocalDate;

public class Cartaz {
    private String titulo;
    private String imagem;
    private int classificacaoEtaria;
    private LocalDate estreia;
    private String genero;
    private int duracao;

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getImagem(){
        return imagem;
    }

    public void setImagem(String imagem){
        this.imagem = imagem;
    }

    public int getClassificacaoEtaria(){
        return classificacaoEtaria;
    }

    public void setClassificacaoEtaria(int classificacaoEtaria){
        this.classificacaoEtaria = classificacaoEtaria;
    }

    public LocalDate getEstreia(){
        return estreia;
    }

    public void setEstreia(LocalDate estreia){
        this.estreia = estreia;
    }

    public String getGenero(){
        return genero;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }

    public int getDuracao(){
        return duracao;
    }

    public void setDuracao(int duracao){
        this.duracao = duracao;
    }

}
