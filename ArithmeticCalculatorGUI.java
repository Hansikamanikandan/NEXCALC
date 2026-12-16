
import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class ArithmeticCalculatorGUI extends JFrame {

    JTextField num1Field, num2Field;
    JLabel resultLabel, statusLabel;

    Color background = new Color(15, 23, 42);
    Color panelColor = new Color(30, 41, 59);
    Color purple = new Color(124, 58, 237);
    Color cyan = new Color(6, 182, 212);

    DecimalFormat format = new DecimalFormat("0.##########");

    ArithmeticCalculatorGUI() {

        setTitle("NOVA CALC - Arithmetic Calculator");
        setSize(520, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(background);
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // HEADER
        JLabel heading = new JLabel("NOVA CALC", JLabel.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "SMART ARITHMETIC CALCULATOR",
            JLabel.CENTER
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(cyan);

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setBackground(background);
        header.add(heading);
        header.add(subtitle);

        // INPUT SECTION
        JPanel inputPanel = new JPanel(new GridLayout(4, 1, 10, 8));
        inputPanel.setBackground(panelColor);
        inputPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel firstLabel = createLabel("FIRST NUMBER");
        num1Field = createField();

        JLabel secondLabel = createLabel("SECOND NUMBER");
        num2Field = createField();

        inputPanel.add(firstLabel);
        inputPanel.add(num1Field);
        inputPanel.add(secondLabel);
        inputPanel.add(num2Field);

        // OPERATION BUTTONS
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 12, 12));
        buttonPanel.setBackground(background);

        String[] operations = {
            "+", "-", "*", "/", "%", "^"
        };

        String[] names = {
            "ADD", "SUBTRACT", "MULTIPLY",
            "DIVIDE", "MODULO", "POWER"
        };

        for (int i = 0; i < operations.length; i++) {

            final String operation = operations[i];

            JButton button = new JButton(
                operations[i] + "\n" + names[i]
            );

            button.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
            );

            button.setForeground(Color.WHITE);
            button.setBackground(purple);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );

            button.addActionListener(e -> calculate(operation));

            buttonPanel.add(button);
        }

        // RESULT SECTION
        JPanel resultPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        resultPanel.setBackground(panelColor);
        resultPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        JLabel resultHeading = createLabel("CALCULATION RESULT");

        resultLabel = new JLabel("0", JLabel.CENTER);
        resultLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 30)
        );
        resultLabel.setForeground(new Color(52, 211, 153));

        statusLabel = new JLabel(
            "Enter two numbers to begin",
            JLabel.CENTER
        );
        statusLabel.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
        );
        statusLabel.setForeground(Color.LIGHT_GRAY);

        resultPanel.add(resultHeading);
        resultPanel.add(resultLabel);
        resultPanel.add(statusLabel);

        // CLEAR BUTTON
        JButton clearButton = new JButton("CLEAR ALL");

        clearButton.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );
        clearButton.setForeground(Color.WHITE);
        clearButton.setBackground(cyan);
        clearButton.setFocusPainted(false);

        clearButton.addActionListener(e -> clearFields());

        // CENTER CONTENT
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 0, 15));
        centerPanel.setBackground(background);

        centerPanel.add(inputPanel);
        centerPanel.add(buttonPanel);
        centerPanel.add(resultPanel);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(clearButton, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(cyan);

        return label;
    }

    JTextField createField() {

        JTextField field = new JTextField();

        field.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        field.setHorizontalAlignment(JTextField.CENTER);
        field.setBackground(new Color(51, 65, 85));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(
            BorderFactory.createLineBorder(purple, 1)
        );

        return field;
    }

    void calculate(String operation) {

        try {

            double a = Double.parseDouble(
                num1Field.getText().trim()
            );

            double b = Double.parseDouble(
                num2Field.getText().trim()
            );

            double result = 0;

            switch (operation) {

                case "+":
                    result = a + b;
                    break;

                case "-":
                    result = a - b;
                    break;

                case "*":
                    result = a * b;
                    break;

                case "/":

                    if (b == 0) {
                        statusLabel.setText(
                            "Error: Cannot divide by zero"
                        );
                        resultLabel.setText("ERROR");
                        return;
                    }

                    result = a / b;
                    break;

                case "%":

                    if (b == 0) {
                        statusLabel.setText(
                            "Error: Modulo by zero is undefined"
                        );
                        resultLabel.setText("ERROR");
                        return;
                    }

                    result = a % b;
                    break;

                case "^":
                    result = Math.pow(a, b);
                    break;
            }

            if (Double.isNaN(result) ||
                Double.isInfinite(result)) {

                resultLabel.setText("ERROR");
                statusLabel.setText(
                    "Result is outside the supported numeric range"
                );
                return;
            }

            resultLabel.setText(format.format(result));

            statusLabel.setText(
                format.format(a) + " " +
                operation + " " +
                format.format(b) + " = " +
                format.format(result)
            );

        } catch (NumberFormatException ex) {

            resultLabel.setText("ERROR");

            statusLabel.setText(
                "Please enter valid numbers in both fields"
            );
        }
    }

    void clearFields() {

        num1Field.setText("");
        num2Field.setText("");

        resultLabel.setText("0");

        statusLabel.setText(
            "Enter two numbers to begin"
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new ArithmeticCalculatorGUI()
        );
    }
}
