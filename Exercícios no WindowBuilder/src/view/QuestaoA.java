package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class QuestaoA {

	private JFrame frame;
	private JTextField Resultado;
	private JTextField Digito;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					QuestaoA window = new QuestaoA();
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
	public QuestaoA() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JLabel lblNewLabel = new JLabel("Digite um número");
		
		Resultado = new JTextField();
		Resultado.setColumns(10);
		
		JButton btnPerfeito = new JButton("Perfeito");
		btnPerfeito.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        verificarNumeroPerfeito();
		    }

			private void verificarNumeroPerfeito() {
				String sDigito = Digito.getText();
			    try {
			        int numero = Integer.parseInt(sDigito);
			        if (numero > 0) {
			            int divisor = 0;
			            for (int i = 1; i <= numero / 2; i++) {
			                if (numero % i == 0) {
			                    divisor += i;
			                }
			            }
			            Resultado.setText(String.valueOf(divisor));
			            if (divisor == numero) {
			                JOptionPane.showMessageDialog(null, numero + " é perfeito");
			            } else {
			                JOptionPane.showMessageDialog(null, numero + " não é perfeito");
			            }
			        } else {
			            JOptionPane.showMessageDialog(null, "Digite um número positivo.");
			        }
			    } catch (NumberFormatException ex) {
			        JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, insira um número.");
			    }
			}
		});
                   
		JButton btnDSU = new JButton("DSU");
		btnDSU.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        calcularDSU();
		    }

			private void calcularDSU() {
				String sDigito = Digito.getText();
			    try {
			        int numero = Integer.parseInt(sDigito);
			        if (numero > 9 && numero < 100) {
			            String sDezena = sDigito.substring(0, 1);
			            String sUnidade = sDigito.substring(1);

			            int dezena = Integer.parseInt(sDezena);
			            int unidade = Integer.parseInt(sUnidade);
			            int soma = dezena + unidade;

			            Resultado.setText(sDezena + soma + sUnidade);

			            JOptionPane.showMessageDialog(null, "Número: " + numero);
			            JOptionPane.showMessageDialog(null, "Dígito da dezena: " + dezena);
			            JOptionPane.showMessageDialog(null, "Dígito da unidade: " + unidade);
			            JOptionPane.showMessageDialog(null, "Soma de dezena com unidade: " + soma);
			        } else {
			            JOptionPane.showMessageDialog(null, "O número deve ter dois dígitos.");
			        }
			    } catch (NumberFormatException ex) {
			        JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, insira um número.");
			    }
			}
		});
		
		
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Digito.setText("");
				Resultado.setText("");
			}
		});
		
		Digito = new JTextField();
		Digito.setColumns(10);
		
		JLabel lblResultado = new JLabel("Resultado");
		
		JLabel lblVerificao = new JLabel("Verificação");
		lblVerificao.setHorizontalAlignment(SwingConstants.CENTER);
		lblVerificao.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 11));
		
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
		
		GroupLayout groupLayout = new GroupLayout(frame.getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGap(27)
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addGroup(Alignment.TRAILING, groupLayout.createSequentialGroup()
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addComponent(btnPerfeito, GroupLayout.PREFERRED_SIZE, 109, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblResultado))
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
								.addGroup(groupLayout.createSequentialGroup()
									.addGap(14)
									.addComponent(btnDSU, GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE)
									.addGap(18)
									.addComponent(btnLimpar, GroupLayout.DEFAULT_SIZE, 137, Short.MAX_VALUE)
									.addGap(125))
								.addGroup(groupLayout.createSequentialGroup()
									.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING, false)
										.addComponent(Digito, Alignment.LEADING)
										.addComponent(Resultado, Alignment.LEADING, GroupLayout.PREFERRED_SIZE, 153, GroupLayout.PREFERRED_SIZE))
									.addContainerGap())))
						.addComponent(lblNewLabel)))
				.addGroup(Alignment.LEADING, groupLayout.createSequentialGroup()
					.addGap(183)
					.addComponent(lblVerificao, GroupLayout.PREFERRED_SIZE, 74, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(315, Short.MAX_VALUE))
				.addGroup(Alignment.LEADING, groupLayout.createSequentialGroup()
					.addGap(198)
					.addComponent(btnSair, GroupLayout.PREFERRED_SIZE, 61, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(313, Short.MAX_VALUE))
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblVerificao)
					.addGap(29)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblNewLabel)
						.addComponent(Digito, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblResultado)
						.addComponent(Resultado, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(17)
					.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnPerfeito)
						.addComponent(btnDSU)
						.addComponent(btnLimpar))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(btnSair)
					.addContainerGap(87, Short.MAX_VALUE))
		);
		frame.getContentPane().setLayout(groupLayout);
	}
}
