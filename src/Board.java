/**
 * The Board class represents the game board for the Knight Tournament game.
 * It manages the board state, knights, and win conditions.
 */
public class Board {
    private final int[][] board;
    private final Knight[] white;
    private final Knight[] black;
    private final int n;
    /**
     * Constructs a Board object with the specified size.
     * Initializes the board and places knights in their starting positions.
     *
     * @param n the size of the board (e.g., 4 for a 4x4 board)
     */
    public Board(int n) {
        this.n = n;
        this.board = new int[n][n];
        this.white = new Knight[] {new Knight(1, 0, 0), new Knight(1, n - 1, n - 1)};
        this.black = new Knight[] {new Knight(2, n - 1, 0), new Knight(2, 0, n - 1)};
        board[0][0] = 1;
        board[n - 1][n - 1] = 1;
        board[0][n - 1] = 2;
        board[n - 1][0] = 2;
    }
    /**
     * Checks if the specified move is valid for the given knight.
     *
     * @param color the color of the knight (0 for white, 1 for black)
     * @param knightIndex the index of the knight to move
     * @param x the target x-coordinate
     * @param y the target y-coordinate
     * @return true if the move is valid; false otherwise
     */
    public boolean valid(int color, int knightIndex, int x, int y) {
        Knight knight = (color == 0) ? white[knightIndex] : black[knightIndex];
        return knight.movable(x, y);
    }
    /**
     * Moves the specified knight to the given coordinates on the board.
     *
     * @param color the color of the knight (0 for white, 1 for black)
     * @param knightIndex the index of the knight to move
     * @param x the target x-coordinate
     * @param y the target y-coordinate
     */
    public void moveKnight(int color, int knightIndex, int x, int y) {
        Knight knight = (color == 0) ? white[knightIndex] : black[knightIndex];
        knight.move(x, y);
        board[x][y] = knight.color();
    }
    /**
     * Checks if the specified color has met the win condition.
     *
     * @param color the color to check for a win (0 for white, 1 for black)
     * @return true if the specified color has won; false otherwise
     */
    public boolean checkWinCondition(int color)
    {
        return win(color + 1);
    }
    /**
     * Checks if there is a sequence of four tiles of the same color in a line.
     *
     * @param color the color to check for a winning sequence
     * @return true if a winning sequence is found; false otherwise
     */
    private boolean win(int color) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (direction(i, j, color, 1, 0) || direction(i, j, color, 0, 1) ||
                        direction(i, j, color, 1, 1) || direction(i, j, color, -1, 1)) {
                    return true;
                }
            }
        }
        return false;
    }
    /**
     * Checks a specific direction for a sequence of four tiles of the same color.
     *
     * @param x the starting x-coordinate
     * @param y the starting y-coordinate
     * @param color the color to check
     * @param x2 the x-direction to check in
     * @param y2 the y-direction to check in
     * @return true if a sequence of four is found; false otherwise
     */
    private boolean direction(int x, int y, int color, int x2, int y2) {
        int count = 0;
        for (int i = 0; i < 4; i++) {
            int nx = x + i * x2, ny = y + i * y2;
            if (nx >= 0 && nx < n && ny >= 0 && ny < n && board[nx][ny] == color) {
                count++;
            } else {
                break;
            }
        }
        return count == 4;
    }
    /**
     * Checks if the board is fully occupied.
     *
     * @return true if there are no empty tiles; false otherwise
     */
    public boolean full() {
        for (int[] row : board) {
            for (int cell : row) {
                if (cell == 0) return false;
            }
        }
        return true;
    }
    /**
     * Gets the tile value at the specified coordinates.
     *
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @return the value of the tile (0 if empty, or the color of the occupying knight)
     */
    public int tile(int x, int y)
    {
        return board[x][y];
    }
    /**
     * Gets the size of the board.
     *
     * @return the board size
     */
    public int size()
    {
        return n;
    }
    /**
     * Gets the array of white knights on the board.
     *
     * @return an array of white knights
     */
    public Knight[] whites()
    {
        return  white;
    }
    /**
     * Gets the array of black knights on the board.
     *
     * @return an array of black knights
     */
    public Knight[] blacks()
    {
        return black;
    }
}