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
 * HanoiSolver is the class used to rearrange the disks on the towers and
 * correctly move them from left to right.
 * 
 * @author ameer
 * @version Mar 24, 2025
 */
@SuppressWarnings("deprecation")
public class HanoiSolver
    extends java.util.Observable
{
    private Tower left;
    private Tower center;
    private int numDisks;
    private Tower right;

    // ----------------------------------------------------------
    /**
     * Create a new HanoiSolver object, remembers the number of disks and
     * initializes towers for the left, center, and right.
     * 
     * @param numDisks
     *            is the number of disks to solve
     */
    public HanoiSolver(int numDisks)
    {
        this.numDisks = numDisks;
        left = new Tower(Position.LEFT);
        center = new Tower(Position.CENTER);
        right = new Tower(Position.RIGHT);
    }


    // ----------------------------------------------------------
    /**
     * Returns the number of disks
     * 
     * @return number of disks
     */
    public int disks()
    {
        return numDisks;
    }


    // ----------------------------------------------------------
    /**
     * Returns the correct tower based on the position entered.
     * 
     * @param pos
     *            the position of the desired tower
     * @return the tower at entered position (center as default)
     */
    public Tower getTower(Position pos)
    {
        switch (pos)
        {
            case LEFT:
                return left;
            case RIGHT:
                return right;
            case CENTER:
                return center;
            default:
                return center;
        }
    }


    // ----------------------------------------------------------
    /**
     * Returns a String of each towers toString from left to right.
     * 
     * @return the String of the towers' toStrings
     */
    public String toString()
    {
        return left.toString() + center.toString() + right.toString();
    }


    // ----------------------------------------------------------
    /**
     * Calls the private solveTowers method to solve the towers.
     */
    public void solve()
    {
        solveTowers(numDisks, left, center, right);
    }


    // ----------------------------------------------------------
    /**
     * private method used to move a disk from the source tower to a destination
     * tower.
     * 
     * @param source
     *            the tower to move from
     * @param destination
     *            the tower to move to
     */
    private void move(Tower source, Tower destination)
    {
        destination.push(source.pop());
        setChanged();
        notifyObservers(destination.position());
    }


    // ----------------------------------------------------------
    /**
     * private method used to move all of the disks on to the right tower in the
     * correct order. A recursive method is used to move the disks back and
     * forth until the largest disk is eventually placed on the right. When
     * there is only one disk left, it is placed directly on the right.
     * 
     * @param currentDisks
     *            amount of disks left to rearrange
     * @param startPole
     *            pole that the disk is currently on
     * @param tempPole
     *            pole to temporarily move to
     * @param endPole
     *            pole to end on
     */
    private void solveTowers(
        int currentDisks,
        Tower startPole,
        Tower tempPole,
        Tower endPole)
    {
        if (currentDisks <= 1)
        {
            move(startPole, endPole);
        }
        else
        {
            solveTowers(currentDisks - 1, startPole, endPole, tempPole);
            move(startPole, endPole);
            solveTowers(currentDisks - 1, tempPole, startPole, endPole);
        }
    }
}
