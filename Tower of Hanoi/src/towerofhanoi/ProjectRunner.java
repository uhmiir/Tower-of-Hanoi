package towerofhanoi;

// -------------------------------------------------------------------------
/**
 * Runs the project, projecting the window of the Tower of Hanoi and solves.
 * Also allows for an argument to alter the amount of disks.
 * 
 * @author ameer
 * @version Mar 25, 2025
 */
public class ProjectRunner {
    // ----------------------------------------------------------
    /**
     * The main method, creates HanoiSolver and PuzzleWindow objects to run the
     * puzzle as intended.
     * 
     * @param args
     *            argument that can be adjusted to change number of disks
     */
    public static void main(String[] args) {
        int disks = 5;
        if (args.length == 1) {
            disks = Integer.parseInt(args[0]);
        }
        HanoiSolver hanoi = new HanoiSolver(disks);
        @SuppressWarnings("unused")
        PuzzleWindow puzz = new PuzzleWindow(hanoi);
    }
}
