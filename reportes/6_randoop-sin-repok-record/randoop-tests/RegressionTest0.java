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
    public void test01() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test01");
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
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test02");
        ar.edu.unrc.game2048.Board board0 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board1 = new ar.edu.unrc.game2048.Board(board0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read field \"size\" because \"other\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test03");
        int int0 = ar.edu.unrc.game2048.Board.WINNING_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2048 + "'", int0 == 2048);
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test04");
        ar.edu.unrc.game2048.Board.Direction direction0 = ar.edu.unrc.game2048.Board.Direction.DOWN;
        java.lang.Class<?> wildcardClass1 = direction0.getClass();
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + ar.edu.unrc.game2048.Board.Direction.DOWN + "'", direction0.equals(ar.edu.unrc.game2048.Board.Direction.DOWN));
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test05");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        ar.edu.unrc.game2048.Board.Direction direction3 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        boolean boolean4 = position2.equals((java.lang.Object) direction3);
        boolean boolean6 = position2.equals((java.lang.Object) (short) 10);
        java.lang.String str7 = position2.toString();
        int int8 = position2.row;
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction3.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(97, 97)" + "'", str7, "(97, 97)");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 97 + "'", int8 == 97);
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test06");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value cannot be negative: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test07");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        ar.edu.unrc.game2048.Board.Direction direction3 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        boolean boolean4 = position2.equals((java.lang.Object) direction3);
        boolean boolean6 = position2.equals((java.lang.Object) (short) 10);
        java.lang.String str7 = position2.toString();
        ar.edu.unrc.game2048.Board.Position position10 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        ar.edu.unrc.game2048.Board.Direction direction11 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        boolean boolean12 = position10.equals((java.lang.Object) direction11);
        boolean boolean14 = position10.equals((java.lang.Object) (short) 10);
        java.lang.Class<?> wildcardClass15 = position10.getClass();
        boolean boolean16 = position2.equals((java.lang.Object) wildcardClass15);
        boolean boolean18 = position2.equals((java.lang.Object) 10L);
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction3.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(97, 97)" + "'", str7, "(97, 97)");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction11.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(wildcardClass15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test08");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, 0);
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test09");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) '4', (int) (byte) 1);
        int int3 = position2.row;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test10");
        ar.edu.unrc.game2048.RandomNumGeneration.IRandom iRandom1 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board2 = new ar.edu.unrc.game2048.Board(0, iRandom1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test11");
        ar.edu.unrc.game2048.Board.Direction direction0 = ar.edu.unrc.game2048.Board.Direction.LEFT;
        org.junit.Assert.assertTrue("'" + direction0 + "' != '" + ar.edu.unrc.game2048.Board.Direction.LEFT + "'", direction0.equals(ar.edu.unrc.game2048.Board.Direction.LEFT));
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test12");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell5 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.Cell cell9 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean10 = cell6.canMergeWith(cell9);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell11 = cell1.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test13");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value cannot be negative: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test14");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(0, 0);
        boolean boolean4 = position2.equals((java.lang.Object) true);
        int int5 = position2.row;
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test15");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        java.lang.String str4 = cell2.toString();
        java.lang.Class<?> wildcardClass5 = cell2.getClass();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test16");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell5 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.Cell cell9 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean10 = cell6.canMergeWith(cell9);
        boolean boolean11 = cell9.isEmpty();
        boolean boolean12 = cell2.canMergeWith(cell9);
        ar.edu.unrc.game2048.Board.Position position15 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        ar.edu.unrc.game2048.Board.Direction direction16 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        boolean boolean17 = position15.equals((java.lang.Object) direction16);
        boolean boolean19 = position15.equals((java.lang.Object) (short) 10);
        boolean boolean21 = position15.equals((java.lang.Object) '4');
        boolean boolean22 = cell9.equals((java.lang.Object) boolean21);
        ar.edu.unrc.game2048.Cell cell24 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell25 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean26 = cell24.canMergeWith(cell25);
        ar.edu.unrc.game2048.Cell cell28 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell29 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean30 = cell28.canMergeWith(cell29);
        ar.edu.unrc.game2048.Cell cell32 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean33 = cell29.canMergeWith(cell32);
        boolean boolean34 = cell32.isEmpty();
        boolean boolean35 = cell25.canMergeWith(cell32);
        ar.edu.unrc.game2048.Board.Position position38 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        ar.edu.unrc.game2048.Board.Direction direction39 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        boolean boolean40 = position38.equals((java.lang.Object) direction39);
        boolean boolean42 = position38.equals((java.lang.Object) (short) 10);
        boolean boolean44 = position38.equals((java.lang.Object) '4');
        boolean boolean45 = cell32.equals((java.lang.Object) boolean44);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell46 = cell9.mergeWith(cell32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + direction16 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction16.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + direction39 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction39.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test17");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(0, (int) (short) 0);
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test18");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell5 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.Cell cell9 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean10 = cell6.canMergeWith(cell9);
        boolean boolean11 = cell9.isEmpty();
        boolean boolean12 = cell2.canMergeWith(cell9);
        ar.edu.unrc.game2048.Board.Position position15 = new ar.edu.unrc.game2048.Board.Position(0, 0);
        boolean boolean16 = cell2.equals((java.lang.Object) position15);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test19");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        boolean boolean4 = cell2.repOK();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test20");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        java.lang.Class<?> wildcardClass2 = cell1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test21");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        int int10 = deterministicRandom7.nextRandom();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test22");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (short) 100, (int) (short) 0);
        int int3 = position2.row;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test23");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        ar.edu.unrc.game2048.Board.Direction direction3 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        boolean boolean4 = position2.equals((java.lang.Object) direction3);
        boolean boolean6 = position2.equals((java.lang.Object) (short) 10);
        java.lang.String str7 = position2.toString();
        ar.edu.unrc.game2048.Board.Position position10 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        ar.edu.unrc.game2048.Board.Direction direction11 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        boolean boolean12 = position10.equals((java.lang.Object) direction11);
        java.lang.String str13 = position10.toString();
        java.lang.Class<?> wildcardClass14 = position10.getClass();
        boolean boolean15 = position2.equals((java.lang.Object) wildcardClass14);
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction3.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(97, 97)" + "'", str7, "(97, 97)");
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction11.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(97, 97)" + "'", str13, "(97, 97)");
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test24");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell3 = cell0.mergeWith(cell2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test25");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        boolean boolean10 = board9.moveDown();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = board9.move(moveStrategy11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ar.edu.unrc.game2048.strategy.MoveStrategy.extractLine(ar.edu.unrc.game2048.Board, int)\" because \"moveStrategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test26");
        java.lang.Integer[] intArray4 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList5 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean6 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList5, intArray4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList5);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((int) (short) 0, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test27");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        int int17 = board9.getScore();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell20 = board9.getCell((int) (byte) -1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 10) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test28");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        ar.edu.unrc.game2048.Cell cell4 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell5 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell4.isEmpty();
        boolean boolean9 = cell1.canMergeWith(cell4);
        java.lang.String str10 = cell1.toString();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test29");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(10, (int) ' ');
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test30");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        java.lang.String str2 = cell1.toString();
        ar.edu.unrc.game2048.Cell cell4 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell5 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        java.lang.String str7 = cell4.toString();
        boolean boolean8 = cell4.isEmpty();
        boolean boolean9 = cell1.canMergeWith(cell4);
        ar.edu.unrc.game2048.Cell cell10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell11 = cell1.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test31");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        ar.edu.unrc.game2048.Cell cell17 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean18 = cell17.isEmpty();
        boolean boolean19 = board9.equals((java.lang.Object) boolean18);
        int int20 = board9.getScore();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test32");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        ar.edu.unrc.game2048.Cell cell19 = new ar.edu.unrc.game2048.Cell(0);
        java.lang.String str20 = cell19.toString();
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell((int) (byte) 100, (int) (byte) 100, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test33");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        java.lang.String str10 = board9.toString();
        int int11 = board9.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell14 = board9.getCell(10, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 0) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n" + "'", str10, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test34");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        int int17 = board9.getScore();
        boolean boolean18 = board9.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet19 = board9.getEmptyPositions();
        java.lang.Class<?> wildcardClass20 = positionSet19.getClass();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test35");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell3 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        ar.edu.unrc.game2048.Cell cell7 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean8 = cell4.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        boolean boolean10 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.Cell cell12 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell14 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        ar.edu.unrc.game2048.Cell cell18 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean19 = cell15.canMergeWith(cell18);
        boolean boolean20 = cell12.canMergeWith(cell15);
        boolean boolean21 = cell7.canMergeWith(cell12);
        ar.edu.unrc.game2048.Cell cell23 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell24 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        ar.edu.unrc.game2048.Cell cell27 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean28 = cell24.canMergeWith(cell27);
        java.lang.String str29 = cell24.toString();
        boolean boolean30 = cell7.canMergeWith(cell24);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test36");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(4);
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test37");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell5 = cell2.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test38");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int7 = deterministicRandom6.nextRandom();
        int int8 = deterministicRandom6.nextRandom();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test39");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean2 = cell0.repOK();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test40");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        boolean boolean10 = board9.moveDown();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy12 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = board11.move(moveStrategy12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ar.edu.unrc.game2048.strategy.MoveStrategy.extractLine(ar.edu.unrc.game2048.Board, int)\" because \"moveStrategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test41");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        int int17 = board9.getScore();
        boolean boolean18 = board9.hasEmptyCells();
        boolean boolean19 = board9.hasEmptyCells();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test42");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) (short) 1);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test43");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        boolean boolean10 = board9.moveDown();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean12 = board9.moveUp();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test44");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        int int3 = position2.col;
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        int int12 = deterministicRandom11.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        ar.edu.unrc.game2048.Cell cell15 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell16 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        java.lang.String str18 = cell15.toString();
        boolean boolean19 = board13.equals((java.lang.Object) cell15);
        boolean boolean20 = position2.equals((java.lang.Object) cell15);
        int int21 = position2.row;
        java.lang.Class<?> wildcardClass22 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 97 + "'", int3 == 97);
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 97 + "'", int21 == 97);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test45");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        int int17 = board9.getScore();
        boolean boolean18 = board9.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet19 = board9.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell22 = board9.getCell((int) (short) 10, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 100) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(positionSet19);
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test46");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean19 = board9.equals((java.lang.Object) 1L);
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test47");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveDown();
        int int17 = board9.getSize();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test48");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (byte) 10, 97);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(10, 97)" + "'", str3, "(10, 97)");
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test49");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell3 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        ar.edu.unrc.game2048.Cell cell7 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean8 = cell4.canMergeWith(cell7);
        boolean boolean9 = cell1.canMergeWith(cell4);
        int int10 = cell4.getValue();
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test50");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell5 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.Cell cell9 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean10 = cell6.canMergeWith(cell9);
        boolean boolean11 = cell9.isEmpty();
        boolean boolean12 = cell2.canMergeWith(cell9);
        boolean boolean13 = cell9.isEmpty();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test51");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((-1), (int) (short) 10);
        java.lang.String str3 = position2.toString();
        int int4 = position2.row;
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(-1, 10)" + "'", str3, "(-1, 10)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + (-1) + "'", int4 == (-1));
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test52");
        int int0 = ar.edu.unrc.game2048.Board.DEFAULT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 4 + "'", int0 == 4);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test53");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell5 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean6 = cell2.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        ar.edu.unrc.game2048.Cell cell9 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell10 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        ar.edu.unrc.game2048.Cell cell13 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean14 = cell10.canMergeWith(cell13);
        boolean boolean15 = cell5.canMergeWith(cell10);
        java.lang.String str16 = cell5.toString();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test54");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell5 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.Cell cell9 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean10 = cell6.canMergeWith(cell9);
        boolean boolean11 = cell9.isEmpty();
        boolean boolean12 = cell2.canMergeWith(cell9);
        java.lang.String str13 = cell9.toString();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test55");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet10 = board9.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet11 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.Cell cell15 = new ar.edu.unrc.game2048.Cell(0);
        java.lang.String str16 = cell15.toString();
        ar.edu.unrc.game2048.Cell cell18 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell19 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean20 = cell18.canMergeWith(cell19);
        java.lang.String str21 = cell18.toString();
        boolean boolean22 = cell18.isEmpty();
        boolean boolean23 = cell15.canMergeWith(cell18);
        int int24 = cell18.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell(52, (int) '4', cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (52, 52) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test56");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean2 = cell1.isEmpty();
        boolean boolean3 = cell1.repOK();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test57");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.Board board7 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom6);
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        int int15 = deterministicRandom14.nextRandom();
        boolean boolean16 = board7.equals((java.lang.Object) deterministicRandom14);
        boolean boolean17 = board7.moveUp();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 1 + "'", int15 == 1);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test58() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test58");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        int int17 = board9.getScore();
        boolean boolean18 = board9.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet19 = board9.getEmptyPositions();
        boolean boolean20 = board9.isFull();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy21 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean22 = board9.move(moveStrategy21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ar.edu.unrc.game2048.strategy.MoveStrategy.extractLine(ar.edu.unrc.game2048.Board, int)\" because \"moveStrategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test59() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test59");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (short) 0, (int) 'a');
    }

    @Test
    public void test60() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test60");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        int int17 = board9.getScore();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet18 = board9.getEmptyPositions();
        boolean boolean19 = board9.moveRight();
        boolean boolean20 = board9.repOK();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(positionSet18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test61() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test61");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet10 = board9.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet11 = board9.getEmptyPositions();
        boolean boolean13 = board9.equals((java.lang.Object) (short) 10);
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test62() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test62");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell3 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        ar.edu.unrc.game2048.Cell cell7 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean8 = cell4.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        boolean boolean10 = cell1.canMergeWith(cell7);
        boolean boolean11 = cell7.repOK();
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test63() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test63");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value cannot be negative: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test64() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test64");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        ar.edu.unrc.game2048.Board.Direction direction3 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        boolean boolean4 = position2.equals((java.lang.Object) direction3);
        boolean boolean6 = position2.equals((java.lang.Object) (short) 10);
        int int7 = position2.row;
        ar.edu.unrc.game2048.Cell cell9 = new ar.edu.unrc.game2048.Cell(0);
        java.lang.String str10 = cell9.toString();
        ar.edu.unrc.game2048.Cell cell12 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell13 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        java.lang.String str15 = cell12.toString();
        boolean boolean16 = cell12.isEmpty();
        boolean boolean17 = cell9.canMergeWith(cell12);
        boolean boolean18 = position2.equals((java.lang.Object) cell9);
        org.junit.Assert.assertTrue("'" + direction3 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction3.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 97 + "'", int7 == 97);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test65() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test65");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board(board9);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet18 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.Board.Direction direction19 = ar.edu.unrc.game2048.Board.Direction.UP;
        boolean boolean20 = board9.equals((java.lang.Object) direction19);
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(positionSet18);
        org.junit.Assert.assertTrue("'" + direction19 + "' != '" + ar.edu.unrc.game2048.Board.Direction.UP + "'", direction19.equals(ar.edu.unrc.game2048.Board.Direction.UP));
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test66() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test66");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) (short) 1);
        java.lang.Class<?> wildcardClass3 = position2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test67() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test67");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (short) 100, 10);
    }

    @Test
    public void test68() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test68");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        boolean boolean10 = board9.moveDown();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean12 = board9.isFull();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test69() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test69");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        boolean boolean10 = board9.moveDown();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean12 = board9.repOK();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test70() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test70");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.Board board7 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom6);
        ar.edu.unrc.game2048.Board.Position position10 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) 'a');
        ar.edu.unrc.game2048.Board.Direction direction11 = ar.edu.unrc.game2048.Board.Direction.RIGHT;
        boolean boolean12 = position10.equals((java.lang.Object) direction11);
        boolean boolean14 = position10.equals((java.lang.Object) (short) 10);
        java.lang.String str15 = position10.toString();
        boolean boolean16 = board7.equals((java.lang.Object) str15);
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + direction11 + "' != '" + ar.edu.unrc.game2048.Board.Direction.RIGHT + "'", direction11.equals(ar.edu.unrc.game2048.Board.Direction.RIGHT));
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(97, 97)" + "'", str15, "(97, 97)");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test71() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test71");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean18 = board17.moveDown();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test72() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test72");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        java.lang.String str10 = board9.toString();
        int int11 = board9.getSize();
        java.lang.String str12 = board9.toString();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet13 = board9.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n" + "'", str10, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet13);
    }

    @Test
    public void test73() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test73");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        boolean boolean10 = board9.repOK();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test74() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test74");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean18 = board17.repOK();
        java.lang.String str19 = board17.toString();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |    4|     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str19, "Score: 0\n+-----+-----+-----+-----+\n|     |    4|     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test75() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test75");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean18 = board9.moveRight();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy19 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean20 = board9.move(moveStrategy19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"ar.edu.unrc.game2048.strategy.MoveStrategy.extractLine(ar.edu.unrc.game2048.Board, int)\" because \"moveStrategy\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test76() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test76");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        java.lang.String str10 = board9.toString();
        int int11 = board9.getSize();
        java.lang.String str12 = board9.toString();
        int int13 = board9.getSize();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n" + "'", str10, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
    }

    @Test
    public void test77() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test77");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        int int17 = board9.getScore();
        boolean boolean18 = board9.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet19 = board9.getEmptyPositions();
        boolean boolean21 = board9.equals((java.lang.Object) (-1.0f));
        boolean boolean22 = board9.moveUp();
        ar.edu.unrc.game2048.Cell cell26 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell27 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean28 = cell26.canMergeWith(cell27);
        ar.edu.unrc.game2048.Cell cell30 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean31 = cell27.canMergeWith(cell30);
        java.lang.String str32 = cell27.toString();
        boolean boolean34 = cell27.equals((java.lang.Object) 1.0d);
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell((int) (short) 1, (int) (short) 100, cell27);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 100) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test78() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test78");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell3 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        ar.edu.unrc.game2048.Cell cell7 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean8 = cell4.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        boolean boolean10 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.Cell cell12 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell14 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        ar.edu.unrc.game2048.Cell cell18 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean19 = cell15.canMergeWith(cell18);
        boolean boolean20 = cell12.canMergeWith(cell15);
        boolean boolean21 = cell7.canMergeWith(cell12);
        boolean boolean22 = cell7.repOK();
        boolean boolean23 = cell7.isEmpty();
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test79() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test79");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        boolean boolean10 = board9.moveDown();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean12 = board9.hasEmptyCells();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test80() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test80");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        boolean boolean10 = board9.moveRight();
        boolean boolean11 = board9.moveDown();
        boolean boolean12 = board9.repOK();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test81() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test81");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(0, 0);
        java.lang.String str3 = position2.toString();
        int int4 = position2.col;
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 0)" + "'", str3, "(0, 0)");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test82() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test82");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        boolean boolean10 = board9.moveDown();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        int int12 = board11.getScore();
        int int13 = board11.getScore();
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test83() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test83");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        int int17 = board9.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell20 = board9.getCell(0, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, -1) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
    }

    @Test
    public void test84() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test84");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board(board9);
        ar.edu.unrc.game2048.Cell cell21 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell22 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean23 = cell21.canMergeWith(cell22);
        java.lang.String str24 = cell21.toString();
        java.lang.Integer[] intArray28 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList29 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean30 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList29, intArray28);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom31 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList29);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom32 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList29);
        int int33 = deterministicRandom32.nextRandom();
        ar.edu.unrc.game2048.Board board34 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom32);
        ar.edu.unrc.game2048.Cell cell36 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell37 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean38 = cell36.canMergeWith(cell37);
        java.lang.String str39 = cell36.toString();
        boolean boolean40 = board34.equals((java.lang.Object) cell36);
        boolean boolean41 = cell21.canMergeWith(cell36);
        // The following exception was thrown during execution in test generation
        try {
            board17.setCell(10, (int) (byte) 10, cell36);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 10) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(intArray28);
        org.junit.Assert.assertArrayEquals(intArray28, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 1 + "'", int33 == 1);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
    }

    @Test
    public void test85() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test85");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell5 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean6 = cell2.canMergeWith(cell5);
        boolean boolean7 = cell5.repOK();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test86() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test86");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        ar.edu.unrc.game2048.Cell cell11 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = board9.equals((java.lang.Object) cell11);
        boolean boolean16 = board9.moveUp();
        int int17 = board9.getScore();
        boolean boolean18 = board9.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet19 = board9.getEmptyPositions();
        java.lang.Integer[] intArray25 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList26 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean27 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList26, intArray25);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom28 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList26);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom29 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList26);
        int int30 = deterministicRandom29.nextRandom();
        ar.edu.unrc.game2048.Board board31 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom29);
        ar.edu.unrc.game2048.Cell cell33 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell34 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean35 = cell33.canMergeWith(cell34);
        java.lang.String str36 = cell33.toString();
        boolean boolean37 = board31.equals((java.lang.Object) cell33);
        boolean boolean38 = board31.moveUp();
        int int39 = board31.getScore();
        boolean boolean40 = board31.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet41 = board31.getEmptyPositions();
        boolean boolean42 = board31.isFull();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet43 = board31.getEmptyPositions();
        ar.edu.unrc.game2048.Cell cell44 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean45 = board31.equals((java.lang.Object) cell44);
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell((int) (short) 0, (int) (short) 100, cell44);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(positionSet41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(positionSet43);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test87() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test87");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell3 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        ar.edu.unrc.game2048.Cell cell7 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean8 = cell4.canMergeWith(cell7);
        boolean boolean9 = cell1.canMergeWith(cell4);
        boolean boolean10 = cell4.repOK();
        boolean boolean11 = cell4.repOK();
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test88() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test88");
        java.lang.Integer[] intArray3 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList4 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean5 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList4, intArray3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList4);
        int int8 = deterministicRandom7.nextRandom();
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet10 = board9.getEmptyPositions();
        java.lang.Integer[] intArray14 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList15 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList15, intArray14);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom17 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList15);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom18 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList15);
        int int19 = deterministicRandom18.nextRandom();
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom18);
        ar.edu.unrc.game2048.Cell cell22 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell23 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean24 = cell22.canMergeWith(cell23);
        java.lang.String str25 = cell22.toString();
        boolean boolean26 = board20.equals((java.lang.Object) cell22);
        boolean boolean27 = board20.moveUp();
        int int28 = board20.getScore();
        boolean boolean29 = board20.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet30 = board20.getEmptyPositions();
        boolean boolean31 = board9.equals((java.lang.Object) positionSet30);
        org.junit.Assert.assertNotNull(intArray3);
        org.junit.Assert.assertArrayEquals(intArray3, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 1 + "'", int8 == 1);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertNotNull(intArray14);
        org.junit.Assert.assertArrayEquals(intArray14, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(positionSet30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test89() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test89");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell3 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        ar.edu.unrc.game2048.Cell cell7 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean8 = cell4.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        boolean boolean10 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.Cell cell12 = new ar.edu.unrc.game2048.Cell(0);
        ar.edu.unrc.game2048.Cell cell13 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        boolean boolean15 = cell13.isEmpty();
        boolean boolean16 = cell1.equals((java.lang.Object) boolean15);
        java.lang.String str17 = cell1.toString();
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
    }

    @Test
    public void test90() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test90");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, (int) ' ');
    }

    @Test
    public void test91() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test91");
        java.lang.Integer[] intArray4 = new java.lang.Integer[] { 1, (-1), 52 };
        java.util.ArrayList<java.lang.Integer> intList5 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean6 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList5, intArray4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList5);
        int int9 = deterministicRandom8.nextRandom();
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(2048, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new java.lang.Integer[] { 1, (-1), 52 });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
    }
}

