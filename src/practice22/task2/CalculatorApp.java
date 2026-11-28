package practice22.task2;

import practice22.task1.RpnCalculator;

import javax.swing.SwingUtilities;

public class CalculatorApp implements Runnable {
    @Override
    public void run() {
        RpnCalculator model = new RpnCalculator();
        CalculatorView view = new CalculatorView();
        new CalculatorController(model, view);
        view.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new CalculatorApp());
    }
}
