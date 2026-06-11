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
 * Tower class is used to keep track of the disks on the towers, only allowing
 * smaller disks to be placed atop of current disks.
 * 
 * @author ameer
 * @version Mar 25, 2025
 */
public class Tower
    extends LinkedStack<Disk>
{
    private Position position;

    // ----------------------------------------------------------
    /**
     * Create a new Tower object and sets the position variable to the entered
     * position.
     * 
     * @param position
     *            referenced position
     */
    public Tower(Position position)
    {
        super();
        this.position = position;
    }


    // ----------------------------------------------------------
    /**
     * Returns the position of the tower.
     * 
     * @return tower position
     */
    public Position position()
    {
        return position;
    }


    @Override
    public void push(Disk disk)
    {
        if (disk == null)
        {
            throw new IllegalArgumentException();
        }

        if (isEmpty() || peek().compareTo(disk) > 0)
        {
            super.push(disk);
        }
        else
        {
            throw new IllegalStateException();
        }
    }
}
