package org.example;

public class TowerOfHanoi {
    /**
     * This method prints the sequence of moves to solve the Tower of Hanoi problem.
     * @param n Number of disks
     * @param source The source rod
     * @param target The target rod
     * @param auxiliary The auxiliary rod
     */
    public void solveHanoi(int n, char source, char target, char auxiliary) {
        // TODO: Implement the recursive solution here
    }

    // Main method to test the implementation
    public static void main(String[] args) {
        TowerOfHanoi tower = new TowerOfHanoi();
        int disks = 3; // Change this value to test with different numbers of disks
        tower.solveHanoi(disks, 'A', 'C', 'B');
    }
}
