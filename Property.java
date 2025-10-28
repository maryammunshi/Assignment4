/*
 * Class: CMSC203
 * Instructor: Farnaz Eivazi
 * Description: Represents a property 
 * Due: Oct 27 2025
 * Platform/compiler: Eclipse java
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 *
 * Print your Name here: Maryam Munshi
 */

public class Property {

    // instance vars
    private String propertyName;
    private String city;
    private double rentAmount;
    private String owner;
    private Plot plot;

    // constructors

    /**
     * Default constructor
     * Initializes empty strings and  default plot 
     */
    public Property() {
        this("", "", 0.0, "", 0, 0, 1, 1);
    }

    /**
     * Constructor with basic property info
     * @param propertyName property name
     * @param city city where located
     * @param rentAmount rent amount
     * @param owner owner’s name
     */
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this(propertyName, city, rentAmount, owner, 0, 0, 1, 1);
    }

    /**
     * Constructor with full property data
     * @param propertyName property name
     * @param city city where located
     * @param rentAmount rent amount
     * @param owner owner’s name
     * @param x plot x coordinate
     * @param y plot y coordinate
     * @param width plot width
     * @param depth plot depth
     */
    public Property(String propertyName, String city, double rentAmount, String owner,
                    int x, int y, int width, int depth) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
        this.plot = new Plot(x, y, width, depth);
    }

    /**
     * Copy construct
     * @param other another Property to copy
     */
    public Property(Property other) {
        this(other.propertyName, other.city, other.rentAmount, other.owner,
             other.plot.getX(), other.plot.getY(),
             other.plot.getWidth(), other.plot.getDepth());
    }

    // getters 
    public String getPropertyName() { return propertyName; }
    
    public String getCity() { return city; }
   
    public double getRentAmount() { return rentAmount; }
    
    public String getOwner() { return owner; }
   
    public Plot getPlot() { return new Plot(plot); }

    
    // to string method
    @Override
    public String toString() {
        return propertyName + "," + city + "," + owner + "," + rentAmount;
    }
}
