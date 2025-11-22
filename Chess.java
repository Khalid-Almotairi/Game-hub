package mainmenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Chess extends JFrame implements ActionListener {

    private JButton[][] boardSquares = new JButton[8][8];
    private JPanel boardPanel;
    private boolean isWhiteTurn = true;
    private JButton selectedButton = null;
    private String selectedPiece = null;

    public Chess() {
        setTitle("Chess Game");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        boardPanel = new JPanel(new GridLayout(8, 8));
        initializeBoard();
        add(boardPanel);

        setVisible(true);
    }

    private void initializeBoard() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JButton button = new JButton();  //رسم الالوان
                button.setBackground((row + col) % 2 == 0 ? Color.WHITE : Color.GRAY);
                button.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 32));
                button.addActionListener(this);
                boardSquares[row][col] = button;
                boardPanel.add(button);
            }
        }
        setupPieces();
    }

    private void setupPieces() { // رص القطع
        String[] blackPieces = {"♜", "♞", "♝", "♛", "♚", "♝", "♞", "♜"};
        String[] whitePieces = {"♖", "♘", "♗", "♕", "♔", "♗", "♘", "♖"};

        for (int i = 0; i < 8; i++) {
            boardSquares[0][i].setText(blackPieces[i]);
            boardSquares[1][i].setText("♟");
            boardSquares[6][i].setText("♙");
            boardSquares[7][i].setText(whitePieces[i]);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clickedButton = (JButton) e.getSource();// الزر الي فعل الامر

        if (selectedButton == null) {//النقره الخطأ
            if (!clickedButton.getText().equals("")) { // او الفاضيه
                if (isWhiteTurn && isBlackPiece(clickedButton.getText())) {
                    JOptionPane.showMessageDialog(this, "It's White's turn!");
                    return;
                }
                if (!isWhiteTurn && isWhitePiece(clickedButton.getText())) {
                    JOptionPane.showMessageDialog(this, "It's Black's turn!");
                    return;
                }
                selectedButton = clickedButton;// الازرار تبقى مكانها
                selectedPiece = clickedButton.getText();
            }
        } 
            else {//اخترت زر فعلا
              if (clickedButton == selectedButton) {// الغي الزر الي قبل
                selectedButton = null;
                return;
            }

            if (!isValidMove(selectedButton, clickedButton)) {
                JOptionPane.showMessageDialog(this, "Invalid Move!");
                selectedButton = null;
                return;
            }
                // شرط الفوز
            if (clickedButton.getText().equals("♔")) {
                JOptionPane.showMessageDialog(this, "Black wins!");
                dispose();
                return;
            } else if (clickedButton.getText().equals("♚")) {
                JOptionPane.showMessageDialog(this, "White wins!");
                dispose();
                return;
            }
            // نقل القطعه للمكان الجديد
            clickedButton.setText(selectedButton.getText());
            selectedButton.setText("");// احذف القديمة
            selectedButton = null;
            isWhiteTurn = !isWhiteTurn;// بدل الدور
        }
    }

    private boolean isWhitePiece(String piece) {
        return "♖♘♗♕♔♙".contains(piece);
    }

    private boolean isBlackPiece(String piece) {
        return "♜♞♝♛♚♟".contains(piece);
    }

    private boolean isValidMove(JButton from, JButton to) {
        String piece = from.getText();
        int fromRow = getButtonRow(from);// صف الزر الاول
        int fromCol = getButtonCol(from);// عامود الزر الاول
        int toRow = getButtonRow(to);// صف الزر الثاني 
        int toCol = getButtonCol(to);// عامود الزر الثاني

        if (!to.getText().equals("")) {
            if (isWhiteTurn && isWhitePiece(to.getText())) return false;
            if (!isWhiteTurn && isBlackPiece(to.getText())) return false;
        }

        int rowDiff = Math.abs(fromRow - toRow);
        int colDiff = Math.abs(fromCol - toCol);

        switch (piece) {
            case "♙":
                return (fromCol == toCol && to.getText().equals("") && fromRow - toRow == 1)
                        || (Math.abs(fromCol - toCol) == 1 && fromRow - toRow == 1 && !to.getText().equals(""));
            case "♟":
                return (fromCol == toCol && to.getText().equals("") && toRow - fromRow == 1)
                        || (Math.abs(fromCol - toCol) == 1 && toRow - fromRow == 1 && !to.getText().equals(""));
            case "♖":
            case "♜":
                return (fromRow == toRow || fromCol == toCol);
            case "♗":
            case "♝":
                return rowDiff == colDiff;
            case "♕":
            case "♛":
                return (fromRow == toRow || fromCol == toCol || rowDiff == colDiff);
            case "♔":
            case "♚":
                return rowDiff <= 1 && colDiff <= 1;
            case "♘":
            case "♞":
                return (rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2);
            default:
                return false;
        }
    }

    private int getButtonRow(JButton button) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (boardSquares[row][col] == button) {
                    return row;
                }
            }
        }
        return -1;
    }

    private int getButtonCol(JButton button) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (boardSquares[row][col] == button) {
                    return col;
                }
            }
        }
        return -1;
    }
}
