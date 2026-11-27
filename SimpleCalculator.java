import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SimpleCalculator {

    private JPanel mainPanel;
    private JTextField num1Field, num2Field, resultField;
    private JComboBox<String> operatorBox;
    private DefaultTableModel historyModel;

    private static final String[] OPERATORS = {"+", "-", "*", "/", "%"};

    public SimpleCalculator() {
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        num1Field = new JTextField();
        num2Field = new JTextField();
        operatorBox = new JComboBox<>(OPERATORS);
        resultField = new JTextField();
        resultField.setEditable(false);
        resultField.setFont(resultField.getFont().deriveFont(Font.BOLD, 14f));

        JButton calcButton = new JButton("Calculate");
        JButton clearButton = new JButton("Clear");

        form.add(new JLabel("First Number:"));
        form.add(num1Field);
        form.add(new JLabel("Operator:"));
        form.add(operatorBox);
        form.add(new JLabel("Second Number:"));
        form.add(num2Field);
        form.add(calcButton);
        form.add(clearButton);
        form.add(new JLabel("Result:"));
        form.add(resultField);

        historyModel = new DefaultTableModel(new String[]{"Expression", "Result"}, 0);
        JTable table = new JTable(historyModel);

        calcButton.addActionListener(e -> calculate());
        clearButton.addActionListener(e -> clearForm());

        mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(form, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return mainPanel;
    }

    private void calculate() {
        String text1 = num1Field.getText().trim();
        String text2 = num2Field.getText().trim();
        String op = (String) operatorBox.getSelectedItem();

        if (text1.isEmpty() || text2.isEmpty()) {
            JOptionPane.showMessageDialog(mainPanel, "Please enter both numbers.");
            return;
        }

        double a, b;
        try {
            a = Double.parseDouble(text1);
            b = Double.parseDouble(text2);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainPanel, "Please enter valid numbers.");
            return;
        }

        double result;
        switch (op) {
            case "+": result = a + b; break;
            case "-": result = a - b; break;
            case "*": result = a * b; break;
            case "/":
                if (b == 0) {
                    JOptionPane.showMessageDialog(mainPanel, "Cannot divide by zero.");
                    return;
                }
                result = a / b;
                break;
            case "%":
                if (b == 0) {
                    JOptionPane.showMessageDialog(mainPanel, "Cannot divide by zero.");
                    return;
                }
                result = a % b;
                break;
            default:
                return;
        }

        String shown = (result == Math.floor(result) && !Double.isInfinite(result))
                ? String.valueOf((long) result)
                : String.valueOf(result);

        resultField.setText(shown);
        historyModel.addRow(new Object[]{text1 + " " + op + " " + text2, shown});
    }

    private void clearForm() {
        num1Field.setText("");
        num2Field.setText("");
        operatorBox.setSelectedIndex(0);
        resultField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Calculator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new SimpleCalculator().getPanel());
            frame.setSize(600, 450);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
