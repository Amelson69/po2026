package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.StringConverter;

public class SamochodController implements SamochodListener {
    public ComboBox carComboBox;
    public Button deleteCarButton;
    public Button addCarButton;
    public Button startButton;
    public Button stopButton;
    public Button addGasButton;
    public Button reduceGasButton;
    public Button gearUpButton;
    public Button gearDownButton;
    public Button pressClutchButton;
    public Button releaseClutchButton;
    public Pane mapPane;
    public ImageView carImageView;
    public TextField modelTextField;
    public TextField regNumberTextField;
    public TextField weightTextField;
    public TextField speedTextField;
    public TextField statusTextField;
    public TextField engineRpmTextField;
    public TextField gearTextField;
    public TextField clutchStateTextField;
    public TextField engineNameTextField;
    public TextField enginePriceTextField;
    public TextField engineWeightTextField;
    public TextField gearNameTextField;
    public TextField gearPriceTextField;
    public TextField gearWeightTextField;
    public TextField clutchNameTextField;
    public TextField clutchPriceTextField;
    public TextField clutchWeightTextField;
    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();


    private Samochod samochod;
    //Punto
    private final Sprzeglo sprzPunciak = new Sprzeglo();
    private final SkrzyniaBiegow skrzPunciak = new SkrzyniaBiegow(sprzPunciak);
    private final Silnik silPunciak = new Silnik(skrzPunciak);
    private final Pozycja pozPunciak = new Pozycja();
    private final Samochod punciak = new Samochod("Punciak", "K1234", 99,
            silPunciak, skrzPunciak, sprzPunciak, pozPunciak);

    //Audi
    private final Sprzeglo sprzAudi = new Sprzeglo();
    private final SkrzyniaBiegow skrzAudi = new SkrzyniaBiegow(sprzAudi);
    private final Silnik silAudi = new Silnik(skrzAudi);
    private final Pozycja pozAudi = new Pozycja();
    private final Samochod audi = new Samochod("Audi", "JP2137", 102,
            silAudi, skrzAudi, sprzAudi, pozAudi);

    public void setIntialValues(){
        //Punciak
            //Sprzęgło
        punciak.sprzeglo().setNazwa("Szybkie Sprzęgło");
        punciak.sprzeglo().setWaga(1);
        punciak.sprzeglo().setCena(69);
            //Skrzynia Biegów
        punciak.skrzynia().setNazwa("Szybka Szkrynia Biegów");
        punciak.skrzynia().setWaga(2);
        punciak.skrzynia().setCena(420);
            //Silnik
        punciak.silnik().setNazwa("Szybki Silnik");
        punciak.silnik().setWaga(8);
        punciak.silnik().setCena(2137);
            //Pozycja
        punciak.pozycja().setX(0);
        punciak.pozycja().setY(0);

        //Punciak
            //Sprzęgło
        audi.sprzeglo().setNazwa("Fajne Sprzęgło");
        audi.sprzeglo().setWaga(2);
        audi.sprzeglo().setCena(70);
            //Skrzynia Biegów
        audi.skrzynia().setNazwa("Fajna Szkrynia Biegów");
        audi.skrzynia().setWaga(3);
        audi.skrzynia().setCena(421);
            //Silnik
        audi.silnik().setNazwa("Fajny Silnik");
        audi.silnik().setWaga(9);
        audi.silnik().setCena(2138);
            //Pozycja
        audi.pozycja().setX(0);
        audi.pozycja().setY(0);
    }



    private void refresh() {
        modelTextField.setText(samochod.model());
        regNumberTextField.setText(samochod.rejestracja());
        weightTextField.setText(String.valueOf(samochod.waga()));
        speedTextField.setText(String.valueOf(samochod.getVelocity()));
        statusTextField.setText(String.valueOf(samochod.silnik().isWlaczony()));
        gearTextField.setText(String.valueOf(samochod.skrzynia().getBieg()));


        engineRpmTextField.setText(String.valueOf(samochod.silnik().getObroty()));
        engineNameTextField.setText(samochod.silnik().getNazwa());
        enginePriceTextField.setText(String.valueOf(samochod.silnik().getCena()));
        engineWeightTextField.setText(String.valueOf(samochod.silnik().getWaga()));

        gearTextField.setText(String.valueOf(samochod.skrzynia().getBieg()));
        gearNameTextField.setText(samochod.skrzynia().getNazwa());
        gearPriceTextField.setText(String.valueOf(samochod.skrzynia().getCena()));
        gearWeightTextField.setText(String.valueOf(samochod.skrzynia().getWaga()));

        clutchStateTextField.setText(samochod.sprzeglo().getStanSprzeglatxt());
        clutchNameTextField.setText(samochod.sprzeglo().getNazwa());
        clutchPriceTextField.setText(String.valueOf(samochod.sprzeglo().getCena()));
        clutchWeightTextField.setText(String.valueOf(samochod.sprzeglo().getWaga()));

        carImageView.setTranslateX(samochod.pozycja().getX());
        carImageView.setTranslateY(samochod.pozycja().getY());
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    public void initialize() {
        samochody.add(punciak);
        samochody.add(audi);
        carComboBox.setItems(samochody);
        carComboBox.setConverter(new StringConverter<Samochod>() {
            @Override
            public String toString(Samochod samochod) {
                return samochod == null ? "" : samochod.model();
            }

            @Override
            public Samochod fromString(String string) {
                return null;
            }
        });
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny((Samochod) carComboBox.getSelectionModel().getSelectedItem());
        setIntialValues();

        carComboBox.setOnAction(event -> {
            ustawAktywny((Samochod) carComboBox.getSelectionModel().getSelectedItem());
            if (samochod != null) {
                refresh();
            }
        });
        refresh();
    }

    @FXML
    private void onStartButton() {
        try {
            samochod.wlacz();
        } catch (Exception wlwyl) {
            pokazBlad(wlwyl.getMessage());
        }
    }
    @FXML
    private void onStopButton() {
        try {
            samochod.wylacz();
        } catch (Exception wlwyl) {
            pokazBlad(wlwyl.getMessage());
        }
    }
    @FXML
    private void onGearUpButton() {
        try {
            samochod.zwiekszBieg();
        } catch (Exception wcSprz) {
            pokazBlad(wcSprz.getMessage());
        }
    }
    @FXML
    private void onGearDownButton() {
        try {
            samochod.zmniejszBieg();
        } catch (Exception wcSprz) {
            pokazBlad(wcSprz.getMessage());
        }
    }
    @FXML
    private void onAddGasButton() {
        try {
            samochod.dodajGazu();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onReduceGasButton() {
        try {
            samochod.ujmijGazu();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    public void onPressClutch() {
        samochod.wcisnijSprzeglo();
    }

    @FXML
    public void onReleaseClutch(){
        samochod.zwolnijSprzeglo();
    }

    @FXML
    private void onAddCarButton() {
    }
    @FXML
    private void onDeleteCarButton() {
        // Pobranie aktualnie wybranego samochodu
        Samochod wybrany = samochod;

        if (wybrany == null) {
            return;
        }

        // Usunięcie samochodu z listy
        samochody.remove(wybrany);

        // Jeśli lista jest pusta
        if (samochody.isEmpty()) {
            samochod = null;
            return;
        }

        // Wybranie pierwszego samochodu z pozostałych
        carComboBox.getSelectionModel().selectFirst();
        samochod = (Samochod) carComboBox.getSelectionModel().getSelectedItem();
    }

    @Override
    public void update() {
        refresh();
    }

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
    }
}
