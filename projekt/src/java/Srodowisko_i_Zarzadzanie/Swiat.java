package Srodowisko_i_Zarzadzanie;

import java.sql.*;
import java.time.LocalDate;

public class Swiat {
    boolean wlasne_dane = false;
    int dzien = 16;
    int obecna_godzina;
    double obecna_temperatura;
    int wschod;
    int zachod;
    double T_min;
    double T_max;
    double T_sr;
    double opad;

    public record DataWKalendarzu(Miesiac miesiac, int dzienMiesiaca) {
    }


    void main() {
//        czytanie_danych_czasowych();
//        czytanie_danych_pogodowych();
//        licz_godziny_dnia();
        test_sprawdz_temperatura(18,10,13,5,17);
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

    void czytanie_danych_czasowych(){
        String url;
        if (!wlasne_dane) {
            //Źródło danych: https://rafalraczynski.com.pl/imgw-archiwum/
            url = "jdbc:sqlite:projekt/src/Dane_Zewnetrzne/defaultWeather.db";
        } else {
            url = "PODAJ LINK DO WŁASNYCH DANYCH";
        }

        DataWKalendarzu dzisiaj = kalendarz();

        String miesiac_slowo = dzisiaj.miesiac().getNazwa();
        String zapytanie_sql = "SELECT * FROM godziny WHERE miesiąc = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(zapytanie_sql)) {

            pstmt.setString(1, miesiac_slowo); // Java sama doda apostrofy wokół "Styczen"
            ResultSet rs = pstmt.executeQuery();


            if (rs.next()) {
                wschod = rs.getInt(2);
                zachod = rs.getInt(3);
            }

        } catch (SQLException e) {
            System.out.println("Błąd bazy: " + e.getMessage());
        }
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

//                System.out.println("Wczytano dane dla: " + nrDnia + " " + miesiac_slowo);
//                System.out.println(T_min);
//                System.out.println(T_max);
//                System.out.println(T_sr);
//                System.out.println(opad);
            } else {
                System.out.println("Brak rekordu w bazie dla dnia: " + nrDnia);
            }

        } catch (SQLException e) {
            System.out.println("Błąd bazy: " + e.getMessage());
        }

    }

    int licz_godziny_dnia(){
        int x = Math.toIntExact(Math.round((24 * T_sr - 3 * T_max - 21 * T_min) / (T_max - T_min)));
//        System.out.println("a"+ x);
        return x;
    }

    double sprawdz_temperature() {
        return switch ((Integer) obecna_godzina) {
            //dzien (od wschodu do zachodu)
            case Integer d when d >= wschod && d < zachod ->
                    (T_max-T_sr)*Math.sin((obecna_godzina-wschod)/(zachod-wschod))+T_sr;
            //noc (od zachodu do wschodu)
            case Integer d when d >= zachod || d < wschod ->
                    (T_min-T_sr)*Math.sin(Math.PI*(obecna_godzina-zachod)/(wschod-zachod))+T_sr;
            default -> 0.0;

        };
    }

    void test_sprawdz_temperatura(double t_max, double t_min, double t_sr, int w, int z){
        T_max =  t_max;
        T_min = t_min;
        T_sr = t_sr;
        wschod = w;
        zachod = z;

        for (int i = 1; i < 25; i++) {
            obecna_godzina = i;
            String line = String.valueOf(i) + " " + String.valueOf(sprawdz_temperature());
            System.out.println(line);

        }
    }

}


