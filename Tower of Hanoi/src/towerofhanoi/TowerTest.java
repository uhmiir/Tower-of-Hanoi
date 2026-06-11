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
 * TowerTest is a test class to ensure the methods within the Tower class work
 * as intended and return the correct information and exceptions.
 * 
 * @author ameer
 * @version Mar 25, 2025
 */
public class TowerTest
    extends student.TestCase
{
    private Tower tow1;
    private Tower tow2;
    private Tower tow3;

    // ----------------------------------------------------------
    /**
     * setUp initializes the towers to serves as the left, right, and center
     * towers for testing.
     */
    public void setUp()
    {
        tow1 = new Tower(Position.LEFT);
        tow2 = new Tower(Position.RIGHT);
        tow3 = new Tower(Position.CENTER);
    }


    // ----------------------------------------------------------
    /**
     * testPosition tests that the position method returns the expected position
     * of the tower.
     */
    public void testPosition()
    {
        assertEquals(Position.LEFT, tow1.position());
        assertEquals(Position.RIGHT, tow2.position());
        assertEquals(Position.CENTER, tow3.position());
    }


    // ----------------------------------------------------------
    /**
     * testPush tests that the push method correctly adds a disk to the tower,
     * returning an IllegalStateException when the disk is null or if the disk
     * is larger than the largest disk atop the tower.
     */
    public void testPush()
    {
        Disk nullDisk = null;
        Exception exception = null;
        try
        {
            tow1.push(nullDisk);
        }
        catch (IllegalArgumentException e)
        {
            exception = e;
        }
        assertNotNull(exception);

        Disk disk = new Disk(5);
        Disk disk1 = new Disk(4);
        tow1.push(disk);
        assertEquals(disk, tow1.peek());
        tow1.push(disk1);
        assertEquals(disk1, tow1.peek());

        Exception exception2 = null;
        try
        {
            tow1.push(disk1);
        }
        catch (IllegalStateException e)
        {
            exception2 = e;
        }
        assertNotNull(exception2);

    }

}
