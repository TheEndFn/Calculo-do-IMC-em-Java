package textCode;

import javax.swing.*;

public class textCode{
	
	double entrada, entrada0;
	  
	public static void main(String[] args) {
		
		// Cria a janela
		JFrame janela = new JFrame("Calculo IMC: ");
		janela.setSize(800, 400);
		janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		janela.setLayout(null);
		janela.setLocationRelativeTo(null);
		
		
		// Cria texto descritivo para a entrada
		JLabel descricao = new JLabel("INSIRA SUA ALTURA (m): ");
		descricao.setBounds(5, 40, 200, 25);
		
		JLabel descricao0 = new JLabel("INSIRA SEU PESO (Kg): ");
		descricao0.setBounds(5, 80, 200, 25);
		
		
		// Campo para entrar com dados
		JTextField entrada = new JTextField();
		entrada.setBounds(160, 40, 200, 25);
		
		JTextField entrada0= new JTextField();
		entrada0.setBounds(160, 80, 200, 25);
	
		
		// Cria o botão para calcular o IMC
		JButton button = new JButton("Calcular IMC");
		button.setBounds(380, 60, 200, 25);
		
		
		// Mostrará o resultado
		JLabel resultado = new JLabel();
		resultado.setBounds(380, 100, 200, 25);
		
		
		// Ação do botão
		button.addActionListener(e -> {	
			try {
				double altura = Double.parseDouble(entrada.getText());
				double peso = Double.parseDouble(entrada0.getText());
				
				double imc = peso / Math.pow(altura, 2);
			
				resultado.setText(String.format("Seu IMC é: %.2f	", imc));
			} catch (NumberFormatException x) {
				JOptionPane.showMessageDialog(janela, "Por favor, insira válidos.", "ERRO", JOptionPane.ERROR_MESSAGE);
			}
		});
		
		
		// Adiciona os itens na janela
		janela.add(descricao);
		janela.add(descricao0);
		janela.add(entrada);
		janela.add(entrada0);
		janela.add(button);
		janela.add(resultado);
		janela.add(resultado);		
		
		// Torna a janela visível
		janela.setVisible(true);
	}
		
}
			
			
			
