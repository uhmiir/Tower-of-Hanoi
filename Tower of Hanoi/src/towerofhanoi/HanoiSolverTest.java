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
 * HanoiSolverTest is a test class used to verify all of the methods in the
 * HanoiSolver class work correctly and return the correct information.
 * 
 * @author ameer
 * @version Mar 25, 2025
 */
public class HanoiSolverTest
    extends student.TestCase
{
    private HanoiSolver han;

    // ----------------------------------------------------------
    /**
     * The setUp method initializes the HanoiSolver variable used throughout the
     * rest of the test class.
     */
    public void setUp()
    {
        han = new HanoiSolver(10);
    }


    // ----------------------------------------------------------
    /**
     * testDisks tests that the disks method correctly returns the amount of
     * disks decided upon in the constructor.
     */
    public void testDisks()
    {
        assertEquals(10, han.disks());
    }


    // ----------------------------------------------------------
    /**
     * testGetTower tests that the getTower method returns a tower by proving
     * there is not a null return.
     */
    public void testGetTower()
    {
        assertNotNull(han.getTower(Position.LEFT));
        assertNotNull(han.getTower(Position.RIGHT));
        assertNotNull(han.getTower(Position.CENTER));
        assertNotNull(han.getTower(Position.DEFAULT));
    }


    // ----------------------------------------------------------
    /**
     * testToString tests that the toString method correctly orders and
     * recognizes the disks on each tower.
     */
    public void testToString()
    {
        Disk newDisk = new Disk(2);
        Disk newDisk2 = new Disk(6);
        Disk newDisk3 = new Disk(1);
        han.getTower(Position.LEFT).push(newDisk);
        han.getTower(Position.CENTER).push(newDisk2);
        han.getTower(Position.CENTER).push(newDisk3);
        assertEquals("[2][1, 6][]", han.toString());
    }


    // ----------------------------------------------------------
    /**
     * testSolve tests that the solve method correctly moves the disks all to
     * the right tower.
     */
    public void testSolve()
    {
        Tower left = han.getTower(Position.LEFT);
        for (int i = 10; i >= 1; i--)
        {
            left.push(new Disk(i));
        }
        assertEquals("[1, 2, 3, 4, 5, 6, 7, 8, 9, 10][][]", han.toString());
        han.solve();
        assertEquals("[][][1, 2, 3, 4, 5, 6, 7, 8, 9, 10]", han.toString());
    }

}
