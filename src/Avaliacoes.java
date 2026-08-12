import java.time.LocalDate;

public class Avaliacoes {
    private String usuario;
    private int estrelas;
    private String resenha;
    private LocalDate dtResenha;

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public int getEstrelas() {
        return estrelas;
    }

    public void setEstrelas(int estrelas) {
        this.estrelas = estrelas;
    }

    public String getResenha() {
        return resenha;
    }

    public void setResenha(String resenha) {
        this.resenha = resenha;
    }

    public LocalDate getDtResenha() {
        return dtResenha;
    }

    public void setDtResenha(LocalDate dtResenha) {
        this.dtResenha = dtResenha;
    }
}
