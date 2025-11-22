package mainmenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.ArrayList;
import java.io.*;

public class MemoryGame extends JFrame implements ActionListener {

    private JButton[] buttons = new JButton[16];
    private String[] icons = new String[16];
    private JButton firstSelected = null;
    private JButton secondSelected = null;
    private int matchesFound = 0;
    private int movesCount = 0;
    private JLabel movesLabel;
    private boolean isProcessing = false;
    private String playerName = "";  // اسم اللاعب

    public MemoryGame() {
        setTitle("Memory Game");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        boardPanel.setBackground(Color.BLACK);

        movesLabel = new JLabel("Moves: 0", SwingConstants.CENTER);
        movesLabel.setFont(new Font("Arial", Font.BOLD, 18));
        movesLabel.setForeground(Color.WHITE);
        add(movesLabel, BorderLayout.NORTH);

        // نافذة لإدخال اسم اللاعب
        JTextField nameField = new JTextField(20);
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter your name: "));
        inputPanel.add(nameField);
        int option = JOptionPane.showConfirmDialog(this, inputPanel, "Player Name", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            playerName = nameField.getText();
        }

        initializeIcons();

        for (int i = 0; i < 16; i++) {
            buttons[i] = new JButton();
            buttons[i].setFont(new Font("Arial", Font.BOLD, 24));
            buttons[i].setBackground(Color.BLACK);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setBorder(BorderFactory.createLineBorder(Color.GRAY));
            buttons[i].setOpaque(true);
            buttons[i].addActionListener(this);
            boardPanel.add(buttons[i]);
        }

        add(boardPanel, BorderLayout.CENTER);
        getContentPane().setBackground(Color.BLACK);
        setVisible(true);
    }

    private void initializeIcons() {
        ArrayList<String> tempIcons = new ArrayList<>();
        for (char c = 'A'; c <= 'H'; c++) {
            tempIcons.add(String.valueOf(c));
            tempIcons.add(String.valueOf(c));
        }
        Collections.shuffle(tempIcons);

        for (int i = 0; i < 16; i++) {
            icons[i] = tempIcons.get(i);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isProcessing) return; // تجاهل النقر أثناء المعالجة

        JButton clicked = (JButton) e.getSource();

        if (!clicked.getText().isEmpty()) return;  // منع النقر على زر مكشوف بالفعل

        int index = findButtonIndex(clicked);
        clicked.setText(icons[index]);
        clicked.setEnabled(false);

        if (firstSelected == null) {
            firstSelected = clicked;
        } else {
            secondSelected = clicked;
            movesCount++;
            movesLabel.setText("Moves: " + movesCount);
            isProcessing = true;

            Timer timer = new Timer(1000, event -> {
                checkMatch();
                isProcessing = false;
            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    private void checkMatch() {
    if (secondSelected == null) return;

    if (firstSelected.getText().equals(secondSelected.getText())) {
        matchesFound++;
        if (matchesFound == 8) {
            JOptionPane.showMessageDialog(this, "Congratulations! You won in " + movesCount + " moves!");
            saveResultToFile(true);  // تمرير true تعني فوز
            resetGame();
            return;  // عشان ما يكمل ينفذ شرط الخسارة تحت
        }
    } else {
        firstSelected.setText("");
        secondSelected.setText("");
        firstSelected.setEnabled(true);
        secondSelected.setEnabled(true);
    }

    //  شرط الخسارة 
    if (movesCount >= 30 && matchesFound < 8) {
        JOptionPane.showMessageDialog(this, "Game Over! You exceeded the move limit!");
        saveResultToFile(false);  // تمرير false تعني خسارة
        resetGame();
    }

    firstSelected = null;
    secondSelected = null;
}


    private int findButtonIndex(JButton button) {
        for (int i = 0; i < buttons.length; i++) {
            if (buttons[i] == button) {
                return i;
            }
        }
        return -1;
    }

    private void resetGame() {
        matchesFound = 0;
        movesCount = 0;
        movesLabel.setText("Moves: 0");
        initializeIcons();
        for (JButton button : buttons) {
            button.setText("");
            button.setEnabled(true);
        }
        firstSelected = null;
        secondSelected = null;
        isProcessing = false;
    }

    private void saveResultToFile(boolean isWinner) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("memory_game_results.txt", true))) {
        String cleanName = playerName.replaceAll("[^\\x20-\\x7e]", "");

        String movesText = Integer.toString(movesCount);
        String resultText = isWinner ? "Win" : "Loss";

        writer.write(cleanName + "," + movesText + "," + resultText);
        writer.newLine();
    } catch (IOException e) {
        e.printStackTrace();
    }
  }

}
