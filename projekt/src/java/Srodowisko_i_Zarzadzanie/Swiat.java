package Srodowisko_i_Zarzadzanie;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Swiat {
    boolean wlasne_dane = false;

    void main() {
        czytanie_danych();
    }

    public void czytanie_danych() {
        String url;
        // Zamiast ścieżki do .txt podajesz URL JDBC do pliku bazy (również ścieżką względną pod Gita!)
        if (!wlasne_dane) {
            url = "jdbc:sqlite:projekt/src/defaultWeather.db";
        } else {
            url = "PODAJ LINK DO WŁASNYCH DANYCH";
        }

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            // Wpisz nazwę swojej tabeli zamiast 'pogoda'
            ResultSet rs = stmt.executeQuery("SELECT * FROM Styczen");

            while (rs.next()) {
                // Odczyt po nazwach kolumn z bazy, np.:
                System.out.println(rs.getString(1) + " | " + rs.getDouble(2));
            }

        } catch (SQLException e) {
            System.out.println("Błąd bazy: " + e.getMessage());
        }

    }
}


