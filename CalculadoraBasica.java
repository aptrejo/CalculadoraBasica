
import javax.swing.*;   
import java.awt.*;        
import java.awt.event.*; 

public class CalculadoraBasica extends JFrame implements ActionListener {

    
    JTextField num1, num2, resultado;
    JButton btnSuma, btnResta, btnMultiplica, btnDivide, btnLimpiar;

    
    public CalculadoraBasica() {
        setTitle("Calculadora Básica");
        setLayout(new BorderLayout(10, 10));
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

       
        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Operaciones"));

        panelCampos.add(new JLabel("Número 1:"));
        num1 = new JTextField();
        panelCampos.add(num1);

        panelCampos.add(new JLabel("Número 2:"));
        num2 = new JTextField();
        panelCampos.add(num2);

        panelCampos.add(new JLabel("Resultado:"));
        resultado = new JTextField();
        resultado.setEditable(false); 
        panelCampos.add(resultado);

        add(panelCampos, BorderLayout.CENTER);

       
        JPanel panelBotones = new JPanel(new GridLayout(1, 5, 10, 10));
        btnSuma = new JButton("+");
        btnResta = new JButton("-");
        btnMultiplica = new JButton("×");
        btnDivide = new JButton("÷");
        btnLimpiar = new JButton("C");

        panelBotones.add(btnSuma);
        panelBotones.add(btnResta);
        panelBotones.add(btnMultiplica);
        panelBotones.add(btnDivide);
        panelBotones.add(btnLimpiar);

        add(panelBotones, BorderLayout.SOUTH);
 
        btnSuma.addActionListener(this);
        btnResta.addActionListener(this);
        btnMultiplica.addActionListener(this);
        btnDivide.addActionListener(this);
        btnLimpiar.addActionListener(this);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = Double.parseDouble(num1.getText());
            double n2 = Double.parseDouble(num2.getText());
            double res = 0;

            if (e.getSource() == btnSuma) res = n1 + n2;
            else if (e.getSource() == btnResta) res = n1 - n2;
            else if (e.getSource() == btnMultiplica) res = n1 * n2;
            else if (e.getSource() == btnDivide) {
                if (n2 == 0) {
                    JOptionPane.showMessageDialog(this, "No se puede dividir entre cero");
                    return;
                }
                res = n1 / n2;
            } else if (e.getSource() == btnLimpiar) {
                num1.setText("");
                num2.setText("");
                resultado.setText("");
                return;
            }
            resultado.setText(String.valueOf(res));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, escribe solo números válidos.");
        }
    }
    public static void main(String[] args) {
        new CalculadoraBasica();
    }
}
