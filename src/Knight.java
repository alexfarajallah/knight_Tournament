/**
 * The Knight class represents a knight piece in the Knight Tournament game.
 * It stores the knight's color and position and provides methods for movement and validation.
 */
public class Knight {
    protected final int color;
    protected int x;
    protected int y;
    /**
     * Constructs a Knight object with a specified color and initial position.
     *
     * @param color the color of the knight (1 for white, 2 for black)
     * @param x the starting x-coordinate of the knight
     * @param y the starting y-coordinate of the knight
     */
    public Knight(int color, int x, int y) {
        this.x= x;
        this.y = y;
        this.color = color;
    }
    /**
     * Returns the color of the knight.
     *
     * @return the color of the knight (1 for white, 2 for black)
     */
    public int color()
    {
       return color;
    }
    /**
     * Returns the current x-coordinate of the knight.
     *
     * @return the current x-coordinate
     */
    public int x()
    {
        return x;
    }
    /**
     * Returns the current y-coordinate of the knight.
     *
     * @return the current y-coordinate
     */
    public int y()
    {
       return y;
    }
    /**
     * Checks if the knight can move to the specified coordinates based on knight's movement rules.
     *
     * @param x the target x-coordinate
     * @param y the target y-coordinate
     * @return true if the knight can legally move to the specified position; false otherwise
     */
    public boolean movable(int x, int y) {
        return  (Math.abs(this.x - x) == 1 && Math.abs(this.y - y) == 2) ||(Math.abs(this.x - x) == 2 && Math.abs(this.y - y) == 1);
    }
    /**
     * Moves the knight to the specified coordinates.
     *
     * @param x the new x-coordinate
     * @param y the new y-coordinate
     */
    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
