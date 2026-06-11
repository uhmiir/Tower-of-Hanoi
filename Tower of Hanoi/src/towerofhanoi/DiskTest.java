// Virginia Tech Honor Code Pledge:
//
// Project 3 Spring 2025
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I
// accept the actions of those who do.
// -- Ameer Aijaz (ameera11)

package towerofhanoi;

// -------------------------------------------------------------------------
/**
 * DiskTest tests the Disk class methods, ensuring they work as intended through
 * expected and actual outcomes with created variables.
 * 
 * @author ameer
 * @version Mar 25, 2025
 */
public class DiskTest
    extends student.TestCase
{
    private Disk disk1;
    private Disk disk2;
    private Disk disk3;

    // ----------------------------------------------------------
    /**
     * setUp initializes the Disk variables used for testing throughout the
     * class.
     */
    public void setUp()
    {
        disk1 = new Disk(10);
        disk2 = new Disk(10);
        disk3 = new Disk(20);
    }


    // ----------------------------------------------------------
    /**
     * testCompareTo ensures the compareTo method works correctly, returning
     * positive and negative numbers when needed and exceptions when expected.
     */
    public void testCompareTo()
    {
        Disk nullDisk = null;
        Exception exception = null;
        try
        {
            disk1.compareTo(nullDisk);
        }
        catch (IllegalArgumentException e)
        {
            exception = e;
        }
        assertNotNull(exception);
        assertEquals(-1, disk1.compareTo(disk3));
        assertEquals(1, disk3.compareTo(disk1));
        assertEquals(0, disk1.compareTo(disk2));
    }


    // ----------------------------------------------------------
    /**
     * testEquals ensures the Disk equals method works as intended, returning
     * true only if the widths align. This also tests that false is returned
     * when a non-disk object is used.
     */
    @SuppressWarnings("unlikely-arg-type")
    public void testEquals()
    {
        assertTrue(disk1.equals(disk2));
        assertFalse(disk1.equals(disk3));
        assertFalse(disk1.equals(null));
        assertFalse(disk1.equals("this not a disk"));
    }


    // ----------------------------------------------------------
    /**
     * testToString ensures that the Disk toString method returns the correct
     * String in the form of its width.
     */
    public void testToString()
    {
        assertEquals("10", disk1.toString());
        assertEquals("20", disk3.toString());
    }
}
