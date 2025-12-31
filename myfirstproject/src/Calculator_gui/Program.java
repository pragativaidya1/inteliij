package Calculator_gui;

import javax.swing.*;

public class Program {public static void main(String[] args) {
    SwingUtilities.invokeLater(new Runnable() {
        public void run() {
            new CalculatorForm();
        }
    });
}
}


