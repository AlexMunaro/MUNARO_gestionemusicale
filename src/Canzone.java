public class Canzone {
    private int id;
    private String titolo;
    private int durata;
    private int annoPubblicazione;
    private Artista artista;

    public int getId() { return id; }
    public String getTitolo() { return titolo; }
    public int getDurata() { return durata; }
    public int getAnnoPubblicazione() { return annoPubblicazione; }
    public Artista getArtista() { return artista; }

    public void setId(int id) { this.id = id; }
    public void setTitolo(String titolo) { this.titolo = titolo; }
    public void setDurata(int durata) { this.durata = durata; }
    public void setAnnoPubblicazione(int annoPubblicazione) { this.annoPubblicazione = annoPubblicazione; }
    public void setArtista(Artista artista) { this.artista = artista; }
}
