// Virginia Tech Honor Code Pledge:
//
// Project 3 Spring 2025
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I
// accept the actions of those who do.
// -- Ameer Aijaz (ameera11)

package towerofhanoi;

import java.util.EmptyStackException;
import stack.StackInterface;

// -------------------------------------------------------------------------
/**
 * LinkedStack class is a structure utilizing a private node class that can
 * store data and throws exceptions when necessary.
 * 
 * @param <T>
 * @author ameer
 * @version Mar 24, 2025
 */
public class LinkedStack<T>
    implements StackInterface<T>
{
    private int size;
    private Node topNode;

    // ----------------------------------------------------------
    /**
     * Create a new LinkedStack object and initializes the topNode as null and
     * size as zero.
     */
    public LinkedStack()
    {
        topNode = null;
        size = 0;
    }


    @Override
    public void clear()
    {
        topNode = null;
        size = 0;
    }


    @Override
    public boolean isEmpty()
    {
        return size == 0;
    }


    @Override
    public T peek()
    {
        if (isEmpty())
        {
            throw new EmptyStackException();
        }
        return topNode.getData();
    }


    @Override
    public T pop()
    {
        if (isEmpty())
        {
            throw new EmptyStackException();
        }
        T data = topNode.getData();
        topNode = topNode.getNextNode();
        size--;
        return data;
    }


    @Override
    public void push(T entry)
    {
        Node newNode = new Node(entry, topNode);
        newNode.setNextNode(topNode);
        topNode = newNode;
        size++;
    }


    // ----------------------------------------------------------
    /**
     * Returns the size of the LinkedStack.
     * 
     * @return size of LinkedStack
     */
    public int size()
    {
        return size;
    }


    // ----------------------------------------------------------
    /**
     * Returns a String of the LinkedStack's contents in brackets.
     * 
     * @return String containing the contents
     */
    public String toString()
    {
        String ret = "[";
        Node curr = topNode;
        while (curr != null)
        {
            ret += curr.getData();
            if (curr.getNextNode() != null)
            {
                ret += ", ";
            }
            curr = curr.getNextNode();
        }
        ret += "]";
        return ret;
    }

    // -------------------------------------------------------------------------
    /**
     * A private Node class that is utilized by the LinkedStack.
     * 
     * @author ameer
     * @version Mar 24, 2025
     */
    private class Node
    {
        private T data;
        private Node next;

        // ----------------------------------------------------------
        /**
         * Create a new LinkedStack object with two parameters, setting data and
         * next node. Calls to the alternate constructor.
         * 
         * @param entry
         *            data to be placed first
         * @param node
         *            node to be set as next
         */
        public Node(T entry, Node node)
        {
            this(entry);
            this.setNextNode(node);
        }


        // ----------------------------------------------------------
        /**
         * Create a new LinkedStack object with a single parameter for data,
         * storing the value for use.
         * 
         * @param data
         *            the entry data to be placed first
         */
        public Node(T data)
        {
            this.data = data;
        }


        // ----------------------------------------------------------
        /**
         * Getter method for the data.
         * 
         * @return the data
         */
        public T getData()
        {
            return data;
        }


        // ----------------------------------------------------------
        /**
         * Returns the next node.
         * 
         * @return next node
         */
        public Node getNextNode()
        {
            return next;
        }


        // ----------------------------------------------------------
        /**
         * Sets the next node to the entered node.
         * 
         * @param newNode
         *            node to set the next node to
         */
        public void setNextNode(Node newNode)
        {
            next = newNode;
        }
    }

}
