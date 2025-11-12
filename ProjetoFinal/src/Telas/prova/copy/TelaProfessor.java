package Telas.prova.copy;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;

import javax.swing.ButtonGroup;
import javax.swing.GroupLayout.Group;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaProfessor extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaProfessor frame = new TelaProfessor();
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
	public TelaProfessor() {
		setTitle("Professor");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Disciplinas selecionadas:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel.setBounds(10, 86, 132, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Leciona para o ensino superior?");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblNewLabel_1.setBounds(10, 141, 186, 14);
		contentPane.add(lblNewLabel_1);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Banco de dados");
		chckbxNewCheckBox.setBounds(148, 82, 109, 23);
		contentPane.add(chckbxNewCheckBox);
		
		JCheckBox chckbxNewCheckBox_1 = new JCheckBox("Programação");
		chckbxNewCheckBox_1.setBounds(259, 82, 97, 23);
		contentPane.add(chckbxNewCheckBox_1);
		
		JCheckBox chckbxNewCheckBox_2 = new JCheckBox("Redes");
		chckbxNewCheckBox_2.setBounds(358, 82, 70, 23);
		contentPane.add(chckbxNewCheckBox_2);
		
		ButtonGroup grupo = new ButtonGroup();
		JRadioButton rdbSim = new JRadioButton("Sim");
		rdbSim.setBounds(202, 138, 70, 23);
		contentPane.add(rdbSim);
		
		JRadioButton rdbNão = new JRadioButton("Não");
		rdbNão.setBounds(274, 138, 57, 23);
		contentPane.add(rdbNão);
		
		JButton btnNewButton = new JButton("OK");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(rdbNão.isSelected()) {
					JOptionPane.showMessageDialog(null, "Não Leciona para o ensino superior.");
				}else {
					JOptionPane.showMessageDialog(null, "Leciona para o ensino superior.");
				}
			}
		});
		btnNewButton.setBounds(154, 195, 89, 23);
		contentPane.add(btnNewButton);
		
		grupo.add(rdbSim);
		grupo.add(rdbNão);
		
		
		

	}
}
