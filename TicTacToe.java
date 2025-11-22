package mainmenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe extends JFrame implements ActionListener {

    private JButton[] buttons = new JButton[9];
    private boolean playerXTurn = true; // X starts first

    public TicTacToe() {
        setTitle("Tic-Tac-Toe Game");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].setBackground(Color.BLACK);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setBorder(BorderFactory.createLineBorder(Color.GRAY));
            buttons[i].setOpaque(true);
            buttons[i].addActionListener(this);
            add(buttons[i]);
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clickedButton = (JButton) e.getSource();// الزر الي فعل الامر
           // تأكد ان الزر فاضي
        if (!clickedButton.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "Invalid Move! Try another cell.");
            return;
        }

        if (playerXTurn) {
            clickedButton.setText("X");
            clickedButton.setForeground(Color.RED);  

        } else {
            clickedButton.setText("O");
            clickedButton.setForeground(Color.BLUE);  

        }

        if (checkForWin()) {
            JOptionPane.showMessageDialog(this, "Player " + (playerXTurn ? "X" : "O") + " Wins!");
            resetGame();
        } else if (isBoardFull()) {
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            resetGame();
        } else {
            playerXTurn = !playerXTurn;
        }
    }

    private boolean checkForWin() {
        int[][] winConditions = {
            {0, 1, 2},
            {3, 4, 5},
            {6, 7, 8},
            {0, 3, 6},
            {1, 4, 7},
            {2, 5, 8},
            {0, 4, 8},
            {2, 4, 6}
        };
            //for-each Loop
        for (int[] condition : winConditions) {
            if (buttons[condition[0]].getText().equals(buttons[condition[1]].getText()) &&
                buttons[condition[1]].getText().equals(buttons[condition[2]].getText()) &&
                !buttons[condition[0]].getText().equals("")) {
                return true;
            }
        }
        return false;
    }

    private boolean isBoardFull() {
        for (JButton button : buttons) {
            if (button.getText().equals("")) {
                return false;
            }
        }
        return true;
    }

    private void resetGame() {
        for (JButton button : buttons) {
            button.setText("");
            button.setBackground(Color.BLACK); // إعادة تعيين الخلفية السوداء
        }
        playerXTurn = true;
    }
}
