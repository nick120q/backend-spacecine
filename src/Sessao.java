import java.util.Date;

public class Sessao {
    private String infoIngresso;
    private String sala;
    private String horario;
    private String local;
    private Date dia;
    private String tipoSessao;

    public String getInfoIngresso() {
        return infoIngresso;
    }

    public void setInfoIngresso(String infoIngresso) {
        this.infoIngresso = infoIngresso;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public Date getDia() {
        return dia;
    }

    public void setDia(Date dia) {
        this.dia = dia;
    }

    public String getTipoSessao() {
        return tipoSessao;
    }

    public void setTipoSessao(String tipoSessao) {
        this.tipoSessao = tipoSessao;
    }

}
