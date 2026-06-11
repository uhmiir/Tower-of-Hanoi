// Virginia Tech Honor Code Pledge:
//
// Project 3 Spring 2025
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I
// accept the actions of those who do.
// -- Ameer Aijaz (ameera11)

package towerofhanoi;

import cs2.Shape;
import student.TestableRandom;
import java.awt.Color;

// -------------------------------------------------------------------------
/**
 * Creates a Disk for placement on the tower as an extension of the Shape class
 * with a randomized color user entered width.
 * 
 * @author ameer
 * @version Mar 24, 2025
 */
public class Disk
    extends Shape
    implements Comparable<Disk>
{
    // ----------------------------------------------------------
    /**
     * Creates a new Disk object through a shape with an inserted width and
     * randomized color.
     * 
     * @param width
     *            inserted width of the disk
     */
    public Disk(int width)
    {
        super(0, 0, width, PuzzleWindow.DISK_HEIGHT);
        TestableRandom randy = new TestableRandom();
        this.setBackgroundColor(
            new Color(
                randy.nextInt(256),
                randy.nextInt(256),
                randy.nextInt(256)));
    }


    // ----------------------------------------------------------
    /**
     * Compares two disks. Returns a positive or negative 1 if the compared disk
     * is greater than or less than the comparison disk respectively and a zero
     * otherwise. Throws an IllegalArgumentException if comparison disk is null.
     * 
     * @param otherDisk
     *            is the comparison disk
     * @return the numerical result of the comparison
     */
    public int compareTo(Disk otherDisk)
    {
        if (otherDisk == null)
        {
            throw new IllegalArgumentException();
        }
        if (this.getWidth() > otherDisk.getWidth())
        {
            return 1;
        }
        else if (this.getWidth() < otherDisk.getWidth())
        {
            return -1;
        }
        return 0;
    }


    // ----------------------------------------------------------
    /**
     * Returns a true or false depending on whether two disks have the same
     * width. If the comparison object is null or if it is not of the disk
     * class, false is returned.
     * 
     * @param obj
     *            is the object for comparison
     * @return the true or false result of the comparison
     */
    public boolean equals(Object obj)
    {
        if (obj == null)
        {
            return false;
        }
        if (!this.getClass().equals(obj.getClass()))
        {
            return false;
        }
        return (this.getWidth() == ((Shape)obj).getWidth());
    }


    // ----------------------------------------------------------
    /**
     * Returns a String of the disk width.
     * 
     * @return the String containing the disk width
     */
    public String toString()
    {
        String ret = "";
        ret += this.getWidth();
        return ret;
    }

}
