// Virginia Tech Honor Code Pledge:
//
// Project 3 Spring 2025
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I
// accept the actions of those who do.
// -- Ameer Aijaz (ameera11)

package towerofhanoi;

import java.util.EmptyStackException;

// -------------------------------------------------------------------------
/**
 * LinkedStackTest is a test class for the LinkedStack methods, ensuring they
 * all work as intended and return the correct data and exceptions when
 * necessary.
 * 
 * @author ameer
 * @version Mar 25, 2025
 */
public class LinkedStackTest
    extends student.TestCase
{
    private LinkedStack<String> stack1;

    // ----------------------------------------------------------
    /**
     * Initializes the LinkedStack variable to be used throughout test class.
     */
    public void setUp()
    {
        stack1 = new LinkedStack<>();
    }


    // ----------------------------------------------------------
    /**
     * testClear tests that the clear method correctly reduces the size to zero
     * and erases all contents.
     */
    public void testClear()
    {
        stack1.push("hi");
        stack1.push("you");
        assertFalse(stack1.isEmpty());
        stack1.clear();
        assertEquals(0, stack1.size());
    }


    // ----------------------------------------------------------
    /**
     * testIsEmpty tests that the isEmpty method returns true or false depending
     * on whether the LinkedStack is empty or not.
     */
    public void testIsEmpty()
    {
        assertTrue(stack1.isEmpty());
        stack1.push("yah");
        assertFalse(stack1.isEmpty());
    }


    // ----------------------------------------------------------
    /**
     * testPeek tests that the peek method returns the correct data.
     */
    public void testPeek()
    {
        stack1.push("hi");
        assertEquals("hi", stack1.peek());
        stack1.push("u");
        assertEquals("u", stack1.peek());

    }


    // ----------------------------------------------------------
    /**
     * testPeekException tests that the peek method throws an
     * EmptyStackException when necessary.
     */
    public void testPeekException()
    {
        assertTrue(stack1.isEmpty());
        Exception exception = null;
        try
        {
            stack1.peek();
        }
        catch (EmptyStackException e)
        {
            exception = e;
        }
        assertNotNull(exception);

    }


    // ----------------------------------------------------------
    /**
     * testPush tests that the push method correctly pushed new data into the
     * LinkedStack and accomodates the size variable.
     */
    public void testPush()
    {
        assertTrue(stack1.isEmpty());
        stack1.push("no more empty");
        assertFalse(stack1.isEmpty());
        assertEquals("no more empty", stack1.peek());
        stack1.push("another");
        assertEquals("another", stack1.peek());
    }


    // ----------------------------------------------------------
    /**
     * testPop tests that the pop method returns and removes the correct data.
     */
    public void testPop()
    {
        stack1.push("1");
        stack1.push("2");
        assertEquals("2", stack1.pop());
        assertEquals("1", stack1.pop());

    }


    // ----------------------------------------------------------
    /**
     * testPopException tests that the pop method throws an EmptyStackException
     * when pop is called while the LinkedStack is empty.
     */
    public void testPopException()
    {
        assertTrue(stack1.isEmpty());
        Exception exception = null;
        try
        {
            stack1.pop();
        }
        catch (EmptyStackException e)
        {
            exception = e;
        }
        assertNotNull(exception);

    }


    // ----------------------------------------------------------
    /**
     * testSize tests that the current size of the LinkedStack is correctly
     * returned.
     */
    public void testSize()
    {
        assertEquals(0, stack1.size());
        stack1.push("1");
        assertEquals(1, stack1.size());
        stack1.push("2");
        assertEquals(2, stack1.size());
    }


    // ----------------------------------------------------------
    /**
     * testToString tests that the correct String is returned containing the
     * correct contents of the LinkedStack.
     */
    public void testToString()
    {
        assertEquals("[]", stack1.toString());
        stack1.push("1");
        assertEquals("[1]", stack1.toString());
        stack1.push("25");
        assertEquals("[25, 1]", stack1.toString());
    }

}
