package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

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


    private final Sprzeglo sprzPunciak = new Sprzeglo();
    private final SkrzyniaBiegow skrzPunciak = new SkrzyniaBiegow(sprzPunciak);
    private final Silnik silPunciak = new Silnik(skrzPunciak);
    private final Pozycja pozPunciak = new Pozycja();
    private final Samochod punciak = new Samochod("Fiat", "K1234", 99,
            silPunciak, skrzPunciak, sprzPunciak, pozPunciak);

    public void setValues(){
            //Sprzęgło
            sprzPunciak.setNazwa("Szybkie Sprzęgło");
            sprzPunciak.setWaga(1);
            sprzPunciak.setCena(69);
            //Skrzynia Biegów
            skrzPunciak.setNazwa("Szybka Szkrynia Biegów");
            skrzPunciak.setWaga(2);
            skrzPunciak.setCena(69);
            //Silnik
            silPunciak.setNazwa("Szybki Silnik");
            silPunciak.setWaga(8);
            silPunciak.setCena(2137);
            //Pozycja
            pozPunciak.setX(0);
            pozPunciak.setY(0);
            //Cel
            refresh();
    }



    private void refresh() {
        modelTextField.setText(punciak.getModel());
        regNumberTextField.setText(punciak.getRejestracja());
        weightTextField.setText(String.valueOf(punciak.getWaga()));
        speedTextField.setText(String.valueOf(punciak.getVelocity()));
        statusTextField.setText(String.valueOf(punciak.getSilnik().isWlaczony()));
        gearTextField.setText(String.valueOf(punciak.getSkrzynia().getBieg()));


        engineRpmTextField.setText(String.valueOf(punciak.getSilnik().getObroty()));
        engineNameTextField.setText(silPunciak.getNazwa());
        enginePriceTextField.setText(String.valueOf(silPunciak.getCena()));
        engineWeightTextField.setText(String.valueOf(silPunciak.getWaga()));

        gearTextField.setText(String.valueOf(skrzPunciak.getBieg()));
        gearNameTextField.setText(skrzPunciak.getNazwa());
        gearPriceTextField.setText(String.valueOf(skrzPunciak.getCena()));
        gearWeightTextField.setText(String.valueOf(skrzPunciak.getWaga()));

        clutchStateTextField.setText(sprzPunciak.getStanSprzeglatxt());
        clutchNameTextField.setText(sprzPunciak.getNazwa());
        clutchPriceTextField.setText(String.valueOf(sprzPunciak.getCena()));
        clutchWeightTextField.setText(String.valueOf(sprzPunciak.getWaga()));

        carImageView.setTranslateX(punciak.getPozycja().getX());
        carImageView.setTranslateY(punciak.getPozycja().getY());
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
        setValues();
        refresh();
    }

    @FXML
    private void onStartButton() {
        punciak.wlacz();
        refresh();
    }
    @FXML
    private void onStopButton() {
        punciak.wlacz();
        refresh();
    }
    @FXML
    private void onGearUpButton() {
        try {
            punciak.getSkrzynia().zwiekszBieg();
        } catch (Exception wcSprz) {
            pokazBlad(wcSprz.getMessage());
        }
        refresh();
    }
    @FXML
    private void onGearDownButton() {
        try {
            punciak.getSkrzynia().zmniejszBieg();
        } catch (Exception wcSprz) {
            pokazBlad(wcSprz.getMessage());
        }
        refresh();
    }
    @FXML
    private void onAddGasButton() {
        try {
            punciak.getSilnik().zwiekszObroty();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onReduceGasButton() {
        try {
            punciak.getSilnik().zmniejszObroty();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    public void onPressClutch() {
        sprzPunciak.wcisnij();
        refresh();
    }

    @FXML
    public void onReleaseClutch(){
        sprzPunciak.zwolnij();
        refresh();
    }
}
