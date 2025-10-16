import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calculator extends JFrame implements ActionListener {

    private JLabel operationLabel;
    private JTextField display;
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;
    private boolean isOperatorPressed = false;

    public Calculator() {
        setTitle("Modern Java Calculator");
        setSize(360, 540);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(30, 30, 30));

        // Operation label (shows e.g., "123 +")
        operationLabel = new JLabel("", SwingConstants.RIGHT);
        operationLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        operationLabel.setForeground(new Color(180, 180, 180));
        operationLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 0, 10));

        // Display field
        display = new JTextField();
        display.setFont(new Font("Consolas", Font.BOLD, 32));
        display.setBackground(new Color(50, 50, 50));
        display.setForeground(Color.WHITE);
        display.setCaretColor(Color.WHITE);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add both labels
        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBackground(new Color(30, 30, 30));
        displayPanel.add(operationLabel, BorderLayout.NORTH);
        displayPanel.add(display, BorderLayout.CENTER);
        add(displayPanel, BorderLayout.NORTH);

        // Buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 10, 10));
        panel.setBackground(new Color(30, 30, 30));

        String[] buttons = {
                "C", "←", "/", "*",
                "7", "8", "9", "-",
                "4", "5", "6", "+",
                "1", "2", "3", "=",
                "0", ".", "", ""
        };

        for (String text : buttons) {
            if (!text.isEmpty()) {
                JButton button = new JButton(text);
                button.setFont(new Font("Segoe UI", Font.BOLD, 22));
                styleButton(button, text);
                button.addActionListener(this);
                panel.add(button);
            } else {
                panel.add(new JLabel());
            }
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void styleButton(JButton button, String text) {
        button.setFocusable(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setForeground(Color.WHITE);

        // Color palette
        Color numberColor = new Color(60, 63, 65);
        Color operatorColor = new Color(76, 175, 80);
        Color clearColor = new Color(244, 67, 54);
        Color specialColor = new Color(33, 150, 243);

        if (text.equals("C")) button.setBackground(clearColor);
        else if (text.equals("=")) button.setBackground(specialColor);
        else if ("/*-+".contains(text)) button.setBackground(operatorColor);
        else button.setBackground(numberColor);

        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(40, 40, 40)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if ((command.charAt(0) >= '0' && command.charAt(0) <= '9') || command.equals(".")) {
            if (isOperatorPressed) {
                display.setText("");
                isOperatorPressed = false;
            }
            display.setText(display.getText() + command);
            if (operator != '\0') {
                operationLabel.setText(num1 + " " + operator + " " + display.getText());
            }
        } 
        else if (command.equals("C")) {
            display.setText("");
            operationLabel.setText("");
            num1 = num2 = result = 0;
            operator = '\0';
        } 
        else if (command.equals("←")) {
            String current = display.getText();
            if (current.length() > 0) {
                display.setText(current.substring(0, current.length() - 1));
            }
            if (operator != '\0') {
                operationLabel.setText(num1 + " " + operator + " " + display.getText());
            }
        } 
        else if (command.equals("=")) {
            try {
                num2 = Double.parseDouble(display.getText());
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/':
                        if (num2 == 0) {
                            display.setText("Error");
                            operationLabel.setText("");
                            return;
                        }
                        result = num1 / num2;
                        break;
                }
                display.setText(String.valueOf(result));
                operationLabel.setText(num1 + " " + operator + " " + num2 + " =");
                num1 = result;
                operator = '\0';
            } catch (Exception ex) {
                display.setText("Error");
                operationLabel.setText("");
            }
        } 
        else {
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = command.charAt(0);
                isOperatorPressed = true;
                operationLabel.setText(num1 + " " + operator);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}


