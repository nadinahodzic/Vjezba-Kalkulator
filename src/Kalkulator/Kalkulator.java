package Kalkulator;

import javax.swing.*;
import java.awt.event.ActionListener;

public class Kalkulator {

    private JPanel mainPanel;
    private JTextField txtDisplay;

    private JButton btn0;
    private JButton btn1;
    private JButton btn2;
    private JButton btn3;
    private JButton btn4;
    private JButton btn5;
    private JButton btn6;
    private JButton btn7;
    private JButton btn8;
    private JButton btn9;

    private JButton btnPlus;
    private JButton btnMinus;
    private JButton btnMultiply;
    private JButton btnDivide;

    private JButton btnEquals;
    private JButton btnDecimal;
    private JButton btnAC;
    private JButton btnCE;

    private JButton btnSign;
    private JButton btnPercent;

    private double firstNumber = 0;
    private String operator = "";
    private boolean isOperatorClicked = false;

    public Kalkulator() {

        ActionListener digitListener = e -> {
            JButton b = (JButton) e.getSource();
            if (txtDisplay.getText().equals("0") || txtDisplay.getText().equals("Error") || isOperatorClicked) {
                txtDisplay.setText(b.getText());
                isOperatorClicked = false;
            } else {
                txtDisplay.setText(txtDisplay.getText() + b.getText());
            }
        };

        ActionListener operatorListener = e -> {
            firstNumber = Double.parseDouble(txtDisplay.getText());
            JButton b = (JButton) e.getSource();
            operator = b.getText();
            isOperatorClicked = true;
        };

        btn0.addActionListener(digitListener);
        btn1.addActionListener(digitListener);
        btn2.addActionListener(digitListener);
        btn3.addActionListener(digitListener);
        btn4.addActionListener(digitListener);
        btn5.addActionListener(digitListener);
        btn6.addActionListener(digitListener);
        btn7.addActionListener(digitListener);
        btn8.addActionListener(digitListener);
        btn9.addActionListener(digitListener);

        btnPlus.addActionListener(operatorListener);
        btnMinus.addActionListener(operatorListener);
        btnMultiply.addActionListener(operatorListener);
        btnDivide.addActionListener(operatorListener);

        btnEquals.addActionListener(e -> calculate());
        btnDecimal.addActionListener(e -> addDecimal());
        btnAC.addActionListener(e -> clearAll());
        btnCE.addActionListener(e -> txtDisplay.setText(""));

        btnSign.addActionListener(e -> changeSign());
        btnPercent.addActionListener(e -> percent());
    }

    private void calculate() {
        double secondNumber = Double.parseDouble(txtDisplay.getText());
        double result = 0;

        switch (operator) {
            case "+": result = firstNumber + secondNumber; break;
            case "-": result = firstNumber - secondNumber; break;
            case "*": result = firstNumber * secondNumber; break;
            case "/":
                if (secondNumber == 0) {
                    txtDisplay.setText("Error");
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        txtDisplay.setText(String.valueOf(result));
        firstNumber = result;
    }

    private void addDecimal() {
        if (!txtDisplay.getText().contains(".")) {
            txtDisplay.setText(txtDisplay.getText() + ".");
        }
    }

    private void changeSign() {
        if (!txtDisplay.getText().isEmpty()) {
            double value = Double.parseDouble(txtDisplay.getText());
            value = -value;
            txtDisplay.setText(String.valueOf(value));
        }
    }

    private void percent() {
        if (!txtDisplay.getText().isEmpty()) {
            double value = Double.parseDouble(txtDisplay.getText());
            value = value / 100;
            txtDisplay.setText(String.valueOf(value));
        }
    }

    private void clearAll() {
        txtDisplay.setText("");
        firstNumber = 0;
        operator = "";
        isOperatorClicked = false;
    }

    private void createUIComponents() {
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Kalkulator");
        frame.setContentPane(new Kalkulator().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
