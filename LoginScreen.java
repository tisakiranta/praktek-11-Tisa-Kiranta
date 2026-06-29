import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginScreen {

    public static void main(String[] args) {

        // Membuat Frame
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel dengan GridLayout (3 baris, 2 kolom)
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        // Komponen
        JLabel lblUser = new JLabel("Username:");
        JTextField txtUser = new JTextField();

        JLabel lblPass = new JLabel("Password:");
        JTextField txtPass = new JTextField();

        JLabel kosong = new JLabel(""); // label kosong
        JButton btnLogin = new JButton("Login");

        // Tambahkan komponen ke panel
        panel.add(lblUser);
        panel.add(txtUser);
        panel.add(lblPass);
        panel.add(txtPass);
        panel.add(kosong);
        panel.add(btnLogin);

        // Event Listener (Lambda Expression)
        btnLogin.addActionListener((ActionEvent e) -> {

            String username = txtUser.getText();
            String password = txtPass.getText();

            if (username.equals("tisa") && password.equals("2409")) {
                JOptionPane.showMessageDialog(frame,
                        "Login Berhasil! Selamat Datang!");
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Login Gagal! Periksa kembali data Anda!");
            }

        });

        // Tampilkan frame
        frame.add(panel);
        frame.setVisible(true);
    }
}