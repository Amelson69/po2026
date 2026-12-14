package Srodowisko_i_Zarzadzanie;

import java.sql.*;
import java.time.LocalDate;

public class Swiat {
    boolean wlasne_dane = false;
    int dzien = 16;
    double T_min;
    double T_max;
    double T_sr;
    double opad;

    public record DataWKalendarzu(Miesiac miesiac, int dzienMiesiaca) {
    }


    void main() {
        czytanie_danych_pogodowych();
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
        int dzienMiesiaca = data.getDayOfMonth();

        return new DataWKalendarzu(miesiac, dzienMiesiaca);
    }


    void czytanie_danych_pogodowych() {
        String url;
        if (!wlasne_dane) {
            //Źródło danych: https://rafalraczynski.com.pl/imgw-archiwum/
            url = "jdbc:sqlite:projekt/src/Dane_Zewnetrzne/defaultWeather.db";
        } else {
            url = "PODAJ LINK DO WŁASNYCH DANYCH";
        }

        //wybieranie tabeli

        DataWKalendarzu dzisiaj = kalendarz();

        // Nazwa miesiąca jako słowo (String) -> do nazwy tabeli w SQL
        String miesiac_slowo = dzisiaj.miesiac().getNazwa();
        // Numer miesiąca jako liczba (int) -> w razie potrzeby do obliczeń/warunków
        int miesiac_liczba = dzisiaj.miesiac().getNumer();
        int nrDnia = dzisiaj.dzienMiesiaca();

        String zapytanie_sql = "SELECT * FROM " + miesiac_slowo + " LIMIT 1 OFFSET ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(zapytanie_sql)) {

            pstmt.setInt(1, nrDnia - 1); // podstawia (nrDnia - 1) pod znak '?'
            ResultSet rs = pstmt.executeQuery(); // bez argumentu w nawiasach!

            if (rs.next()) {
                T_min = rs.getDouble(2);
                T_max = rs.getDouble(3);
                T_sr = rs.getDouble(4);
                opad = rs.getDouble(7);

                System.out.println("Wczytano dane dla: " + nrDnia + " " + miesiac_slowo);
                System.out.println(T_min);
                System.out.println(T_max);
                System.out.println(T_sr);
                System.out.println(opad);
            } else {
                System.out.println("Brak rekordu w bazie dla dnia: " + nrDnia);
            }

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


