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

public class SamochodController {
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
        punciak.getSprzeglo().setNazwa("Szybkie Sprzęgło");
        punciak.getSprzeglo().setWaga(1);
        punciak.getSprzeglo().setCena(69);
            //Skrzynia Biegów
        punciak.getSkrzynia().setNazwa("Szybka Szkrynia Biegów");
        punciak.getSkrzynia().setWaga(2);
        punciak.getSkrzynia().setCena(420);
            //Silnik
        punciak.getSilnik().setNazwa("Szybki Silnik");
        punciak.getSilnik().setWaga(8);
        punciak.getSilnik().setCena(2137);
            //Pozycja
        punciak.getPozycja().setX(0);
        punciak.getPozycja().setY(0);

        //Punciak
            //Sprzęgło
        audi.getSprzeglo().setNazwa("Fajne Sprzęgło");
        audi.getSprzeglo().setWaga(2);
        audi.getSprzeglo().setCena(70);
            //Skrzynia Biegów
        audi.getSkrzynia().setNazwa("Fajna Szkrynia Biegów");
        audi.getSkrzynia().setWaga(3);
        audi.getSkrzynia().setCena(421);
            //Silnik
        audi.getSilnik().setNazwa("Fajny Silnik");
        audi.getSilnik().setWaga(9);
        audi.getSilnik().setCena(2138);
            //Pozycja
        audi.getPozycja().setX(0);
        audi.getPozycja().setY(0);

        refresh();
    }



    private void refresh() {
        modelTextField.setText(samochod.getModel());
        regNumberTextField.setText(samochod.getRejestracja());
        weightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(String.valueOf(samochod.getVelocity()));
        statusTextField.setText(String.valueOf(samochod.getSilnik().isWlaczony()));
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getBieg()));


        engineRpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));
        engineNameTextField.setText(samochod.getSilnik().getNazwa());
        enginePriceTextField.setText(String.valueOf(samochod.getSilnik().getCena()));
        engineWeightTextField.setText(String.valueOf(samochod.getSilnik().getWaga()));

        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getBieg()));
        gearNameTextField.setText(samochod.getSkrzynia().getNazwa());
        gearPriceTextField.setText(String.valueOf(samochod.getSkrzynia().getCena()));
        gearWeightTextField.setText(String.valueOf(samochod.getSkrzynia().getWaga()));

        clutchStateTextField.setText(samochod.getSprzeglo().getStanSprzeglatxt());
        clutchNameTextField.setText(samochod.getSprzeglo().getNazwa());
        clutchPriceTextField.setText(String.valueOf(samochod.getSprzeglo().getCena()));
        clutchWeightTextField.setText(String.valueOf(samochod.getSprzeglo().getWaga()));

        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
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
                return samochod == null ? "" : samochod.getModel();
            }

            @Override
            public Samochod fromString(String string) {
                return null;
            }
        });
        carComboBox.getSelectionModel().selectFirst();
        samochod = (Samochod) carComboBox.getSelectionModel().getSelectedItem();
        setIntialValues();
        carComboBox.setOnAction(event -> {
            samochod = (Samochod) carComboBox.getSelectionModel().getSelectedItem();
            refresh();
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
        refresh();
    }
    @FXML
    private void onStopButton() {
        try {
            samochod.wylacz();
        } catch (Exception wlwyl) {
            pokazBlad(wlwyl.getMessage());
        }
        refresh();
    }
    @FXML
    private void onGearUpButton() {
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception wcSprz) {
            pokazBlad(wcSprz.getMessage());
        }
        refresh();
    }
    @FXML
    private void onGearDownButton() {
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception wcSprz) {
            pokazBlad(wcSprz.getMessage());
        }
        refresh();
    }
    @FXML
    private void onAddGasButton() {
        try {
            samochod.getSilnik().zwiekszObroty();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onReduceGasButton() {
        try {
            samochod.getSilnik().zmniejszObroty();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    public void onPressClutch() {
        samochod.getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    public void onReleaseClutch(){
        samochod.getSprzeglo().zwolnij();
        refresh();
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
            refresh();
            return;
        }

        // Wybranie pierwszego samochodu z pozostałych
        carComboBox.getSelectionModel().selectFirst();
        samochod = (Samochod) carComboBox.getSelectionModel().getSelectedItem();

        refresh();
    }
}
