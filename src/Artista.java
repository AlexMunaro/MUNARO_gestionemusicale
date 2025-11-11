import java.util.List;

public class Artista {
    private int id;
    private String nome;
    private String paese;
    private String genere;
    private List<Canzone> canzoni;

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getPaese() { return paese; }
    public String getGenere() { return genere; }
    public List<Canzone> getCanzoni() { return canzoni; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setPaese(String paese) { this.paese = paese; }
    public void setGenere(String genere) { this.genere = genere; }
    public void setCanzoni(List<Canzone> canzoni) { this.canzoni = canzoni; }
}

