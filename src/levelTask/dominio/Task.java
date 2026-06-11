package levelTask.dominio;

public class Task {
    private String nome;
    private int xp;

    public Task(String nome, int xp) {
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
}
