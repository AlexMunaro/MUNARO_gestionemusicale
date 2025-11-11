import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ApiClient api = new ApiClient();
        Database db = null;
        try {
            db = Database.getInstance();
        } catch (SQLException e) {
            System.err.println("Errore di connessione al database: " + e.getMessage());
            System.exit(1);
        }

        int scelta = 0;

        while (true) {
            do {
                System.out.println("""
                SCEGLI UN'OPERAZIONE DA ESEGUIRE:
                1- Visualizza tutti gli artisti (API)
                2- Visualizza dettagli di un artista (API)
                3- Visualizza tutte le canzoni (API)
                4- Crea un nuovo artista (API)
                5- Elimina un artista (API)
                6- Modifica informazioni di un artista (API)
                7- Visualizza collezione artisti locali (DB)
                8- Salva artista locale nel DB
                0- Esci
                """);

                try {
                    scelta = Integer.parseInt(scanner.nextLine());
                } catch (Exception e) {
                    System.out.println("Valore non valido. Inserisci un numero da 0 a 8.");
                    scelta = -1;
                }
            } while (scelta < 0 || scelta > 8);

            switch (scelta) {
                case 1 -> {
                    System.out.println("\n--- Elenco Artisti ---");
                    api.getAllArtists();
                }

                case 2 -> {
                    int id = -1;
                    do {
                        System.out.print("Inserisci ID artista: ");
                        try {
                            id = Integer.parseInt(scanner.nextLine());
                        } catch (Exception e) {
                            System.out.println("Valore non valido. Inserisci un numero intero positivo.");
                            id = -1;
                        }
                    } while (id <= 0);
                    api.getArtistById(id);
                }

                case 3 -> {
                    System.out.println("\n--- Elenco Canzoni ---");
                    api.getAllSongs();
                }

                case 4 -> {
                    System.out.println("\n--- Creazione nuovo artista ---");
                    System.out.print("Inserisci nome artista: ");
                    String nome = scanner.nextLine().trim();
                    while (nome.isEmpty()) {
                        System.out.println("Il nome non può essere vuoto. Riprova:");
                        nome = scanner.nextLine().trim();
                    }

                    System.out.print("Inserisci paese: ");
                    String paese = scanner.nextLine().trim();
                    if (paese.isEmpty()) paese = "Sconosciuto";

                    System.out.print("Inserisci genere musicale: ");
                    String genere = scanner.nextLine().trim();
                    if (genere.isEmpty()) genere = "N/A";

                    api.createArtist(nome, paese, genere);
                }

                case 5 -> {
                    int id = -1;
                    do {
                        System.out.print("Inserisci ID artista da eliminare: ");
                        try {
                            id = Integer.parseInt(scanner.nextLine());
                        } catch (Exception e) {
                            System.out.println("Valore non valido. Inserisci un numero intero positivo.");
                            id = -1;
                        }
                    } while (id <= 0);

                    api.deleteArtist(id);
                }

                case 6 -> { // Aggiorna artista
                    int id = -1;
                    do {
                        System.out.print("Inserisci ID artista da modificare: ");
                        try {
                            id = Integer.parseInt(scanner.nextLine());
                        } catch (Exception e) {
                            System.out.println("Valore non valido. Inserisci un numero intero positivo.");
                            id = -1;
                        }
                    } while (id <= 0);

                    System.out.print("Nuovo nome artista: ");
                    String nome = scanner.nextLine().trim();
                    if (nome.isEmpty()) nome = "Sconosciuto";

                    System.out.print("Nuovo paese: ");
                    String paese = scanner.nextLine().trim();
                    if (paese.isEmpty()) paese = "Sconosciuto";

                    System.out.print("Nuovo genere musicale: ");
                    String genere = scanner.nextLine().trim();
                    if (genere.isEmpty()) genere = "N/A";

                    api.updateArtist(id, nome, paese, genere);
                }

                case 7 -> {
                    System.out.println("\n--- Collezione artisti locali ---");
                    db.listArtists();
                }

                case 8 -> {
                    System.out.println("\n--- Salvataggio artista locale ---");
                    System.out.print("Nome artista: ");
                    String nome = scanner.nextLine().trim();
                    if (nome.isEmpty()) nome = "Sconosciuto";

                    System.out.print("Paese: ");
                    String paese = scanner.nextLine().trim();
                    if (paese.isEmpty()) paese = "Sconosciuto";

                    System.out.print("Genere musicale: ");
                    String genere = scanner.nextLine().trim();
                    if (genere.isEmpty()) genere = "N/A";

                    boolean success = db.insertArtist(nome, paese, genere);
                    if (success) System.out.println("Artista salvato correttamente nel database locale.");
                    else System.out.println("Errore durante il salvataggio.");
                }

                case 0 -> {
                    System.out.println("Uscita dal programma. Arrivederci!");
                    scanner.close();
                    System.exit(0);
                }
            }
        }
    }
}
