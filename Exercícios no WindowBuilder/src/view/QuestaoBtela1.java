package view;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class QuestaoBtela1 {

	private JFrame frame;
	private JTextField usuario;
	private JTextField senha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					QuestaoBtela1 window = new QuestaoBtela1();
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
	public QuestaoBtela1() {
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
		
		usuario = new JTextField();
		usuario.setBounds(168, 60, 86, 20);
		frame.getContentPane().add(usuario);
		usuario.setColumns(10);
		
		senha = new JTextField();
		senha.setBounds(168, 110, 86, 20);
		frame.getContentPane().add(senha);
		senha.setColumns(10);
		
		JButton btnConfirmar = new JButton("Confirmar");
		btnConfirmar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sUsuario = usuario.getText();
				String sSenha = senha.getText();
				if(sUsuario.equals("admin") && sSenha.equals("123456")) {
					JOptionPane.showMessageDialog(null, "Seja bem vindo, admin!");
					frame.dispose();
					QuestaoBtela2();
				}
				else {
					JOptionPane.showMessageDialog(null, "Os dados de usuário ou senha estão incorretos. Tente novamente.");
				}
			}

			private void QuestaoBtela2() {
				QuestaoBtela2 window2 = new QuestaoBtela2();
				window2.frame.setVisible(true);
			}
		});
		btnConfirmar.setBounds(165, 159, 89, 23);
		frame.getContentPane().add(btnConfirmar);
		
		JLabel lblNewLabel = new JLabel("Usuário:");
		lblNewLabel.setBounds(112, 63, 46, 14);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Senha:");
		lblNewLabel_1.setBounds(112, 113, 46, 14);
		frame.getContentPane().add(lblNewLabel_1);
	}
}
