package mainmenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenu extends JFrame implements ActionListener {

    private JButton ticTacToeButton;
    private JButton chessButton;
    private JButton memoryGameButton;
    private JPanel buttonPanel;

    public MainMenu() {
        // Title and Settings
        setTitle("Game Hub - Main Menu");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create Background using JLabel
        JLabel background = new JLabel();
        try {
            ImageIcon imageIcon = new ImageIcon(getClass().getResource("/images/Menu_background.png"));
            Image image = imageIcon.getImage().getScaledInstance(600, 400, Image.SCALE_SMOOTH);// تعديل الصورة
            background.setIcon(new ImageIcon(image));
        } catch (Exception e) {
            System.out.println("Background image not found");
        }
        background.setLayout(new BorderLayout());
        setContentPane(background);

        // Create Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Power");// ايقونة الاغلاق
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));// ايقاف البرنامج
        fileMenu.add(exitItem);    // اختصار الامر

        JMenu helpMenu = new JMenu("Help");//ايقونة المساعدة
        JMenuItem aboutItem = new JMenuItem("About");// الزر الي داخل
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this, "Game Hub v1.0 - Created by [Group 9]"));
        helpMenu.add(aboutItem);    // اختصار الامر

        menuBar.add(fileMenu);//اضافة الازرار 
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
        
        // Buttons
        ticTacToeButton = createTransparentButton("Play Tic-Tac-Toe");// شفافية الازرار
        chessButton = createTransparentButton("Play Chess");
        memoryGameButton = createTransparentButton("Play Memory Game");

        // Fill The Panel with buttons
        buttonPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        buttonPanel.setOpaque(false); // شفافية اللوح
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 150, 50, 150));// حدود الازرار
        buttonPanel.add(ticTacToeButton);
        buttonPanel.add(chessButton);
        buttonPanel.add(memoryGameButton);

        background.add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private JButton createTransparentButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setForeground(Color.WHITE);
        button.addActionListener(this);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == ticTacToeButton) {
            new TicTacToe();
        } else if (e.getSource() == chessButton) {
            new Chess();
        } else if (e.getSource() == memoryGameButton) {
            new MemoryGame();
        }
    }

    public static void main(String[] args) {
        new MainMenu();
        
    }
}
