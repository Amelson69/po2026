package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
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
    public TextField rpmTextField;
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

    private Sprzeglo sprzPunciak = new Sprzeglo();
    private SkrzyniaBiegow skrzPunciak = new SkrzyniaBiegow(sprzPunciak);
    private Silnik silPunciak = new Silnik(skrzPunciak);
    private Pozycja pozPunciak = new Pozycja();
    private Samochod punciak = new Samochod("Fiat", "K1234", 99,
            silPunciak, skrzPunciak, sprzPunciak, pozPunciak);


    private void refresh() {
        modelTextField.setText(punciak.getModel());
        regNumberTextField.setText(punciak.getRejestracja());
        weightTextField.setText(String.valueOf(punciak.getWaga()));
        speedTextField.setText(String.valueOf(punciak.getVelocity()));
        statusTextField.setText(String.valueOf(punciak.getSprzeglo().getStanSprzegla()));
        gearTextField.setText(String.valueOf(punciak.getSkrzynia().getBieg()));
        rpmTextField.setText(String.valueOf(punciak.getSilnik().getObroty()));

        engineNameTextField.setText(silPunciak.getNazwa());
        enginePriceTextField.setText(String.valueOf(silPunciak.getCena()));
        engineWeightTextField.setText(String.valueOf(silPunciak.getWaga()));

        gearNameTextField.setText(skrzPunciak.getNazwa());
        gearPriceTextField.setText(String.valueOf(skrzPunciak.getCena()));
        gearWeightTextField.setText(String.valueOf(skrzPunciak.getWaga()));

        clutchNameTextField.setText(sprzPunciak.getNazwa());
        clutchPriceTextField.setText(String.valueOf(sprzPunciak.getCena()));
        clutchWeightTextField.setText(String.valueOf(sprzPunciak.getWaga()));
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
        sprzPunciak.wcisnij();
        refresh();
    }
    @FXML
    private void onGearDownButton() {
        sprzPunciak.zwolnij();
        refresh();
    }
    @FXML
    private void onAddGasButton() {
        silPunciak.zwiekszObroty();
        refresh();
    }

    @FXML
    private void onReduceGasButton() {
        silPunciak.zmniejszObroty();
        refresh();
    }


}
