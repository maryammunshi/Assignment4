import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class ManagementCompanyTestStudent {
    private ManagementCompany mc;

    @Before
    public void setUp() throws Exception {
        mc = new ManagementCompany("Railey", "555555555", 24.5, 0, 0, 10, 10);
    }

    @After
    public void tearDown() throws Exception {
        mc = null;
    }

    @Test
    public void testBasics() {
        assertEquals("Railey", mc.getName());
        assertEquals("555555555", mc.getTaxID());
        assertTrue(mc.isMangementFeeValid());
        assertEquals(0, mc.getPropertiesCount());
        assertFalse(mc.isPropertiesFull());
        assertEquals("0,0,10,10", mc.getPlot().toString());
    }

    @Test
    public void testAddPropertyOverloadsAndCodes() {
        
        int idx0 = mc.addProperty("Almost Aspen", "Glendale", 4844.0, "Sammy Smith", 1, 1, 3, 3);
        assertEquals(0, idx0);

        
        int overlap = mc.addProperty("Overlapper", "X", 1000.0, "Y", 2, 2, 3, 3);
        assertEquals(-4, overlap);

        
        int out = mc.addProperty("OutOfBounds", "Edge", 2000.0, "Z", 9, 9, 5, 5);
        assertEquals(-3, out);

        
        assertEquals(-2, mc.addProperty((Property) null));

        
        assertEquals(1, mc.addProperty("Ambiance", "Lakewood", 4114.0, "Tammy Taylor", 5, 1, 2, 2));
        assertEquals(2, mc.addProperty(new Property("Bear Creek Lodge", "Peninsula", 4905.0, "Bubba", 1, 5, 2, 2)));
        assertEquals(3, mc.addProperty("Sunsational", "Beckman", 2613.0, "BillyBob", 4, 5, 2, 2));
        assertEquals(4, mc.addProperty("Mystic Cove", "Lakepointe", 5327.0, "Joey", 7, 6, 2, 2));

        assertTrue(mc.isPropertiesFull());
        assertEquals(5, mc.getPropertiesCount());

        
        assertEquals(-1, mc.addProperty("TooMany", "City", 999.0, "Owner", 0, 0, 1, 1));
    }

    @Test
    public void testTotalAndHighestAndRemove() {
        mc.addProperty("A", "C1", 2000.0, "O1", 0, 0, 2, 2);
        mc.addProperty("B", "C2", 3000.0, "O2", 2, 0, 2, 2);
        mc.addProperty("C", "C3", 1500.0, "O3", 4, 0, 2, 2);

        assertEquals(6500.0, mc.getTotalRent(), 0.0001);

        Property max = mc.getHighestRentProperty(); 
        assertNotNull(max);
        assertEquals("B", max.getPropertyName());
        assertEquals(3000.0, max.getRentAmount(), 0.0001);

       
        mc.removeLastProperty();
        assertEquals(2, mc.getPropertiesCount());
        assertEquals(5000.0, mc.getTotalRent(), 0.0001);
    }

    @Test
    public void testToStringHasFee() {
        mc.addProperty("A", "C1", 1000.0, "O1", 0, 0, 2, 2);
        String s = mc.toString();
        assertTrue(s.contains("List of the properties for"));
        assertTrue(s.contains("total management Fee:"));
        assertTrue(s.contains("245.00"));
    }
}
