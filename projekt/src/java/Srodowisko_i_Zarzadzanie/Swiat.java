package projekt.src.java.Srodowisko_i_Zarzadzanie;

import java.io.File;                  // Import the File class
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Swiat {
    short msc;

    void main() {
        czytanie_danych(new File(plikWybor((short) 1)));
    }

    public String plikWybor(short msc) {
        return switch (msc) {
            case 1 -> "projekt/src/Dane_Zewnetrzne/Styczen.txt";
            default -> "projekt/src/Dane_Zewnetrzne/Styczen.txt";
        };
    }

    public void czytanie_danych(File myObj) {

        // Zamiast ścieżki do .txt podajesz URL JDBC do pliku bazy (również ścieżką względną pod Gita!)
        String url = "jdbc:sqlite:C:/Users/Amelia/IdeaProjects/po2026/projekt/src/Dane_Zewnetrzne/defaultWeather.db";

        String zapytanie = "SELECT data FROM Styczen";

        // try-with-resources automatycznie zamknie połączenie po zakończeniu
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(zapytanie)) {

            // Przechodzimy wiersz po wierszu (jak scanner.hasNextLine())
            while (rs.next()) {
                String imie = rs.getString("imie");
                int wiek = rs.getInt("wiek");
                boolean zyje = rs.getBoolean("czy_zyje");

                System.out.println(imie + " | wiek: " + wiek + " | żyje: " + zyje);
            }

        } catch (SQLException e) {
            System.out.println("Błąd bazy danych: " + e.getMessage());

        }
    }
}

