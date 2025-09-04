package textCode;

import javax.swing.*;

public class textCode{
	  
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
		
		JTextField entrada0 = new JTextField();
		entrada0.setBounds(160, 80, 200, 25);
		
		
		// Cria o botão para calcular o IMC
		JButton button = new JButton("Calcular IMC");
		button.setBounds(360, 60, 200, 25);
		
		
		
		button.addActionListener(e -> {
			
		});
		
		
		// Adiciona os itens na janela
		janela.add(descricao);
		janela.add(descricao0);
		janela.add(entrada);
		janela.add(entrada0);
		
		
		// Torna a janela visível
		janela.setVisible(true);
	}
		
}
			
			
			
