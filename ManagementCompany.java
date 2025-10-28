/*
 * Class: CMSC203
 * Instructor: Farnaz Eivazi
 * Description: Represents a Management Company 
 * Due: oct 27 2025
 * Platform/compiler: Java Eclipse
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 *
 * Print your Name here: Maryam Munshi
 */

public class ManagementCompany {

    // constants vars
    public static final int MAX_PROPERTY = 5;
    public static final int MGMT_WIDTH = 10;
    public static final int MGMT_DEPTH = 10;

    // instance vars
    private String name;
    private String taxID;
    private double mgmFeePer;

    private Property[] properties;
    private Plot plot;
    private int numberOfProperties;

    // constructors

    /**
     * Creates a managementcompany obj using empty strings
     * creates a default plot with maximum width and depth
     *  initializes the properties array
     */
    public ManagementCompany() {
        this.name = "";
        this.taxID = "";
        this.mgmFeePer = 0.0;
        this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
        this.properties = new Property[MAX_PROPERTY];
        this.numberOfProperties = 0;
    }

    /**
     * Creates a managementcompany object using  given values
     * creates a default plot with maximum width  depth
     *  initializes the properties array
     * 
     * @param name management company name
     * @param taxID tax identification
     * @param mgmFee management fee percentage
     */
    public ManagementCompany(String name, String taxID, double mgmFee) {
        this(name, taxID, mgmFee, 0, 0, MGMT_WIDTH, MGMT_DEPTH);
    }

    /**
     * Creates a managementcompany object using the given values
     * creates a plot using the given coordinates and size
     * and initializes the properties array
     * 
     * @param name management company name
     * @param taxID tax identification
     * @param mgmFee management fee percentage
     * @param x upper-left x of the plot
     * @param y upper-left y of the plot
     * @param width width of the plot
     * @param depth depth of the plot
     */
    public ManagementCompany(String name, String taxID, double mgmFee, int x, int y, int width, int depth) {
        this.name = name;
        this.taxID = taxID;
        this.mgmFeePer = mgmFee;
        this.plot = new Plot(x, y, width, depth);
        this.properties = new Property[MAX_PROPERTY];
        this.numberOfProperties = 0;
    }

    /**
     * deep Copy constructor
     * 
     * 
     * @param otherCompany ManagementCompany object to copy
     */
    public ManagementCompany(ManagementCompany otherCompany) {
        this(otherCompany.name, otherCompany.taxID, otherCompany.mgmFeePer,
             otherCompany.plot.getX(), otherCompany.plot.getY(),
             otherCompany.plot.getWidth(), otherCompany.plot.getDepth());

        this.numberOfProperties = otherCompany.numberOfProperties;
        for (int i = 0; i < MAX_PROPERTY; i++) {
            if (otherCompany.properties[i] != null) {
                this.properties[i] = new Property(otherCompany.properties[i]);
            }
        }
    }

    // getter mthods
    public String getName() { return name; }
    public String getTaxID() { return taxID; }
    public double getMgmFeePer() { return mgmFeePer; }
    public Plot getPlot() { return new Plot(plot); }
    public Property[] getProperties() { return properties; }
    public int getPropertiesCount() { return numberOfProperties; }

    // alll other methods

    /**
     * Adds a property by copying another Property object.
     * 
     * @param property Property to add
     * @return status code (-1 full, -2 null, -3 not encompassed, -4 overlaps, otherwise index)
     */
    public int addProperty(Property property) {
        if (isPropertiesFull()) return -1;
        if (property == null) return -2;
        if (!plot.encompasses(property.getPlot())) return -3;

        for (int i = 0; i < numberOfProperties; i++) {
            if (properties[i] != null && properties[i].getPlot().overlaps(property.getPlot()))
                return -4;
        }

        properties[numberOfProperties] = new Property(property);
        numberOfProperties++;
        return numberOfProperties - 1;
    }

    /**
     * Adds a property by parameter
     */
    public int addProperty(String name, String city, double rent, String owner) {
        Property p = new Property(name, city, rent, owner);
        return addProperty(p);
    }

    /**
     * Adds a property with plot data
     */
    public int addProperty(String name, String city, double rent, String owner,
                           int x, int y, int width, int depth) {
        Property p = new Property(name, city, rent, owner, x, y, width, depth);
        return addProperty(p);
    }

    /**
     * Checks if properties array is ful
     */
    public boolean isPropertiesFull() {
        return numberOfProperties >= MAX_PROPERTY;
    }

    /**
     * Checks if management fee is valid 
     */
    public boolean isMangementFeeValid() {
        return mgmFeePer >= 0 && mgmFeePer <= 100;
    }

    /**
     * Removes last property in array.
     */
    public void removeLastProperty() {
        if (numberOfProperties > 0) {
            properties[numberOfProperties - 1] = null;
            numberOfProperties--;
        }
    }

    /**
     * Returns total rent of  properties.
     */
    public double getTotalRent() {
        double total = 0.0;
        for (int i = 0; i < numberOfProperties; i++) {
            if (properties[i] != null)
                total += properties[i].getRentAmount();
        }
        return total;
    }

    /**
     * Returns property with highest rent
     */
    public Property getHighestRentProperty() {
        if (numberOfProperties == 0) return null;
        
        int index = getHighestRentPropertyIndex();
        return new Property(properties[index]);
    }
    /**
     * Private helper method:
     * Returns the index of the Property with the highest rent.
     */
    private int getHighestRentPropertyIndex() {
        int maxIndex = 0;
        for (int i = 1; i < numberOfProperties; i++) {
            if (properties[i] != null &&
                properties[i].getRentAmount() > properties[maxIndex].getRentAmount()) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    /**
     * Returns formatted company and property info string.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("List of the properties for ").append(name)
          .append(", taxID: ").append(taxID).append("\n");
        sb.append("______________________________________________________\n");

        for (int i = 0; i < numberOfProperties; i++) {
            if (properties[i] != null)
                sb.append(properties[i].toString()).append("\n");
        }

        sb.append("______________________________________________________\n\n");
        double totalFee = getTotalRent() * (mgmFeePer / 100);
        sb.append(" total management Fee: ").append(String.format("%.2f", totalFee)).append("\n");

        return sb.toString();
    }
}
