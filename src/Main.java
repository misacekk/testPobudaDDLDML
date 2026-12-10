import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            Connection conn = SobiDispecink.pripojSe();
            System.out.println("Pripojeno k databázi.");

            SobiDispecink.vytvorTabulkuSobi(conn);// Úkol 1
            SobiDispecink.vytvorTabulkuTreninky(conn);// Úkol 1
            SobiDispecink.pridejPostroj(conn);// Úkol 1
            SobiDispecink.smazTabulkuStaryRozpis(conn);// Úkol 1
            SobiDispecink.vlozDataSobi(conn);// Úkol 2
            SobiDispecink.vlozDvaTreninky(conn);// Úkol 3
            SobiDispecink.zvysEnergii(conn);// Úkol 3
            SobiDispecink.smazSimulace(conn);// Úkol 3
            SobiDispecink.zmenPostroj(conn,2, "Modrý");// Úkol 5


        }catch (SQLException e){
            System.out.println("Chyba s databází" +  e.getMessage());
        }


    }
}