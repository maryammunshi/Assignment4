import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PropertyTestStudent {

    private Property p1, p2, p3;

    @Before
    public void setUp() throws Exception {
        p1 = new Property("Aspen", "Glendale", 2500.0, "Sam Smith", 1, 2, 3, 4);
        p2 = new Property("Bear Creek", "Peninsula", 1800.0, "Bob Brown");
        p3 = new Property(p1); // copy construct
    }

    @After
    public void tearDown() throws Exception {
        p1 = p2 = p3 = null;
    }

    

    @Test
    public void testDefaultConstructor() {
        Property def = new Property();
        assertEquals("", def.getPropertyName());
        assertEquals("", def.getCity());
        assertEquals(0.0, def.getRentAmount(), 0.001);
        assertEquals("", def.getOwner());
        assertEquals("0,0,1,1", def.getPlot().toString());
    }

    @Test
    public void testParameterizedConstructor() {
        assertEquals("Aspen", p1.getPropertyName());
        assertEquals("Glendale", p1.getCity());
        assertEquals(2500.0, p1.getRentAmount(), 0.001);
        assertEquals("Sam Smith", p1.getOwner());
        assertEquals("1,2,3,4", p1.getPlot().toString());
    }

    @Test
    public void testCopyConstructor() {
        assertEquals(p1.getPropertyName(), p3.getPropertyName());
        assertEquals(p1.getCity(), p3.getCity());
        assertEquals(p1.getRentAmount(), p3.getRentAmount(), 0.001);
        assertEquals(p1.getOwner(), p3.getOwner());
        assertEquals(p1.getPlot().toString(), p3.getPlot().toString());
    }

    @Test
    public void testGetters() {
        
        assertEquals("Bear Creek", p2.getPropertyName());
        assertEquals("Peninsula", p2.getCity());
        assertEquals(1800.0, p2.getRentAmount(), 0.001);
        assertEquals("Bob Brown", p2.getOwner());
        assertEquals("0,0,1,1", p2.getPlot().toString());
    }

    @Test
    public void testToStringFormat() {
        assertEquals("Aspen,Glendale,Sam Smith,2500.0", p1.toString());
    }

    @Test
    public void testPlotDeepCopyIntegrity() {
        
        Plot temp = p1.getPlot();
        temp.setX(999);
        assertNotEquals(999, p1.getPlot().getX());
    }
}
