package org.example.lab5tipcalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class TipCalculatorController {

    // Formatters for currency and percentages
    private static final NumberFormat currency = NumberFormat.getCurrencyInstance();
    private static final NumberFormat percent = NumberFormat.getPercentInstance();

    private BigDecimal tipPercentage = new BigDecimal(0.15); // default 15%

    // GUI controls
    @FXML
    private TextField amountTextField;

    @FXML
    private Label tipPercentageLabel;

    @FXML
    private Slider tipPercentageSlider;

    @FXML
    private TextField tipTextField;

    @FXML
    private TextField totalTextField;

    public void initialize() {
        currency.setRoundingMode(RoundingMode.HALF_UP);

        // Bind the label text to the slider’s value
        tipPercentageLabel.textProperty().bind(
                Bindings.createStringBinding(
                        () -> percent.format(tipPercentageSlider.getValue() / 100.0),
                        tipPercentageSlider.valueProperty()
                )
        );

        // When slider changes → recalculate
        tipPercentageSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            tipPercentage = BigDecimal.valueOf(newVal.doubleValue() / 100.0);
            calculate();
        });

        // When amount changes → recalculate
        amountTextField.textProperty().addListener((obs, oldVal, newVal) -> {
            calculate();
        });
    }

    private void calculate() {
        try {
            if (amountTextField.getText().isEmpty()) {
                tipTextField.clear();
                totalTextField.clear();
                return;
            }

            BigDecimal amount = new BigDecimal(amountTextField.getText());
            BigDecimal tip = amount.multiply(tipPercentage);
            BigDecimal total = amount.add(tip);

            tipTextField.setText(currency.format(tip));
            totalTextField.setText(currency.format(total));
        } catch (NumberFormatException ex) {
            tipTextField.clear();
            totalTextField.clear();
        }
    }
}
