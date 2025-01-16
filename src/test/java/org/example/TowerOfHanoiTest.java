package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class TowerOfHanoiTest {
    @Test
    void testHanoiFor2Disks() {
        TowerOfHanoi tower = new TowerOfHanoi();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        tower.solveHanoi(2, 'A', 'C', 'B');
        String output = outputStream.toString().trim();

        String expectedOutput = """
            Move disk 1 from A to B
            Move disk 2 from A to C
            Move disk 1 from B to C
            """.trim();

        assertEquals(expectedOutput, output);
    }

    @Test
    void testHanoiFor3Disks() {
        TowerOfHanoi tower = new TowerOfHanoi();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        tower.solveHanoi(3, 'A', 'C', 'B');
        String output = outputStream.toString().trim();

        String expectedOutput = """
            Move disk 1 from A to C
            Move disk 2 from A to B
            Move disk 1 from C to B
            Move disk 3 from A to C
            Move disk 1 from B to A
            Move disk 2 from B to C
            Move disk 1 from A to C
            """.trim();

        assertEquals(expectedOutput, output);
    }
}