import java.sql.*;

public class Database {
    private static Database instance = null;
    private Connection connection;

    private Database() throws SQLException {
        String url = "jdbc:sqlite:Collezione.db"; // crea il db nella cartella del progetto
        connection = DriverManager.getConnection(url);
        System.out.println("Connessione al database SQLite avvenuta con successo.");

        // crea la tabella artisti se non esiste
        String createTable = """
            CREATE TABLE IF NOT EXISTS artisti (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                paese TEXT,
                genere TEXT
            )
        """;
        Statement stmt = connection.createStatement();
        stmt.execute(createTable);
    }

    public static Database getInstance() throws SQLException {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public boolean insertArtist(String nome, String paese, String genere) {
        String query = "INSERT INTO artisti(nome, paese, genere) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, nome);
            stmt.setString(2, paese);
            stmt.setString(3, genere);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Errore di inserimento: " + e.getMessage());
            return false;
        }
    }

    public void listArtists() {
        String query = "SELECT * FROM artisti";
        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nome") +
                        " (" + rs.getString("paese") + ", " + rs.getString("genere") + ")");
            }
        } catch (SQLException e) {
            System.err.println("Errore lettura artisti: " + e.getMessage());
        }
    }
}
