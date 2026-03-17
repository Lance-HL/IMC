import javax.swing.JOptionPane;

public class Principal {
    public static void main(String[] args) {         
        String ValorA = JOptionPane.showInputDialog("Qual o seu peso(kg)?");
        ValorA = ValorA.replace(",", ".");
        int A = Integer.parseInt(ValorA);
        String ValorB = JOptionPane.showInputDialog("Qual a sua altura(m)?");
        ValorB = ValorB.replace(",", ".");
        double B = Double.parseDouble(ValorB);
                double imc = A / (B * B);
                  String imcFormatado = String.format("%.1f", imc);
                
        JOptionPane.showMessageDialog(null, "O seu índice de massa corporal é: " + imcFormatado);
    }
}