package practice22.task2;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CalculatorView extends JFrame {
    private JTextField expressionField;
    private JLabel resultLabel;
    private JButton[] buttons;

    public CalculatorView() {
        super("RPN-калькулятор");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel inputPanel = new JPanel(new GridLayout(3, 1, 4, 4));
        inputPanel.add(new JLabel("Числа и операции через пробел: 2 3 +"));
        expressionField = new JTextField();
        expressionField.setActionCommand("=");
        inputPanel.add(expressionField);
        resultLabel = new JLabel("Результат: ");
        inputPanel.add(resultLabel);
        add(inputPanel, BorderLayout.NORTH);

        String[] labels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "Пробел", "+",
            "C", "="
        };
        buttons = new JButton[labels.length];
        JPanel keyboard = new JPanel(new GridLayout(5, 4, 4, 4));
        for (int i = 0; i < labels.length; i++) {
            buttons[i] = new JButton(labels[i]);
            keyboard.add(buttons[i]);
        }
        add(keyboard, BorderLayout.CENTER);
        setSize(470, 400);
        setLocationRelativeTo(null);
    }

    public void addActionListener(ActionListener listener) {
        expressionField.addActionListener(listener);
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].addActionListener(listener);
        }
    }

    public String getExpression() {
        return expressionField.getText();
    }

    public void append(String text) {
        expressionField.setText(expressionField.getText() + text);
    }

    public void showResult(String text) {
        resultLabel.setText(text);
    }

    public void clear() {
        expressionField.setText("");
        resultLabel.setText("Результат: ");
    }
}
