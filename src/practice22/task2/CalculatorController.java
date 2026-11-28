package practice22.task2;

import practice22.task1.RpnCalculator;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorController implements ActionListener {
    private RpnCalculator model;
    private CalculatorView view;

    public CalculatorController(RpnCalculator model, CalculatorView view) {
        this.model = model;
        this.view = view;
        view.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        String command = event.getActionCommand();
        if (command.equals("=")) {
            try {
                view.showResult("Результат: " + model.calculate(view.getExpression()));
            } catch (RuntimeException e) {
                view.showResult("Ошибка: " + e.getMessage());
            }
        } else if (command.equals("C")) {
            view.clear();
        } else if (command.equals("Пробел")) {
            view.append(" ");
        } else {
            view.append(command);
        }
    }
}
