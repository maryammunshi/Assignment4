/*
 * Class: CMSC203
 * Instructor: Farnaz Eivazi
 * Description: Represents a rectangular plot of land.
 * Due:Oct 27 2025
 * Platform/compiler: Eclipse java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * 
 * Print your Name here: Maryam Munshi
 */

public class Plot {

    // instance variabls
    private int x;      
    private int y;      
    private int width;  
    private int depth;  

    //constructors
    public Plot() {
        this(0, 0, 1, 1);
    }

    /**
     * Parameterized constructr
     * @param x X coordinate
     * @param y Y coordinate
     * @param width plot width
     * @param depth plot depth
     */
    public Plot(int x, int y, int width, int depth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.depth = depth;
    }

    /**
     * Copy constructor.
     * @param other another Plot to copy from
     */
    public Plot(Plot other) {
        this.x = other.x;
        this.y = other.y;
        this.width = other.width;
        this.depth = other.depth;
    }

    // get and setter method s
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public int getWidth() { return width; }
    public void setWidth(int width) { this.width = width; }

    public int getDepth() { return depth; }
    public void setDepth(int depth) { this.depth = depth; }

    // all methods 
    public boolean overlaps(Plot other) {
        if (other == null) return false;

        
        if (x + width <= other.x || other.x + other.width <= x)
            return false;

       
        if (y + depth <= other.y || other.y + other.depth <= y)
            return false;

        return true;
    }

    /**
     * 
     * 
     * @param other another Plot
     * @return true if this plot contains the other, false otherwise
     */
    public boolean encompasses(Plot other) {
        if (other == null) return false;

        boolean withinX = (x <= other.x) && (x + width >= other.x + other.width);
        boolean withinY = (y <= other.y) && (y + depth >= other.y + other.depth);
        return withinX && withinY;
    }

    /**
     * Returns the string representation of a plot.
     * Format: x,y,width,depth
     */
    @Override
    public String toString() {
        return x + "," + y + "," + width + "," + depth;
    }
}
