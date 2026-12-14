package Srodowisko_i_Zarzadzanie;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.Set;

public class Swiat {
    boolean wlasne_dane = false;
    int dzien = 16;
    float T_min;
    float T_max;
    public record DataWKalendarzu(String miesiac, int dzienMiesiaca) {}


    void main() {
        czytanie_danych();
    }


    // ######################################################################################
    // ######################################################################################
    // ################################# WCZYTYWANIE POGODY #################################
    // ######################################################################################
    // ######################################################################################

    public DataWKalendarzu kalendarz() {
        if (dzien != 365) {
            dzien = dzien % 365;
        }
        LocalDate data = LocalDate.ofYearDay(2026, dzien);

        String miesiac = switch (data.getMonthValue()) {
            case 1  -> "Styczen";
            case 2  -> "Luty";
            case 3  -> "Marzec";
            case 4  -> "Kwiecien";
            case 5  -> "Maj";
            case 6  -> "Czerwiec";
            case 7  -> "Lipiec";
            case 8  -> "Sierpien";
            case 9  -> "Wrzesien";
            case 10 -> "Pazdziernik";
            case 11 -> "Listopad";
            case 12 -> "Grudzien";
            default -> throw new IllegalArgumentException("Niepoprawny dzień roku: " + dzien);
        };

        int dzienMiesiaca = data.getDayOfMonth();
        return new DataWKalendarzu(miesiac, dzienMiesiaca);
    }
    void czytanie_danych(){
        String url;
        if (!wlasne_dane) {
            url = "jdbc:sqlite:projekt/src/Dane_Zewnetrzne/defaultWeather.db";
        } else {
            url = "PODAJ LINK DO WŁASNYCH DANYCH";
        }

        //wybieranie tabeli
        String miesiac;
        Set<String> dozwoloneMiesiace = Set.of(
                "Styczen", "Luty", "Marzec", "Kwiecien", "Maj", "Czerwiec",
                "Lipiec", "Sierpien", "Wrzesien", "Pazdziernik", "Listopad", "Grudzien");
        DataWKalendarzu wynik = kalendarz();
        miesiac = wynik.miesiac();
        int dzienMiesiaca = wynik.dzienMiesiaca();

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            // Wybieranie rekordu dla danego dnia
            ResultSet rs = stmt.executeQuery("SELECT * FROM "+ miesiac + " LIMIT 1 OFFSET " + dzienMiesiaca);

            while (rs.next()) {
                // Odczyt po nazwach kolumn z bazy, np.:
                System.out.println(rs.getString(1) + " | " + rs.getDouble(2));
            }

        } catch (SQLException e) {
            System.out.println("Błąd bazy: " + e.getMessage());
        }

    }
}


