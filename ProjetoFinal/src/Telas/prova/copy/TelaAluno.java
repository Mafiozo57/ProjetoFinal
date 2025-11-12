package Telas.prova.copy;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JMenu;

public class TelaAluno extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldAluno;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaAluno frame = new TelaAluno();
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
	public TelaAluno() {
		setTitle("Aluno");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel nomeAluno = new JLabel("Nome do aluno:");
		nomeAluno.setFont(new Font("Tahoma", Font.PLAIN, 12));
		nomeAluno.setBounds(77, 83, 87, 14);
		contentPane.add(nomeAluno);
		
		textFieldAluno = new JTextField("Favor inserir seu nome");
		textFieldAluno.setBounds(174, 80, 162, 20);
		contentPane.add(textFieldAluno);
		textFieldAluno.setColumns(10);
		
		JButton btnNewButton = new JButton("OK");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(textFieldAluno.getText() != null) {
					JOptionPane.showMessageDialog(btnNewButton, textFieldAluno.getText());
				}else {
					JOptionPane.showMessageDialog(btnNewButton, textFieldAluno.getText());
				}
			}
		});
		btnNewButton.setBounds(148, 135, 89, 23);
		contentPane.add(btnNewButton);

	}
}
