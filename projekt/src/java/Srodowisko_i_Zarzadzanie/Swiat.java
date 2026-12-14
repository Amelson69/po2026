package Srodowisko_i_Zarzadzanie;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

public class Swiat {
    boolean wlasne_dane = false;
    int dzien = 16;
    double T_min;
    double T_max;
    double T_sr;
    double opad;
    public record DataWKalendarzu(Miesiac miesiac, int dzienMiesiaca) {}


    void main() {
        czytanie_danych();
        licz();
    }


    // ######################################################################################
    // ######################################################################################
    // ################################# WCZYTYWANIE POGODY #################################
    // ######################################################################################
    // ######################################################################################


    public DataWKalendarzu kalendarz() {
        int dzienRoku = ((dzien - 1) % 365) + 1;
        LocalDate data = LocalDate.ofYearDay(2026, dzienRoku);

        Miesiac miesiac = Miesiac.zNumeru(data.getMonthValue());
        return new DataWKalendarzu(miesiac, data.getDayOfMonth());
    }


    void czytanie_danych(){
        String url;
        if (!wlasne_dane) {
            //Źródło danych: https://rafalraczynski.com.pl/imgw-archiwum/
            url = "jdbc:sqlite:projekt/src/Dane_Zewnetrzne/defaultWeather.db";
        } else {
            url = "PODAJ LINK DO WŁASNYCH DANYCH";
        }

        //wybieranie tabeli

        Miesiac miesiac;
        DataWKalendarzu wynik = kalendarz();
        miesiac = wynik.miesiac();
        int dzienMiesiaca = wynik.dzienMiesiaca();

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            // Wybieranie rekordu dla danego dnia
            ResultSet rs = stmt.executeQuery("SELECT * FROM "+ miesiac + " LIMIT 1 OFFSET " + (dzienMiesiaca - 1));

            T_min = rs.getDouble(2);
            T_max = rs.getDouble(3);
            T_sr = rs.getDouble(4);
            opad = rs.getDouble(7);
            System.out.println(T_min);
            System.out.println(T_max);
            System.out.println(T_sr);
            System.out.println(opad);// + " | " + rs.getDouble(2) + " | " + rs.getDouble(3));


        } catch (SQLException e) {
            System.out.println("Błąd bazy: " + e.getMessage());
        }

    }

    int licz(){
        int x = Math.toIntExact(Math.round((24 * T_sr - 3 * T_max - 21 * T_min) / (T_max - T_min)));
        System.out.println("a"+ x);
        return x;
    }
}


