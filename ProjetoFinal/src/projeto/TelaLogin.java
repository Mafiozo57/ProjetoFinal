package projeto;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField TFUsuario;
	private JPasswordField PFSenha;
	
	Usuario usuario = new Usuario(getWarningString(), getName());
	private String user = usuario.getEmail();
	private String senha = usuario.getSenha();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaLogin frame = new TelaLogin();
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
	public TelaLogin() {
		setTitle("Login");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		Escolha escolha = new Escolha();

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel LBUuario = new JLabel("Usuário");
		LBUuario.setBounds(91, 54, 46, 14);
		contentPane.add(LBUuario);
		
		TFUsuario = new JTextField();
		TFUsuario.setBounds(134, 51, 129, 20);
		contentPane.add(TFUsuario);
		TFUsuario.setColumns(10);
		
		JLabel LBSenha = new JLabel("Senha");
		LBSenha.setBounds(91, 98, 46, 14);
		contentPane.add(LBSenha);
		
		PFSenha = new JPasswordField();
		PFSenha.setBounds(134, 95, 129, 20);
		contentPane.add(PFSenha);
		
		JButton BTEntrar = new JButton("Entrar");
		BTEntrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 String email = TFUsuario.getText();    
		            String Senha = PFSenha.getText().toString();
		            if(email.equals(user) && Senha.equals(senha)) {
		                JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");
		                escolha.setVisible(true);
		            } else {
		            	JOptionPane.showMessageDialog(null, "Credenciais inválidas");		            }
			}
		});
		BTEntrar.setBounds(157, 171, 89, 23);
		contentPane.add(BTEntrar);
	}
}
