package entidades;

public class Compromisso {

    private int id;
    private Contato contato;
    private Local local;
    private String data;
    private String hora;
    private String observacao;

    public Compromisso() {
    }

    public Compromisso(int id, Contato contato, Local local, String data, String hora, String observacao) {
        this.id = id;
        this.contato = contato;
        this.local = local;
        this.data = data;
        this.hora = hora;
        this.observacao = observacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Contato getContato() {
        return contato;
    }

    public void setContato(Contato contato) {
        this.contato = contato;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
}
