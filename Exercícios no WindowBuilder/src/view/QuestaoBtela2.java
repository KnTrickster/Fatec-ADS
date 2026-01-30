/* Crie uma interface gráfica que permita o usuário fazer o login em seu perfil (Usuário: admin; Senha: 123456). 
 * Ao inserir o login corretamente, ele será direcionado a uma janela com um Quiz. 
 * A última janela fecha ao enviar o resultado do Quiz, é necessário apresentar quantas respostas estavam corretas. 
 * Obs: Mande uma mensagem especial para a ocasião em que todas as respostas estão corretas!
*/

package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class QuestaoBtela2 {

	JFrame frame;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_branco;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					QuestaoBtela2 window = new QuestaoBtela2();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public QuestaoBtela2() {
		initialize();
	}
	
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Vermelho + Azul?");
		lblNewLabel.setBounds(58, 38, 119, 14);
		frame.getContentPane().add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(299, 35, 86, 20);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Preto + Branco?");
		lblNewLabel_1.setBounds(58, 89, 119, 14);
		frame.getContentPane().add(lblNewLabel_1);
		
		textField_1 = new JTextField();
		textField_1.setBounds(299, 86, 86, 20);
		frame.getContentPane().add(textField_1);
		textField_1.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Qual cor resulta da ausência de cores?");
		lblNewLabel_2.setBounds(21, 144, 256, 14);
		frame.getContentPane().add(lblNewLabel_2);
		
		textField_2 = new JTextField();
		textField_2.setBounds(299, 141, 86, 20);
		frame.getContentPane().add(textField_2);
		textField_2.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("E qual vem da mistura de todas?");
		lblNewLabel_3.setBounds(21, 194, 245, 14);
		frame.getContentPane().add(lblNewLabel_3);
		
		textField_branco = new JTextField();
		textField_branco.setBounds(299, 191, 86, 20);
		frame.getContentPane().add(textField_branco);
		textField_branco.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("Quiz de Cores!");
		lblNewLabel_4.setForeground(Color.RED);
		lblNewLabel_4.setBounds(185, 11, 112, 14);
		frame.getContentPane().add(lblNewLabel_4);
		
		JButton btnResposta = new JButton("Responder");
		btnResposta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int acertos = 0;
				String respostaA = textField.getText();
				String respostaB = textField_1.getText();
				String respostaC = textField_2.getText();
				String respostaD = textField_branco.getText();
				if(respostaA.equalsIgnoreCase("roxo")) {
					acertos++;
				}
				if(respostaB.equalsIgnoreCase("cinza")) {
					acertos++;
				}
				if(respostaC.equalsIgnoreCase("branco")) {
					acertos++;
				}
				if(respostaD.equalsIgnoreCase("preto")) {
					acertos++;
				}
				if(acertos == 4) {
					JOptionPane.showMessageDialog(null, "WOW, 4/4 corretas! Você acertou todas! Meus parabéns! Certamente temos um artista entre nós.");
					System.exit(0);
				}
				else {
					JOptionPane.showMessageDialog(null, "Você acertou " + acertos + " de 4. Ainda dá pra melhorar amigo, tente novamente mais tarde!");
					System.exit(0);
				}
			}
		});
		btnResposta.setForeground(Color.BLUE);
		btnResposta.setBounds(177, 227, 89, 23);
		frame.getContentPane().add(btnResposta);
	}
}
