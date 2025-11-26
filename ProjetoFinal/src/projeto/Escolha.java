package projeto;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Escolha extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Escolha frame = new Escolha();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Escolha() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		TelaAluno telaAluno = new TelaAluno();
		Notas notas = new Notas();

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Seja bem vindo");
		lblNewLabel.setBounds(151, 41, 161, 30);
		lblNewLabel.setFont(new Font("Sylfaen", Font.BOLD | Font.ITALIC, 22));
		contentPane.add(lblNewLabel);
		
		JButton BTCadastro = new JButton("Cadastrar Aluno");
		BTCadastro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				telaAluno.setVisible(true);
			}
		});
		BTCadastro.setBounds(168, 109, 111, 30);
		contentPane.add(BTCadastro);
		
		JButton BTLancarNotas = new JButton("Lançar Notas");
		BTLancarNotas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				notas.setVisible(true);
			}
		});
		BTLancarNotas.setBounds(168, 161, 111, 30);
		contentPane.add(BTLancarNotas);
	}
}
