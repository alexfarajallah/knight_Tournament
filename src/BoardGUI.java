import javax.swing.*;
import java.awt.*;
/**
 * The BoardGUI class represents the graphical user interface for the Knight Tournament game.
 * It displays the game board and provides controls for players to select and move knights.
 */
public class BoardGUI extends JFrame {
    private final Board gameBoard;
    private final JButton[][] boardButtons;
    private int player;
    private int knight = -1;
    final private JPanel selectionPanel;
    /**
     * Constructs a BoardGUI object with the specified board size, initializing the GUI components
     * and setting up the game board.
     *
     * @param n the size of the board (e.g., 4 for a 4x4 board)
     */
    public BoardGUI(int n) {
        this.gameBoard = new Board(n);
        this.boardButtons = new JButton[n][n];
        this.player = 0;

        setTitle("Knight Tournament");
        setLayout(new BorderLayout());
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel boardPanel = new JPanel(new GridLayout(gameBoard.size(), gameBoard.size()));
        for (int i = 0; i < gameBoard.size(); i++) {
            for (int j = 0; j < gameBoard.size(); j++) {
                boardButtons[i][j] = new JButton();
                boardButtons[i][j].setFont(new Font("Arial", Font.BOLD, 20));
                boardButtons[i][j].setOpaque(true);
                boardButtons[i][j].setBackground(Color.GRAY);
                final int x = i, y = j;
                boardButtons[i][j].addActionListener(e -> Move(x, y));
                boardPanel.add(boardButtons[i][j]);
            }
        }
        add(boardPanel, BorderLayout.CENTER);
        selectionPanel = new JPanel();
        JLabel selectKnightLabel = new JLabel("Select Knight (0 or 1): ");
        JButton knight0Button = new JButton("Knight 0");
        knight0Button.addActionListener(e -> knight = 0);
        JButton knight1Button = new JButton("Knight 1");
        knight1Button.addActionListener(e -> knight = 1);
        selectionPanel.add(selectKnightLabel);
        selectionPanel.add(knight0Button);
        selectionPanel.add(knight1Button);
        add(selectionPanel, BorderLayout.SOUTH);
        update();
        setVisible(true);
    }
    /**
     * Handles the knight's move to the specified coordinates on the board.
     * Validates the move, updates the board, and checks for win conditions or a draw.
     *
     * @param x the target x-coordinate
     * @param y the target y-coordinate
     */
    public void Move(int x, int y)
    {
        if (knight == -1) {
            JOptionPane.showMessageDialog(this, "Please select a knight to move first.");
            return;
        }

        try {
            if (gameBoard.valid(player, knight, x, y)) {
                gameBoard.moveKnight(player, knight, x, y);
                update();

                if (gameBoard.checkWinCondition(player)) {
                    JOptionPane.showMessageDialog(this,
                            (player == 0 ? "White" : "Black") + " wins!");
                    reset();
                } else if (gameBoard.full()) {
                    JOptionPane.showMessageDialog(this, "Game ended in a draw!");
                    reset();
                }
                player = 1 - player;
                knight  = -1;
                JOptionPane.showMessageDialog(this, (player == 0 ? "White's" : "Black's") + " turn. Select a knight.");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid move. Try again.");
            }

        } catch (IndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(this, "Move out of bounds. Try again.");
        }
    }
    /**
     * Updates the GUI to reflect the current state of the board and knight positions.
     */
    public void update() {
        for (int i = 0; i < gameBoard.size(); i++) {
            for (int j = 0; j < gameBoard.size(); j++) {
                int value = gameBoard.tile(i, j);
                boardButtons[i][j].setText("");
                boardButtons[i][j].setBackground(value == 0 ? Color.GRAY : (value == 1 ? Color.WHITE : Color.BLACK));
            }
        }
        for (int k = 0; k < 2; k++) {
            Knight whiteKnight = gameBoard.whites()[k];
            Knight blackKnight = gameBoard.blacks()[k];
            boardButtons[whiteKnight.x()][whiteKnight.y()].setText("W" + k);
            boardButtons[blackKnight.x()][blackKnight.y()].setText("B" + k);
        }
    }
    /**
     * Resets the game by creating a new instance of the BoardGUI, effectively starting a new game.
     */
    public void reset() {
        setVisible(false);
        new BoardGUI(gameBoard.size());
    }
}