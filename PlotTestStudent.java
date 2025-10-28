import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PlotTestStudent {
    private Plot p1, p2, p3, p4;

    @Before
    public void setUp() throws Exception {
        p1 = new Plot(0, 0, 10, 10);
        p2 = new Plot(5, 5, 2, 2);
        p3 = new Plot(10, 10, 3, 3);
        p4 = new Plot(p2);
    }

    @After
    public void tearDown() throws Exception {
        p1 = p2 = p3 = p4 = null;
    }

    

    @Test
    public void testDefaultConstructor() {
        Plot def = new Plot();
        assertEquals(0, def.getX());
        assertEquals(0, def.getY());
        assertEquals(1, def.getWidth());
        assertEquals(1, def.getDepth());
    }

    @Test
    public void testParameterizedConstructor() {
        assertEquals(0, p1.getX());
        assertEquals(0, p1.getY());
        assertEquals(10, p1.getWidth());
        assertEquals(10, p1.getDepth());
    }

    @Test
    public void testCopyConstructor() {
        assertEquals(p2.getX(), p4.getX());
        assertEquals(p2.getY(), p4.getY());
        assertEquals(p2.getWidth(), p4.getWidth());
        assertEquals(p2.getDepth(), p4.getDepth());
    }

    @Test
    public void testSettersAndGetters() {
        p2.setX(1);
        p2.setY(2);
        p2.setWidth(3);
        p2.setDepth(4);
        assertEquals(1, p2.getX());
        assertEquals(2, p2.getY());
        assertEquals(3, p2.getWidth());
        assertEquals(4, p2.getDepth());
    }

    @Test
    public void testOverlapsTrue() {
        Plot overlap = new Plot(8, 8, 5, 5);
        assertTrue(p1.overlaps(overlap));
    }

    @Test
    public void testOverlapsFalseTouchingEdge() {
        assertFalse(p1.overlaps(p3)); 
    }

    @Test
    public void testEncompasses() {
        assertTrue(p1.encompasses(p2));
        assertFalse(p2.encompasses(p1));
    }

    @Test
    public void testToStringFormat() {
        assertEquals("0,0,10,10", p1.toString());
    }
}
