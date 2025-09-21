import javax.swing.*;
/**
 * The main class for the Knight Tournament game. It prompts the user to select a board size and
 * initializes the game board based on the user's selection.
 */
public class Main {
    /**
     * The entry point of the Knight Tournament game. It displays a dialog box for the user
     * to select the board size, and then creates a game board with the selected size.
     *
     * @param args command-line arguments (not used in this application)
     */
    public static void main(String[] args) {
        String[] options = {"4x4" ,"6x6",  "8x8"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Select the board size:",
                "Knight Tournament",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );
        int boardSize;
        switch (choice) {
            case 1:
                boardSize= 6;
                break;
            case 2:
                boardSize =8;
                break;
            default:
                boardSize =4;
                break;
        }
        SwingUtilities.invokeLater(() -> new BoardGUI(boardSize));
    }
}
