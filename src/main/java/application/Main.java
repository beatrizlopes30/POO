package application;
import javax.swing.*;
public class Main extends JFrame {

    public Main() {
        // Configuração da janela principal
        setTitle("Cadastro - Sistema Acadêmico");
        setSize(320, 230);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(null);

        // Criando e posicionando os rótulos (Labels)
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 20, 80, 20);

        JLabel lblCurso = new JLabel("Curso:");
        lblCurso.setBounds(20, 45, 80, 20);

        JLabel lblMatricula = new JLabel("Matrícula:");
        lblMatricula.setBounds(20, 70, 80, 20);

        JLabel lblEmail = new JLabel("E-mail:");
        lblEmail.setBounds(20, 95, 80, 20);

        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(20, 120, 80, 20);

        // Criando e posicionando os campos de texto
        JTextField txtNome = new JTextField();
        txtNome.setBounds(100, 20, 180, 20);

        JTextField txtCurso = new JTextField();
        txtCurso.setBounds(100, 45, 180, 20);

        JTextField txtMatricula = new JTextField();
        txtMatricula.setBounds(100, 70, 180, 20);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(100, 95, 180, 20);

        JTextField txtTelefone = new JTextField();
        txtTelefone.setBounds(100, 120, 180, 20);

        // Criando e posicionando os botões
        JButton btnEnviar = new JButton("Enviar");
        btnEnviar.setBounds(100, 150, 80, 25);

        JButton btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(190, 150, 80, 25);

        // Adicionando componentes à janela
        add(lblNome);
        add(lblCurso);
        add(lblMatricula);
        add(lblEmail);
        add(lblTelefone);

        add(txtNome);
        add(txtCurso);
        add(txtMatricula);
        add(txtEmail);
        add(txtTelefone);

        add(btnEnviar);
        add(btnLimpar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Main().setVisible(true);
            }
        });
    }
}