package levelTask.dominio;

public class Task {
    private String nome;
    private int xp;
    private TipoTarefa tipoTarefa = TipoTarefa.Pendente;

    public Task(String nome, int xp ){
        this.nome = nome;
        this.xp = xp;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getXp() {return xp;}

    public void setXp(int xp) {this.xp = xp;}

    public TipoTarefa getTipoTarefa() {
        return tipoTarefa;
    }

    public void setTipoTarefa(TipoTarefa tipoTarefa) {
        this.tipoTarefa = tipoTarefa;
    }
}
