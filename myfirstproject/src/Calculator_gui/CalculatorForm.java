package Calculator_gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorForm {


        private JFrame frame;
        private JTextField num1Field;
        private JTextField num2Field;
        private JTextField resultField;

        public CalculatorForm() {
            createForm();
        }

        private void createForm() {
            frame = new JFrame("Calculator Form");
            frame.setSize(200, 100);
            frame.setLayout(new BorderLayout());

            JPanel textPanel = new JPanel();
            textPanel.setLayout(new GridLayout(3, 2));

            textPanel.add(new JLabel("Number 1:"));
            num1Field = new JTextField();
            textPanel.add(num1Field);

            textPanel.add(new JLabel("Number 2:"));
            num2Field = new JTextField();
            textPanel.add(num2Field);

            textPanel.add(new JLabel("Result:"));
            resultField = new JTextField();
            resultField.setEditable(false);
            textPanel.add(resultField);

            frame.add(textPanel, BorderLayout.CENTER);

            JPanel buttonPanel = new JPanel();

            JButton[] buttons = new JButton[] {
                    new JButton("Addition"),
                    new JButton("Subtraction"),
                    new JButton("Multiplication"),
                    new JButton("Division"),
                    new JButton("Clear"),
                    new JButton("Close")
            };

            String[] operations = new String[] {"+", "-", "*", "/"};

            buttons[0].addActionListener(new OperationListener(num1Field, num2Field, resultField, operations[0]));
            buttons[1].addActionListener(new OperationListener(num1Field, num2Field, resultField, operations[1]));
            buttons[2].addActionListener(new OperationListener(num1Field, num2Field, resultField, operations[2]));
            buttons[3].addActionListener(new OperationListener(num1Field, num2Field, resultField, operations[3]));
            buttons[4].addActionListener(new ClearListener(num1Field, num2Field, resultField));
            buttons[5].addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    System.exit(0);
                }
            });

            for (JButton button : buttons) {
                buttonPanel.add(button);
            }

            frame.add(buttonPanel, BorderLayout.SOUTH);

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }

        private class OperationListener implements ActionListener {
            private JTextField num1Field;
            private JTextField num2Field;
            private JTextField resultField;
            private String operation;

            public OperationListener(JTextField num1Field, JTextField num2Field, JTextField resultField, String operation) {
                this.num1Field = num1Field;
                this.num2Field = num2Field;
                this.resultField = resultField;
                this.operation = operation;
            }

            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(num1Field.getText());
                    double num2 = Double.parseDouble(num2Field.getText());

                    double result;
                    switch (operation) {
                        case "+":
                            result = num1 + num2;
                            break;
                        case "-":
                            result = num1 - num2;
                            break;
                        case "*":
                            result = num1 * num2;
                            break;
                        case "/":
                            if (num2 != 0) {
                                result = num1 / num2;
                            } else {
                                JOptionPane.showMessageDialog(frame, "Cannot divide by zero");
                                return;
                            }
                            break;
                        default:
                            return;
                    }

                    resultField.setText(String.valueOf(result));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input");
                }
            }
        }

        private class ClearListener implements ActionListener {
            private JTextField num1Field;
            private JTextField num2Field;
            private JTextField resultField;

            public ClearListener(JTextField num1Field, JTextField num2Field, JTextField resultField) {
                this.num1Field = num1Field;
                this.num2Field = num2Field;
                this.resultField = resultField;
            }

            public void actionPerformed(ActionEvent e) {
                num1Field.setText("");
                num2Field.setText("");
                resultField.setText("");
            }
        }


    }
