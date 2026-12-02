package randoopTests;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test001");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two greater than 1: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test002");
        ar.edu.unrc.game2048.Board.Direction direction0 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction0.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test003");
        ar.edu.unrc.game2048.RandomNumGeneration.IRandom iRandom1 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((int) (byte) 10, iRandom1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Random generator must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test004");
        ar.edu.unrc.game2048.Board.Direction direction0 = ar.edu.unrc.game2048.Board.Direction.LEFT;
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + ar.edu.unrc.game2048.Board.Direction.LEFT + "'", direction0.equals(ar.edu.unrc.game2048.Board.Direction.LEFT));
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test005");
        ar.edu.unrc.game2048.RandomNumGeneration.IRandom iRandom0 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board1 = new ar.edu.unrc.game2048.Board(iRandom0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Random generator must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test006");
        ar.edu.unrc.game2048.Board.Direction direction0 = ar.edu.unrc.game2048.Board.Direction.DOWN;
        java.lang.Class<?> wildcardClass1 = direction0.getClass();
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + ar.edu.unrc.game2048.Board.Direction.DOWN + "'", direction0.equals(ar.edu.unrc.game2048.Board.Direction.DOWN));
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test007");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int4 = cell3.getValue();
        boolean boolean5 = cell3.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell6 = cell0.mergeWith(cell3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test008");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board(1, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Setup string must not be null or empty");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test009");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((int) (byte) 0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test010");
        ar.edu.unrc.game2048.RandomNumGeneration.IRandom iRandom1 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board(10, iRandom1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Random generator must not be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test011");
        int int0 = ar.edu.unrc.game2048.Board.WINNING_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2048 + "'", int0 == 2048);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test012");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (short) -1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test013");
        int int0 = ar.edu.unrc.game2048.Board.DEFAULT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 4 + "'", int0 == 4);
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test014");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((int) (short) 1, ".");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Invalid cell value: '.'");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test015");
        ar.edu.unrc.game2048.Board.Direction direction0 = ar.edu.unrc.game2048.Board.Direction.UP;
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + ar.edu.unrc.game2048.Board.Direction.UP + "'", direction0.equals(ar.edu.unrc.game2048.Board.Direction.UP));
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test016");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.lang.Class<?> wildcardClass12 = board11.getClass();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test017");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (short) -1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test018");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two greater than 1: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test019");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((int) (short) -1, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test020");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int3 = cell2.getValue();
        java.lang.String str4 = cell2.toString();
        ar.edu.unrc.game2048.Cell cell5 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int6 = cell5.getValue();
        java.lang.String str7 = cell5.toString();
        boolean boolean8 = cell2.canMergeWith(cell5);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell9 = cell0.mergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test021");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy13 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board11.move(moveStrategy13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ar.edu.unrc.game2048.strategy.MoveStrategy.extractLine(ar.edu.unrc.game2048.Board, int)\" because \"moveStrategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test022");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int12 = board11.getSize();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 97 + "'", int12 == 97);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test023");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        int int11 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((-1), (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test024");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board(board11);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test025");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        boolean boolean2 = cell0.isEmpty();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int4 = cell3.getValue();
        java.lang.String str5 = cell3.toString();
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int7 = cell6.getValue();
        java.lang.String str8 = cell6.toString();
        boolean boolean9 = cell3.canMergeWith(cell6);
        boolean boolean10 = cell6.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell11 = cell0.mergeWith(cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test026");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        boolean boolean14 = board11.moveRight();
        boolean boolean15 = board11.isFull();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test027");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int12 = deterministicRandom9.nextRandom();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + (-1) + "'", int12 == (-1));
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test028");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board11.getEmptyPositions();
        boolean boolean13 = board11.moveLeft();
        boolean boolean14 = board11.hasEmptyCells();
        ar.edu.unrc.game2048.Cell cell18 = new ar.edu.unrc.game2048.Cell(0);
        board11.setCell(52, 1, cell18);
        boolean boolean20 = board11.isFull();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test029");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        boolean boolean16 = board11.equals((java.lang.Object) (short) 100);
        boolean boolean17 = board11.isFull();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test030");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell4 = new ar.edu.unrc.game2048.Cell(0);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell5 = cell0.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test031");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        boolean boolean5 = cell0.equals((java.lang.Object) ".");
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test032");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        int int9 = deterministicRandom8.nextRandom();
        java.lang.Class<?> wildcardClass10 = deterministicRandom8.getClass();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test033");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.moveDown();
        boolean boolean15 = board11.equals((java.lang.Object) (short) 0);
        boolean boolean16 = board11.moveRight();
        ar.edu.unrc.game2048.Cell cell20 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell21 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int22 = cell21.getValue();
        boolean boolean23 = cell21.isEmpty();
        boolean boolean24 = cell21.isEmpty();
        boolean boolean25 = cell20.canMergeWith(cell21);
        // The following exception was thrown during execution in test generation
        try {
            board11.setCell((int) 'a', (-1), cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, -1) is out of bounds for board size 97");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test034");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        int int2 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int4 = cell3.getValue();
        java.lang.String str5 = cell3.toString();
        boolean boolean6 = cell3.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell7 = cell0.mergeWith(cell3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test035");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(1, 0);
        int int3 = position2.col;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test036");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet10 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board9.move(moveStrategy11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ar.edu.unrc.game2048.strategy.MoveStrategy.extractLine(ar.edu.unrc.game2048.Board, int)\" because \"moveStrategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(positionSet10);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test037");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        boolean boolean14 = board11.moveRight();
        int int15 = board11.getScore();
        ar.edu.unrc.game2048.Cell cell18 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int19 = cell18.getValue();
        java.lang.String str20 = cell18.toString();
        ar.edu.unrc.game2048.Cell cell21 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int22 = cell21.getValue();
        java.lang.String str23 = cell21.toString();
        boolean boolean24 = cell18.canMergeWith(cell21);
        // The following exception was thrown during execution in test generation
        try {
            board11.setCell((int) (short) -1, (int) (short) 100, cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 100) is out of bounds for board size 97");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test038");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet10 = board9.getEmptyPositions();
        int int11 = board9.getSize();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test039");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test040");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.lang.Integer[] intArray18 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList19 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean20 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList19, intArray18);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom21 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList19);
        int int22 = deterministicRandom21.nextRandom();
        ar.edu.unrc.game2048.Board board23 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom21);
        boolean boolean24 = board23.moveLeft();
        boolean boolean25 = board23.isFull();
        boolean boolean26 = board23.moveUp();
        boolean boolean28 = board23.equals((java.lang.Object) (short) 100);
        boolean boolean29 = board11.equals((java.lang.Object) boolean28);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(intArray18);
        org.junit.Assert.assertArrayEquals(intArray18, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + (-1) + "'", int22 == (-1));
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test041");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        boolean boolean16 = board11.equals((java.lang.Object) (short) 100);
        ar.edu.unrc.game2048.Cell cell19 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int20 = cell19.getValue();
        java.lang.String str21 = cell19.toString();
        ar.edu.unrc.game2048.Cell cell22 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int23 = cell22.getValue();
        java.lang.String str24 = cell22.toString();
        boolean boolean25 = cell19.canMergeWith(cell22);
        // The following exception was thrown during execution in test generation
        try {
            board11.setCell((int) 'a', (int) (byte) -1, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (97, -1) is out of bounds for board size 97");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test042");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        int int11 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Cell cell16 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int17 = cell16.getValue();
        boolean boolean18 = cell16.isEmpty();
        boolean boolean19 = cell16.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board13.setCell((int) (short) 10, (int) 'a', cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 97) is out of bounds for board size 1");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test043");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(1, 0);
        java.lang.String str3 = position2.toString();
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean14 = position2.equals((java.lang.Object) deterministicRandom12);
        java.lang.String str15 = position2.toString();
        int int16 = position2.col;
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1, 0)" + "'", str3, "(1, 0)");
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(1, 0)" + "'", str15, "(1, 0)");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test044");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int3 = cell2.getValue();
        boolean boolean4 = cell2.isEmpty();
        boolean boolean5 = cell2.isEmpty();
        boolean boolean6 = cell1.canMergeWith(cell2);
        java.lang.Integer[] intArray13 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList14 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList14, intArray13);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom16 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList14);
        int int17 = deterministicRandom16.nextRandom();
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom16);
        boolean boolean20 = board18.equals((java.lang.Object) (short) 10);
        ar.edu.unrc.game2048.Cell cell23 = board18.getCell((int) (short) 0, 10);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell24 = cell2.mergeWith(cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell23);
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test045");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        int int11 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test046");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two greater than 1: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test047");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((int) (short) 100, ".");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Setup string must have 100 rows");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test048");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board11.getEmptyPositions();
        boolean boolean13 = board11.moveLeft();
        int int14 = board11.getSize();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 97 + "'", int14 == 97);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test049");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        int int4 = cell0.getValue();
        boolean boolean5 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test050");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int3 = cell2.getValue();
        boolean boolean4 = cell2.isEmpty();
        boolean boolean5 = cell2.isEmpty();
        boolean boolean6 = cell1.canMergeWith(cell2);
        java.lang.String str7 = cell2.toString();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test051");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board11.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet16 = board11.getEmptyPositions();
        java.lang.Class<?> wildcardClass17 = board11.getClass();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test052");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(1, 0);
        java.lang.String str3 = position2.toString();
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        boolean boolean13 = position2.equals((java.lang.Object) intList10);
        int int14 = position2.row;
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1, 0)" + "'", str3, "(1, 0)");
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test053");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        int int4 = cell0.getValue();
        java.lang.Class<?> wildcardClass5 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test054");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) '4', (int) '4');
        int int3 = position2.col;
        java.lang.String str4 = position2.toString();
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(52, 52)" + "'", str4, "(52, 52)");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(52, 52)" + "'", str5, "(52, 52)");
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test055");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.moveDown();
        boolean boolean15 = board11.equals((java.lang.Object) (short) 0);
        boolean boolean16 = board11.moveRight();
        boolean boolean17 = board11.hasEmptyCells();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test056");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        int int2 = cell0.getValue();
        boolean boolean3 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test057");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(1, 0);
        java.lang.String str3 = position2.toString();
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean14 = position2.equals((java.lang.Object) deterministicRandom12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        java.lang.String str16 = board15.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1, 0)" + "'", str3, "(1, 0)");
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    4|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n" + "'", str16, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    4|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test058");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board11.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet16 = board11.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell19 = board11.getCell((int) (short) -1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 100) is out of bounds for board size 97");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(positionSet16);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test059");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        int int2 = cell0.getValue();
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        int int13 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean15 = board14.moveLeft();
        boolean boolean16 = board14.moveDown();
        boolean boolean18 = board14.equals((java.lang.Object) (short) 0);
        ar.edu.unrc.game2048.Cell cell21 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        int int23 = cell21.getValue();
        java.lang.String str24 = cell21.toString();
        java.lang.String str25 = cell21.toString();
        boolean boolean26 = cell21.isEmpty();
        board14.setCell((int) (byte) 1, 4, cell21);
        boolean boolean28 = cell0.equals((java.lang.Object) 4);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test060");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board11.getEmptyPositions();
        ar.edu.unrc.game2048.Cell cell15 = board11.getCell((int) (short) 1, (int) (byte) 0);
        boolean boolean17 = cell15.equals((java.lang.Object) (short) 100);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test061");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board11.getEmptyPositions();
        boolean boolean13 = board11.moveLeft();
        boolean boolean14 = board11.hasEmptyCells();
        ar.edu.unrc.game2048.Cell cell18 = new ar.edu.unrc.game2048.Cell(0);
        board11.setCell(52, 1, cell18);
        boolean boolean20 = board11.moveRight();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test062");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board11.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet16 = board11.getEmptyPositions();
        ar.edu.unrc.game2048.Cell cell19 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int20 = cell19.getValue();
        boolean boolean21 = cell19.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board11.setCell((int) (short) 10, (int) (short) 100, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 100) is out of bounds for board size 97");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test063");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        boolean boolean3 = cell0.equals((java.lang.Object) 0L);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean7 = cell4.equals((java.lang.Object) 0L);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell8 = cell0.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test064");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        ar.edu.unrc.game2048.Cell cell16 = board11.getCell((int) (short) 0, 10);
        java.lang.Integer[] intArray22 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList23 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean24 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList23, intArray22);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom25 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList23);
        ar.edu.unrc.game2048.Board board26 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom25);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom25);
        boolean boolean28 = board11.equals((java.lang.Object) board27);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(intArray22);
        org.junit.Assert.assertArrayEquals(intArray22, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test065");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell15 = board11.getCell((-1), (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 10) is out of bounds for board size 97");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test066");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        int int2 = cell0.getValue();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        int int5 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test067");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        int int9 = deterministicRandom8.nextRandom();
        int int10 = deterministicRandom8.nextRandom();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + (-1) + "'", int9 == (-1));
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test068");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        int int2 = cell0.getValue();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        boolean boolean5 = cell0.isEmpty();
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        int int8 = cell6.getValue();
        java.lang.String str9 = cell6.toString();
        boolean boolean10 = cell0.canMergeWith(cell6);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test069");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.moveDown();
        int int14 = board11.getSize();
        boolean boolean15 = board11.moveRight();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 97 + "'", int14 == 97);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test070");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        boolean boolean14 = board11.moveRight();
        int int15 = board11.getScore();
        int int16 = board11.getScore();
        boolean boolean18 = board11.equals((java.lang.Object) (byte) 0);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test071");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.moveDown();
        int int14 = board11.getSize();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy15 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean16 = board11.move(moveStrategy15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ar.edu.unrc.game2048.strategy.MoveStrategy.extractLine(ar.edu.unrc.game2048.Board, int)\" because \"moveStrategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 97 + "'", int14 == 97);
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test072");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((-1), ".");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test073");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board11.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet16 = board11.getEmptyPositions();
        boolean boolean17 = board11.moveDown();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test074");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        boolean boolean15 = board11.moveDown();
        int int16 = board11.getScore();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test075");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) '4', (int) '4');
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(52, 52)" + "'", str5, "(52, 52)");
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test076");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        int int11 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        boolean boolean14 = board13.moveRight();
        ar.edu.unrc.game2048.Cell cell17 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        int int19 = cell17.getValue();
        java.lang.String str20 = cell17.toString();
        java.lang.String str21 = cell17.toString();
        // The following exception was thrown during execution in test generation
        try {
            board13.setCell((int) (short) 10, 0, cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 0) is out of bounds for board size 1");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test077");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(1, 0);
        java.lang.String str3 = position2.toString();
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean14 = position2.equals((java.lang.Object) deterministicRandom12);
        int int15 = position2.row;
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1, 0)" + "'", str3, "(1, 0)");
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 1 + "'", int15 == 1);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test078");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board11.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet16 = board11.getEmptyPositions();
        boolean boolean17 = board11.moveRight();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test079");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.moveDown();
        boolean boolean15 = board11.equals((java.lang.Object) (short) 0);
        int int16 = board11.getSize();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 97 + "'", int16 == 97);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test080");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (short) -1);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test081");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board(10, "(52, 52)");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Setup string must have 10 rows");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test082");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((int) (short) 10, "(1, 0)");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Setup string must have 10 rows");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test083");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two greater than 1: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test084");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(10, (int) '4');
        java.lang.Object obj3 = new java.lang.Object();
        boolean boolean4 = position2.equals(obj3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test085");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board11.getEmptyPositions();
        java.lang.Integer[] intArray22 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList23 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean24 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList23, intArray22);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom25 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList23);
        int int26 = deterministicRandom25.nextRandom();
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom25);
        boolean boolean28 = board27.moveLeft();
        boolean boolean29 = board27.moveDown();
        boolean boolean31 = board27.equals((java.lang.Object) (short) 0);
        boolean boolean32 = board27.moveRight();
        boolean boolean33 = board11.equals((java.lang.Object) boolean32);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(intArray22);
        org.junit.Assert.assertArrayEquals(intArray22, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + (-1) + "'", int26 == (-1));
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test086");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) '4', (int) '4');
        java.lang.String str3 = position2.toString();
        int int4 = position2.row;
        java.lang.String str5 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(52, 52)" + "'", str3, "(52, 52)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(52, 52)" + "'", str5, "(52, 52)");
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test087");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(0, (-1));
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test088");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.moveDown();
        boolean boolean14 = board11.moveUp();
        boolean boolean15 = board11.hasEmptyCells();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test089");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        boolean boolean23 = board11.equals((java.lang.Object) intList20);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet24 = board11.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(positionSet24);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test090");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        boolean boolean23 = board11.equals((java.lang.Object) intList20);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom24 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        ar.edu.unrc.game2048.Board board25 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom24);
        int int26 = board25.getSize();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 4 + "'", int26 == 4);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test091");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be 0 or a power of two greater than 1: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test092");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((int) (short) 0, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    4|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test093");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        boolean boolean15 = board11.moveUp();
        boolean boolean16 = board11.isFull();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test094");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        boolean boolean14 = board11.moveRight();
        int int15 = board11.getScore();
        ar.edu.unrc.game2048.Cell cell18 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int19 = cell18.getValue();
        java.lang.String str20 = cell18.toString();
        // The following exception was thrown during execution in test generation
        try {
            board11.setCell((int) '4', 2048, cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 2048) is out of bounds for board size 97");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test095");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board11.getEmptyPositions();
        boolean boolean13 = board11.moveLeft();
        boolean boolean14 = board11.hasEmptyCells();
        ar.edu.unrc.game2048.Cell cell18 = new ar.edu.unrc.game2048.Cell(0);
        board11.setCell(52, 1, cell18);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet20 = board11.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet20);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test096");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        int int23 = deterministicRandom22.nextRandom();
        ar.edu.unrc.game2048.Board board24 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom22);
        boolean boolean26 = board24.equals((java.lang.Object) (short) 10);
        java.lang.Integer[] intArray32 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList33 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean34 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList33, intArray32);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom35 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList33);
        boolean boolean36 = board24.equals((java.lang.Object) intList33);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom37 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList33);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom38 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList33);
        int int39 = deterministicRandom38.nextRandom();
        boolean boolean40 = board11.equals((java.lang.Object) int39);
        boolean boolean41 = board11.moveLeft();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(intArray32);
        org.junit.Assert.assertArrayEquals(intArray32, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + (-1) + "'", int39 == (-1));
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test097");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        boolean boolean14 = board11.moveDown();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test098");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        boolean boolean15 = board11.moveUp();
        boolean boolean16 = board11.moveRight();
        ar.edu.unrc.game2048.Board.Position position19 = new ar.edu.unrc.game2048.Board.Position(1, 0);
        java.lang.String str20 = position19.toString();
        java.lang.Integer[] intArray26 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList27 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean28 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList27, intArray26);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom29 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList27);
        ar.edu.unrc.game2048.Board board30 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom29);
        boolean boolean31 = position19.equals((java.lang.Object) deterministicRandom29);
        boolean boolean32 = board11.equals((java.lang.Object) position19);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "(1, 0)" + "'", str20, "(1, 0)");
        org.junit.Assert.assertNotNull(intArray26);
        org.junit.Assert.assertArrayEquals(intArray26, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test099");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board11);
        boolean boolean14 = board11.moveLeft();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test100");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        int int23 = deterministicRandom22.nextRandom();
        ar.edu.unrc.game2048.Board board24 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom22);
        boolean boolean26 = board24.equals((java.lang.Object) (short) 10);
        java.lang.Integer[] intArray32 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList33 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean34 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList33, intArray32);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom35 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList33);
        boolean boolean36 = board24.equals((java.lang.Object) intList33);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom37 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList33);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom38 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList33);
        int int39 = deterministicRandom38.nextRandom();
        boolean boolean40 = board11.equals((java.lang.Object) int39);
        boolean boolean41 = board11.moveUp();
        boolean boolean43 = board11.equals((java.lang.Object) "(52, 52)");
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + (-1) + "'", int23 == (-1));
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(intArray32);
        org.junit.Assert.assertArrayEquals(intArray32, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + (-1) + "'", int39 == (-1));
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test101");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board11.getEmptyPositions();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy13 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board11.move(moveStrategy13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ar.edu.unrc.game2048.strategy.MoveStrategy.extractLine(ar.edu.unrc.game2048.Board, int)\" because \"moveStrategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(positionSet12);
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test102");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        int int11 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        boolean boolean14 = board12.equals((java.lang.Object) (short) 10);
        java.lang.Integer[] intArray20 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList21 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList21, intArray20);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom23 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList21);
        boolean boolean24 = board12.equals((java.lang.Object) intList21);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom25 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList21);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList21);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom27 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList21);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board28 = new ar.edu.unrc.game2048.Board(0, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom27);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + (-1) + "'", int11 == (-1));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(intArray20);
        org.junit.Assert.assertArrayEquals(intArray20, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test103");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board10);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test104");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((-1), 10);
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test105");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean11 = board10.isFull();
        boolean boolean12 = board10.moveRight();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test106");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.moveDown();
        boolean boolean14 = board11.moveUp();
        ar.edu.unrc.game2048.Cell cell17 = ar.edu.unrc.game2048.Cell.EMPTY;
        board11.setCell((int) (short) 1, (int) ' ', cell17);
        ar.edu.unrc.game2048.Board.Position position21 = new ar.edu.unrc.game2048.Board.Position(1, 0);
        boolean boolean22 = cell17.equals((java.lang.Object) position21);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test107");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((int) (short) 0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test108");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test109");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) ' ');
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test110");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        boolean boolean23 = board11.equals((java.lang.Object) intList20);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom24 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        ar.edu.unrc.game2048.Board board25 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom24);
        boolean boolean26 = board25.moveLeft();
        ar.edu.unrc.game2048.Cell cell27 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int28 = cell27.getValue();
        boolean boolean29 = cell27.isEmpty();
        boolean boolean30 = cell27.isEmpty();
        boolean boolean31 = board25.equals((java.lang.Object) cell27);
        ar.edu.unrc.game2048.Board board32 = new ar.edu.unrc.game2048.Board(board25);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test111");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board11.getEmptyPositions();
        ar.edu.unrc.game2048.Cell cell15 = board11.getCell((int) (short) 1, (int) (byte) 0);
        int int16 = board11.getScore();
        ar.edu.unrc.game2048.Cell cell19 = board11.getCell(0, 10);
        int int20 = board11.getScore();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test112");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.isFull();
        boolean boolean14 = board11.moveUp();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board11.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet16 = board11.getEmptyPositions();
        boolean boolean17 = board11.moveUp();
        boolean boolean18 = board11.moveDown();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test113");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) (short) 0);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test114");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        boolean boolean23 = board11.equals((java.lang.Object) intList20);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom24 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom25 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom27 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test115");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.moveDown();
        boolean boolean14 = board11.moveUp();
        ar.edu.unrc.game2048.Cell cell17 = ar.edu.unrc.game2048.Cell.EMPTY;
        board11.setCell((int) (short) 1, (int) ' ', cell17);
        int int19 = board11.getSize();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 97 + "'", int19 == 97);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test116");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board11.getEmptyPositions();
        boolean boolean13 = board11.moveLeft();
        boolean boolean14 = board11.hasEmptyCells();
        boolean boolean15 = board11.hasEmptyCells();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test117");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean11 = board10.isFull();
        java.lang.String str12 = board10.toString();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    4|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    4|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test118");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        boolean boolean23 = board11.equals((java.lang.Object) intList20);
        boolean boolean24 = board11.moveDown();
        int int25 = board11.getScore();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test119");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        int int13 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board14.getEmptyPositions();
        ar.edu.unrc.game2048.Cell cell18 = board14.getCell((int) (short) 1, (int) (byte) 0);
        boolean boolean19 = cell0.canMergeWith(cell18);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + (-1) + "'", int13 == (-1));
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test120");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board((int) (short) -1, "(1, 0)");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test121");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) '4', (int) '4');
        boolean boolean4 = position2.equals((java.lang.Object) 1L);
        java.lang.Integer[] intArray10 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList11 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList11, intArray10);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom13 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom13);
        java.lang.Class<?> wildcardClass15 = board14.getClass();
        boolean boolean16 = position2.equals((java.lang.Object) wildcardClass15);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(wildcardClass15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test122");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) (byte) 0);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test123");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet10 = board9.getEmptyPositions();
        int int11 = board9.getScore();
        int int12 = board9.getSize();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test124");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(4, 4);
        int int3 = position2.col;
        java.lang.Object obj4 = new java.lang.Object();
        boolean boolean5 = position2.equals(obj4);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test125");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int4 = cell3.getValue();
        java.lang.String str5 = cell3.toString();
        boolean boolean6 = cell0.canMergeWith(cell3);
        java.lang.Integer[] intArray13 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList14 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList14, intArray13);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom16 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList14);
        int int17 = deterministicRandom16.nextRandom();
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom16);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet19 = board18.getEmptyPositions();
        boolean boolean20 = board18.moveLeft();
        boolean boolean21 = board18.hasEmptyCells();
        ar.edu.unrc.game2048.Cell cell25 = new ar.edu.unrc.game2048.Cell(0);
        board18.setCell(52, 1, cell25);
        java.lang.String str27 = cell25.toString();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell28 = cell3.mergeWith(cell25);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + (-1) + "'", int17 == (-1));
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test126");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board11.equals((java.lang.Object) (short) 10);
        boolean boolean14 = board11.moveRight();
        int int15 = board11.getScore();
        int int16 = board11.getScore();
        int int17 = board11.getScore();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test127");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveLeft();
        boolean boolean13 = board11.moveDown();
        boolean boolean15 = board11.equals((java.lang.Object) (short) 0);
        ar.edu.unrc.game2048.Cell cell18 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        int int20 = cell18.getValue();
        java.lang.String str21 = cell18.toString();
        java.lang.String str22 = cell18.toString();
        boolean boolean23 = cell18.isEmpty();
        board11.setCell((int) (byte) 1, 4, cell18);
        java.lang.Integer[] intArray31 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList32 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean33 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList32, intArray31);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom34 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList32);
        int int35 = deterministicRandom34.nextRandom();
        ar.edu.unrc.game2048.Board board36 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom34);
        boolean boolean38 = board36.equals((java.lang.Object) (short) 10);
        ar.edu.unrc.game2048.Cell cell41 = board36.getCell((int) (short) 0, 10);
        boolean boolean42 = cell18.equals((java.lang.Object) cell41);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + (-1) + "'", int10 == (-1));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(intArray31);
        org.junit.Assert.assertArrayEquals(intArray31, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + (-1) + "'", int35 == (-1));
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test128");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { (-1), 1, 100, 10, 0 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean12 = board11.moveRight();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet13 = board11.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { (-1), 1, 100, 10, 0 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(positionSet13);
    }
}

