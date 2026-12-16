import javax.swing.*;
import java.awt.*;

public class Main {

    // Content to be displayed
    static String container = "";

    // Variables used for calculations
    static double firstNumber = 0;
    static String operator = "";
    static boolean newNumber = true;

    // Display
    static JLabel display;

    public static void main(String[] args) {

        // Frame Code
        JFrame frame = new JFrame("Calculator");
        frame.getContentPane().setBackground(new Color(43, 45, 66));
        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        // Text display
        JPanel displayPanel = new JPanel();
        displayPanel.setLayout(new BorderLayout());
        displayPanel.setBackground(new Color(43, 45, 66));

        display = new JLabel("0");
        display.setForeground(Color.WHITE);
        display.setFont(new Font("Arial", Font.PLAIN, 40));
        display.setHorizontalAlignment(JLabel.RIGHT);

        displayPanel.add(display, BorderLayout.SOUTH);
        displayPanel.setPreferredSize(new Dimension(400, 0));
        frame.add(displayPanel);

        // Buttons
        JPanel buttonsGrid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        buttonsGrid.setBackground(new Color(43, 45, 66));

        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(2, 2, 2, 2);

        JButton button;

        // First row
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 1;

        button = new JButton("AC");
        button.addActionListener(e -> clear());
        styleButton(button, true);
        buttonsGrid.add(button, gbc);

        gbc.gridx = 1;
        button = new JButton("+/-");
        button.addActionListener(e -> changeSign());
        styleButton(button, false);
        buttonsGrid.add(button, gbc);

        gbc.gridx = 2;
        button = new JButton("%");
        button.addActionListener(e -> percentage());
        styleButton(button, false);
        buttonsGrid.add(button, gbc);

        gbc.gridx = 3;
        button = new JButton("/");
        button.addActionListener(e -> chooseOperator("/"));
        styleButton(button, true);
        buttonsGrid.add(button, gbc);

        // Second row
        gbc.gridy = 1;
        gbc.gridx = 0;

        button = createNumberButton("7");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 1;
        button = createNumberButton("8");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 2;
        button = createNumberButton("9");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 3;
        button = new JButton("x");
        button.addActionListener(e -> chooseOperator("x"));
        styleButton(button, true);
        buttonsGrid.add(button, gbc);

        // Third row
        gbc.gridy = 2;
        gbc.gridx = 0;

        button = createNumberButton("4");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 1;
        button = createNumberButton("5");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 2;
        button = createNumberButton("6");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 3;
        button = new JButton("-");
        button.addActionListener(e -> chooseOperator("-"));
        styleButton(button, true);
        buttonsGrid.add(button, gbc);

        // Fourth row
        gbc.gridy = 3;
        gbc.gridx = 0;

        button = createNumberButton("1");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 1;
        button = createNumberButton("2");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 2;
        button = createNumberButton("3");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 3;
        button = new JButton("+");
        button.addActionListener(e -> chooseOperator("+"));
        styleButton(button, true);
        buttonsGrid.add(button, gbc);

        // Fifth row
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        button = createNumberButton("0");
        buttonsGrid.add(button, gbc);

        gbc.gridx = 2;
        gbc.gridwidth = 1;

        button = new JButton(".");
        button.addActionListener(e -> addDecimal());
        styleButton(button, false);
        buttonsGrid.add(button, gbc);

        gbc.gridx = 3;

        button = new JButton("=");
        button.addActionListener(e -> calculate());
        styleButton(button, true);
        buttonsGrid.add(button, gbc);

        // Add grid to frame
        frame.add(buttonsGrid);

        // Displaying the frame
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Create number buttons
    public static JButton createNumberButton(String number) {

        JButton button = new JButton(number);

        button.addActionListener(e -> {

            if (newNumber) {
                container = number;
                newNumber = false;
            } else {
                container += number;
            }

            display.setText(container);
        });

        styleButton(button, false);

        return button;
    }

    // Customize buttons
    public static void styleButton(JButton button, boolean isOperator) {

        if (isOperator) {
            button.setBackground(new Color(0xFCBF49));
            button.setForeground(Color.BLACK);
        } else {
            button.setBackground(new Color(0x4A4E69));
            button.setForeground(Color.WHITE);
        }

        button.setFont(new Font("Arial", Font.BOLD, 22));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
    }

    // Clear everything
    public static void clear() {

        container = "";
        firstNumber = 0;
        operator = "";
        newNumber = true;

        display.setText("0");
    }

    // Select an operator
    public static void chooseOperator(String selectedOperator) {

        if (container.isEmpty()) {
            return;
        }

        firstNumber = Double.parseDouble(container);
        operator = selectedOperator;

        container = "";
        newNumber = true;

        display.setText("0");
    }

    // Perform calculation
    public static void calculate() {

        if (container.isEmpty() || operator.isEmpty()) {
            return;
        }

        double secondNumber = Double.parseDouble(container);
        double result = 0;

        switch (operator) {

            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "x":
                result = firstNumber * secondNumber;
                break;

            case "/":

                if (secondNumber == 0) {
                    display.setText("Error");
                    container = "";
                    operator = "";
                    newNumber = true;
                    return;
                }

                result = firstNumber / secondNumber;
                break;
        }

        // Remove unnecessary decimal zeros
        container = formatResult(result);

        display.setText(container);

        operator = "";
        newNumber = true;
    }

    // Add decimal point
    public static void addDecimal() {

        if (newNumber) {
            container = "0.";
            newNumber = false;
        } else if (!container.contains(".")) {
            container += ".";
        }

        display.setText(container);
    }

    // Change positive number to negative and vice versa
    public static void changeSign() {

        if (container.isEmpty()) {
            return;
        }

        double number = Double.parseDouble(container);

        number *= -1;

        container = formatResult(number);

        display.setText(container);
        newNumber = false;
    }

    // Percentage
    public static void percentage() {

        if (container.isEmpty()) {
            return;
        }

        double number = Double.parseDouble(container);

        number /= 100;

        container = formatResult(number);

        display.setText(container);
        newNumber = false;
    }

    // Format numbers
    public static String formatResult(double number) {

        if (number == (long) number) {
            return String.valueOf((long) number);
        }

        return String.valueOf(number);
    }
}