import java.sql.*;
import java.time.LocalDate;

public class SobiDispecink {
    private static final String URL = "jdbc:mysql://localhost:3306/sobidispecink";
    private static final String USER = "root";
    private static final String password = "";
    SobiDispecink Sob = new SobiDispecink();

    public static Connection pripojSe() throws SQLException {
        return DriverManager.getConnection(URL, USER, password);
    }

    public static void vytvorTabulkuSobi(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS Sobi (id_soba INT PRIMARY KEY, jmeno VARCHAR(50) NOT NULL, energie INT NOT NULL, aktivni BOOLEAN NOT NULL)";
        Statement stmt = conn.createStatement();
        stmt.execute(sql);
        stmt.close();
    }

    public static void vytvorTabulkuTreninky(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS Treninky (id_treninku INT AUTO_INCREMENT PRIMARY KEY, id_soba INT NOT NULL, datum DATETIME NOT NULL," +
                " typ VARCHAR(15) NOT NULL, minuty INT NOT NULL DEFAULT 0)";
        Statement stmt = conn.createStatement();
        stmt.execute(sql);
        stmt.close();
    }

    public static void pridejPostroj(Connection conn) throws SQLException {
        String sql = "ALTER TABLE Sobi ADD COLUMN IF NOT EXISTS postroj VARCHAR(20)";
        Statement stmt = conn.createStatement();
        stmt.execute(sql);
        stmt.close();
    }

    public static void smazTabulkuStaryRozpis(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();
        stmt.execute("DROP TABLE IF EXISTS StaryRozpis");
        stmt.close();
    }

    public static void vlozDataSobi(Connection conn) throws SQLException {
        String sql = "INSERT IGNORE INTO Sobi(id_soba, jmeno, energie, aktivni, postroj) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);

        pstmt.setInt(1, 8);
        pstmt.setString(2, "Vločka");
        pstmt.setInt(3, 55);
        pstmt.setBoolean(4, true);
        pstmt.setString(5, "Červený");
        pstmt.executeUpdate();

        pstmt.setInt(1, 4);
        pstmt.setString(2, "Mrkvožrout");
        pstmt.setInt(3, 55);
        pstmt.setBoolean(4, true);
        pstmt.setString(5, "Modrý");
        pstmt.executeUpdate();

        pstmt.setInt(1, 1);
        pstmt.setString(2, "Chrupka");
        pstmt.setInt(3, 54);
        pstmt.setBoolean(4, true);
        pstmt.setString(5, "Zelený");
        pstmt.executeUpdate();

        pstmt.setInt(1, 2);
        pstmt.setString(2, "Šlofík");
        pstmt.setInt(3, 55);
        pstmt.setBoolean(4, false);
        pstmt.setString(5, "Červený");
        pstmt.executeUpdate();

        pstmt.setInt(1, 3);
        pstmt.setString(2, "Rolnička");
        pstmt.setInt(3, 55);
        pstmt.setBoolean(4, true);
        pstmt.setString(5, null);
        pstmt.executeUpdate();

        pstmt.setInt(1, 6);
        pstmt.setString(2, "Turbo");
        pstmt.setInt(3, 90);
        pstmt.setBoolean(4, true);
        pstmt.setString(5, "Zlatý");
        pstmt.executeUpdate();

        pstmt.close();
    }
    public static void vlozDvaTreninky(Connection conn) throws SQLException {
        String sql = "INSERT INTO Treninky(id_soba, datum, typ, minuty) VALUES (?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);

        pstmt.setInt(1, 8);
        pstmt.setDate(2, java.sql.Date.valueOf("2026-12-23"));
        pstmt.setString(3,"ROZVOZ");
        pstmt.setInt(4, 35);
        pstmt.executeUpdate();

        pstmt.setInt(1, 4);
        pstmt.setDate(2, java.sql.Date.valueOf("2026-12-23"));
        pstmt.setString(3,"SIMULACE");
        pstmt.setInt(4, 20);
        pstmt.executeUpdate();

        pstmt.close();
    }

    public static void zvysEnergii(Connection conn) throws SQLException {
        String sql = "UPDATE Sobi SET energie = energie + 10 WHERE aktivni = true AND energie <=90";
        Statement stmt = conn.createStatement();
        stmt.execute(sql);
        stmt.close();
    }

    public static void smazSimulace(Connection conn) throws SQLException {
        String sql = "DELETE FROM Treninky WHERE typ = 'SIMULACE' AND datum < 2026-12-24";
        Statement stmt = conn.createStatement();
        stmt.execute(sql);
        stmt.close();
    }

    public static int zmenPostroj(Connection conn, int idSoba, String postroj) throws SQLException {
        String sql = "UPDATE Sobi SET postroj = ? WHERE id_soba = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);

        pstmt.setString(1, postroj);
        pstmt.setInt(2, idSoba);

        return pstmt.executeUpdate();
    }

    /*public Sob vyberSoba(List<Sob> sobi, int spotreba){

    }*/
}
