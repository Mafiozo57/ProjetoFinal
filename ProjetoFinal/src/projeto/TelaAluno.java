package projeto;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Font;

public class TelaAluno extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField TFNome;
	private JTextField TFId;
	private JTable Tabela;
	private int linhaAlteracao = -1;
	private String checkbSelecionado;

	DefaultTableModel tab;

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
		setTitle("Tela de Cadastro");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 557, 416);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel LblNome = new JLabel("Nome");
		LblNome.setFont(new Font("Tahoma", Font.PLAIN, 12));
		LblNome.setBounds(10, 11, 101, 14);
		contentPane.add(LblNome);

		JLabel lblIdade = new JLabel("Data de nascimento");
		lblIdade.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblIdade.setBounds(10, 36, 109, 14);
		contentPane.add(lblIdade);

		TFNome = new JTextField();
		TFNome.setBounds(128, 10, 109, 17);
		contentPane.add(TFNome);
		TFNome.setColumns(10);

		TFId = new JTextField();
		TFId.setBounds(128, 35, 109, 17);
		contentPane.add(TFId);
		TFId.setColumns(10);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(46, 216, 466, 135);
		contentPane.add(scrollPane);

		Tabela = new JTable();

		Tabela.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				if (Tabela.getSelectedRow() != -1) {
					TFNome.setText(Tabela.getValueAt(Tabela.getSelectedRow(), 0).toString());
					TFId.setText(Tabela.getValueAt(Tabela.getSelectedRow(), 1).toString());

				} else {
					JOptionPane.showMessageDialog(null, "Selecione um produto", "Aten��o", JOptionPane.WARNING_MESSAGE);
				}
			}
		});

		Tabela.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "Nome", "DT Nascimento", "Turno", "Extras", "Escolaridade" }));
		scrollPane.setViewportView(Tabela);

		JLabel LDisciplinas = new JLabel("Atividades extras");
		LDisciplinas.setFont(new Font("Tahoma", Font.PLAIN, 12));
		LDisciplinas.setBounds(10, 146, 101, 14);
		contentPane.add(LDisciplinas);

		JCheckBox cbProgramacao = new JCheckBox("Teatro");
		cbProgramacao.setBounds(127, 143, 73, 23);
		contentPane.add(cbProgramacao);

		JCheckBox cbBancodeDados = new JCheckBox("Leitura");
		cbBancodeDados.setBounds(202, 143, 80, 23);
		contentPane.add(cbBancodeDados);

		JCheckBox cbDesign = new JCheckBox("RPG");
		cbDesign.setBounds(279, 143, 101, 23);
		contentPane.add(cbDesign);

		JLabel LTurno = new JLabel("Turno");
		LTurno.setFont(new Font("Tahoma", Font.PLAIN, 12));
		LTurno.setBounds(10, 106, 46, 14);
		contentPane.add(LTurno);

		ButtonGroup Botoes = new ButtonGroup();
		JRadioButton rbMatutino = new JRadioButton("Matutino");
		rbMatutino.setBounds(83, 102, 101, 23);
		contentPane.add(rbMatutino);

		JRadioButton rbVespertino = new JRadioButton("Vespertino");
		rbVespertino.setBounds(187, 102, 109, 23);
		contentPane.add(rbVespertino);

		JRadioButton rbNoturno = new JRadioButton("Noturno");
		rbNoturno.setBounds(317, 102, 89, 23);
		contentPane.add(rbNoturno);

		Botoes.add(rbVespertino);
		Botoes.add(rbMatutino);
		Botoes.add(rbNoturno);

		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Ensino Fundamental", "Ensino Médio"}));
		comboBox.setBounds(108, 64, 109, 19);
		contentPane.add(comboBox);

		JLabel lblEstadoCivil = new JLabel("Escolaridade");
		lblEstadoCivil.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblEstadoCivil.setBounds(10, 64, 89, 14);
		contentPane.add(lblEstadoCivil);

		JButton btInserir = new JButton("Inserir");
		btInserir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tab = (DefaultTableModel) Tabela.getModel();

				String radiobSelecionado;
				if (rbMatutino.isSelected()) {
					radiobSelecionado = rbMatutino.getText();
				} else if (rbVespertino.isSelected()) {
					radiobSelecionado = rbVespertino.getText();
				} else {
					radiobSelecionado = rbNoturno.getText();
				}

				if (cbProgramacao.isSelected()) {
					checkbSelecionado = cbProgramacao.getText();
				} else if (cbBancodeDados.isSelected()) {
					checkbSelecionado = cbBancodeDados.getText();
				} else {
					checkbSelecionado = cbDesign.getText();
				}

				Object[] camposTabela = { TFNome.getText(), TFId.getText(), radiobSelecionado, checkbSelecionado,
						comboBox.getSelectedItem() };

				tab.addRow(camposTabela);

				LimpaCampos();

			}
		});
		btInserir.setBounds(430, 26, 101, 36);
		contentPane.add(btInserir);

		JButton btAlterar = new JButton("Alterar");
		btAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (Tabela.getSelectedRow() != -1) {
					Tabela.setValueAt(TFNome.getText(), Tabela.getSelectedRow(), 0);
					Tabela.setValueAt(TFId.getText(), Tabela.getSelectedRow(), 1);
					Tabela.setValueAt(Botoes, Tabela.getSelectedRow(), 2);
					Tabela.setValueAt(checkbSelecionado, Tabela.getSelectedRow(), 3);
					Tabela.setValueAt(comboBox.getSelectedItem(), Tabela.getSelectedRow(), 4);
					if (cbProgramacao.isSelected()) {
						Tabela.setValueAt(cbProgramacao.getText(), Tabela.getSelectedRow(), 3);
					} else if (cbBancodeDados.isSelected()) {
						Tabela.setValueAt(cbBancodeDados.getText(), Tabela.getSelectedRow(), 3);
					} else if (cbDesign.isSelected()) {
						Tabela.setValueAt(cbDesign.getText(), Tabela.getSelectedRow(), 3);
					}

					if (rbVespertino.isSelected()) {
						Tabela.setValueAt(rbVespertino.getText(), Tabela.getSelectedRow(), 2);
					} else if (rbMatutino.isSelected()) {
						Tabela.setValueAt(rbMatutino.getText(), Tabela.getSelectedRow(), 2);
					} else {
						Tabela.setValueAt(rbNoturno.getText(), Tabela.getSelectedRow(), 2);
					}

				} else {
					JOptionPane.showMessageDialog(null, "Selecione um campo para alterar", "Aten��o",
							JOptionPane.WARNING_MESSAGE);
				}

				LimpaCampos();

			}
		});
		btAlterar.setBounds(430, 61, 101, 36);
		contentPane.add(btAlterar);

		JButton btExcluir = new JButton("Excluir");
		btExcluir.setBounds(430, 99, 101, 36);
		contentPane.add(btExcluir);
		btExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = Tabela.getSelectedRow();
				if (linhaSelecionada >= 0) {
					tab.removeRow(linhaSelecionada);
				} else {
					JOptionPane.showMessageDialog(null, "Selecione uma linha para excluir");
				}
				LimpaCampos();
			}
		});
	}

	private void LimpaCampos() {
		TFId.setText("");
		TFNome.setText("");

		TFNome.requestFocus();
	}
}