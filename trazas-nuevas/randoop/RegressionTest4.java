package randoopTests;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest4 {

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
    public void test2001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2001");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (byte) 0, 32);
    }

    @Test
    public void test2002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2002");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        boolean boolean11 = board9.hasEmptyCells();
        boolean boolean12 = board9.moveRight();
        int int13 = board9.getSize();
        int int14 = board9.getScore();
        java.lang.Integer[] intArray20 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList21 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList21, intArray20);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom23 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList21);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom24 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList21);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom25 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList21);
        boolean boolean26 = board9.equals((java.lang.Object) deterministicRandom25);
        boolean boolean27 = board9.isFull();
        java.lang.Integer[] intArray35 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList36 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean37 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList36, intArray35);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom38 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList36);
        ar.edu.unrc.game2048.Board board39 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom38);
        boolean boolean40 = board39.hasEmptyCells();
        boolean boolean41 = board39.isFull();
        boolean boolean42 = board39.moveUp();
        ar.edu.unrc.game2048.Cell cell43 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str44 = cell43.toString();
        ar.edu.unrc.game2048.Cell cell45 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean46 = cell43.canMergeWith(cell45);
        boolean boolean47 = board39.equals((java.lang.Object) cell45);
        ar.edu.unrc.game2048.Cell cell50 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int51 = cell50.getValue();
        int int52 = cell50.getValue();
        boolean boolean53 = cell50.isEmpty();
        ar.edu.unrc.game2048.Cell cell54 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str55 = cell54.toString();
        ar.edu.unrc.game2048.Cell cell56 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str57 = cell56.toString();
        ar.edu.unrc.game2048.Cell cell58 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean59 = cell56.canMergeWith(cell58);
        boolean boolean60 = cell54.canMergeWith(cell56);
        boolean boolean61 = cell50.canMergeWith(cell54);
        board39.setCell(0, (int) (short) 0, cell50);
        int int63 = cell50.getValue();
        boolean boolean64 = cell50.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell((int) (byte) 10, (int) (byte) 0, cell50);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 0) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertNotNull(intArray20);
        org.junit.Assert.assertArrayEquals(intArray20, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(intArray35);
        org.junit.Assert.assertArrayEquals(intArray35, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + int51 + "' != '" + 0 + "'", int51 == 0);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertNotNull(cell56);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int63 + "' != '" + 0 + "'", int63 == 0);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
    }

    @Test
    public void test2003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2003");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int11 = deterministicRandom9.nextRandom();
        int int12 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean15 = board14.isFull();
        boolean boolean16 = board14.isFull();
        int int17 = board14.getSize();
        ar.edu.unrc.game2048.Cell cell20 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        ar.edu.unrc.game2048.Cell cell22 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean23 = cell20.canMergeWith(cell22);
        ar.edu.unrc.game2048.Cell cell24 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        ar.edu.unrc.game2048.Cell cell26 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        ar.edu.unrc.game2048.Cell cell28 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean29 = cell26.canMergeWith(cell28);
        boolean boolean30 = cell24.canMergeWith(cell26);
        boolean boolean31 = cell20.equals((java.lang.Object) boolean30);
        int int32 = cell20.getValue();
        boolean boolean33 = cell20.isEmpty();
        boolean boolean34 = cell20.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board14.setCell(12, (int) (short) 1, cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (12, 1) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
    }

    @Test
    public void test2004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2004");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        int int18 = board15.getSize();
        boolean boolean19 = board15.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 4 + "'", int18 == 4);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test2005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2005");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell0.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        ar.edu.unrc.game2048.Cell cell8 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean9 = cell6.canMergeWith(cell8);
        boolean boolean10 = cell4.canMergeWith(cell6);
        boolean boolean11 = cell0.equals((java.lang.Object) boolean10);
        boolean boolean12 = cell0.isEmpty();
        int int13 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int15 = cell14.getValue();
        int int16 = cell14.getValue();
        boolean boolean17 = cell14.isEmpty();
        ar.edu.unrc.game2048.Cell cell18 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        ar.edu.unrc.game2048.Cell cell20 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        ar.edu.unrc.game2048.Cell cell22 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean23 = cell20.canMergeWith(cell22);
        boolean boolean24 = cell18.canMergeWith(cell20);
        boolean boolean25 = cell14.canMergeWith(cell18);
        int int26 = cell18.getValue();
        java.lang.String str27 = cell18.toString();
        boolean boolean28 = cell0.canMergeWith(cell18);
        java.lang.String str29 = cell0.toString();
        boolean boolean30 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test2006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2006");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) cell2);
        boolean boolean5 = cell2.isEmpty();
        boolean boolean6 = cell2.isEmpty();
        ar.edu.unrc.game2048.Board.Position position9 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean11 = position9.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int12 = position9.col;
        int int13 = position9.row;
        boolean boolean14 = cell2.equals((java.lang.Object) position9);
        int int15 = position9.row;
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        int int28 = deterministicRandom26.nextRandom();
        int int29 = deterministicRandom26.nextRandom();
        int int30 = deterministicRandom26.nextRandom();
        ar.edu.unrc.game2048.Board board31 = new ar.edu.unrc.game2048.Board((int) '#', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean32 = position9.equals((java.lang.Object) '#');
        int int33 = position9.col;
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2048 + "'", int13 == 2048);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 2048 + "'", int15 == 2048);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 1 + "'", int28 == 1);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 10 + "'", int29 == 10);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 1 + "'", int30 == 1);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
    }

    @Test
    public void test2007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2007");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.lang.String str11 = board9.toString();
        boolean boolean12 = board9.moveRight();
        boolean boolean13 = board9.moveLeft();
        java.lang.String str14 = board9.toString();
        java.lang.String str15 = board9.toString();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|    2|    4|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str14, "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|    2|    4|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|    2|    4|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|    2|    4|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test2008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2008");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 4, 97, 8, 52, 32, 35, 35 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 4, 97, 8, 52, 32, 35, 35 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test2009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2009");
        java.lang.Integer[] intArray1 = new java.lang.Integer[] { (-1) };
        java.util.ArrayList<java.lang.Integer> intList2 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean3 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList2, intArray1);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom4 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList2);
        int int5 = deterministicRandom4.nextRandom();
        ar.edu.unrc.game2048.Board board6 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom4);
        org.junit.Assert.assertNotNull(intArray1);
        org.junit.Assert.assertArrayEquals(intArray1, new java.lang.Integer[] { (-1) });
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + (-1) + "'", int5 == (-1));
    }

    @Test
    public void test2010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2010");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (short) 10, (int) (byte) 0);
    }

    @Test
    public void test2011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2011");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) cell2);
        ar.edu.unrc.game2048.Board.Position position7 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray14 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList15 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList15, intArray14);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom17 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList15);
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom17);
        int int19 = deterministicRandom17.nextRandom();
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom17);
        boolean boolean21 = position7.equals((java.lang.Object) board20);
        int int22 = board20.getSize();
        ar.edu.unrc.game2048.Board board23 = new ar.edu.unrc.game2048.Board(board20);
        boolean boolean24 = cell2.equals((java.lang.Object) board20);
        ar.edu.unrc.game2048.Cell cell25 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int26 = cell25.getValue();
        ar.edu.unrc.game2048.Cell cell27 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        boolean boolean29 = cell25.equals((java.lang.Object) cell27);
        boolean boolean30 = cell27.isEmpty();
        ar.edu.unrc.game2048.Cell cell31 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int32 = cell31.getValue();
        ar.edu.unrc.game2048.Cell cell33 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str34 = cell33.toString();
        boolean boolean35 = cell31.equals((java.lang.Object) cell33);
        java.lang.String str36 = cell33.toString();
        boolean boolean37 = cell27.canMergeWith(cell33);
        ar.edu.unrc.game2048.Cell cell38 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int39 = cell38.getValue();
        boolean boolean40 = cell27.canMergeWith(cell38);
        java.lang.Integer[] intArray47 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList48 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean49 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList48, intArray47);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom50 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList48);
        ar.edu.unrc.game2048.Board board51 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom50);
        boolean boolean52 = board51.moveLeft();
        boolean boolean53 = cell27.equals((java.lang.Object) boolean52);
        ar.edu.unrc.game2048.Cell cell55 = new ar.edu.unrc.game2048.Cell(32);
        int int56 = cell55.getValue();
        boolean boolean57 = cell27.canMergeWith(cell55);
        boolean boolean58 = cell55.isEmpty();
        java.lang.String str59 = cell55.toString();
        int int60 = cell55.getValue();
        java.lang.Integer[] intArray63 = new java.lang.Integer[] { 52, 1 };
        java.util.ArrayList<java.lang.Integer> intList64 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean65 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList64, intArray63);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom66 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList64);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom67 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList64);
        boolean boolean68 = cell55.equals((java.lang.Object) intList64);
        boolean boolean69 = cell55.isEmpty();
        boolean boolean70 = cell2.canMergeWith(cell55);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(intArray14);
        org.junit.Assert.assertArrayEquals(intArray14, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 4 + "'", int22 == 4);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(intArray47);
        org.junit.Assert.assertArrayEquals(intArray47, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 32 + "'", int56 == 32);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "32" + "'", str59, "32");
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 32 + "'", int60 == 32);
        org.junit.Assert.assertNotNull(intArray63);
        org.junit.Assert.assertArrayEquals(intArray63, new java.lang.Integer[] { 52, 1 });
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
    }

    @Test
    public void test2012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2012");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) cell2);
        ar.edu.unrc.game2048.Board.Position position7 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray14 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList15 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList15, intArray14);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom17 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList15);
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom17);
        int int19 = deterministicRandom17.nextRandom();
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom17);
        boolean boolean21 = position7.equals((java.lang.Object) board20);
        int int22 = board20.getSize();
        ar.edu.unrc.game2048.Board board23 = new ar.edu.unrc.game2048.Board(board20);
        boolean boolean24 = cell2.equals((java.lang.Object) board20);
        boolean boolean25 = board20.isFull();
        boolean boolean26 = board20.moveUp();
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board(board20);
        java.lang.String str28 = board27.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(intArray14);
        org.junit.Assert.assertArrayEquals(intArray14, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 4 + "'", int22 == 4);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |    2|    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str28, "Score: 0\n+-----+-----+-----+-----+\n|     |     |    2|    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test2013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2013");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.lang.String str11 = board9.toString();
        java.lang.String str12 = board9.toString();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean14 = board13.hasEmptyCells();
        java.lang.String str15 = board13.toString();
        boolean boolean16 = board13.hasEmptyCells();
        java.lang.Integer[] intArray22 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList23 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean24 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList23, intArray22);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom25 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList23);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board13.equals((java.lang.Object) deterministicRandom26);
        ar.edu.unrc.game2048.Board board29 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        ar.edu.unrc.game2048.Board board30 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        ar.edu.unrc.game2048.Board board31 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(intArray22);
        org.junit.Assert.assertArrayEquals(intArray22, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test2014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2014");
        ar.edu.unrc.game2048.Cell cell1 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int2 = cell1.getValue();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        boolean boolean5 = cell1.equals((java.lang.Object) cell3);
        boolean boolean6 = cell3.isEmpty();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int8 = cell7.getValue();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) cell9);
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell3.canMergeWith(cell14);
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board27.moveLeft();
        boolean boolean29 = cell3.equals((java.lang.Object) boolean28);
        java.lang.Integer[] intArray36 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList37 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean38 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList37, intArray36);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom39 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList37);
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int41 = deterministicRandom39.nextRandom();
        int int42 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board43 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean44 = cell3.equals((java.lang.Object) deterministicRandom39);
        ar.edu.unrc.game2048.Board board45 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        ar.edu.unrc.game2048.Board board46 = new ar.edu.unrc.game2048.Board((int) '4', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int47 = deterministicRandom39.nextRandom();
        java.lang.Class<?> wildcardClass48 = deterministicRandom39.getClass();
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 1 + "'", int41 == 1);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 1 + "'", int47 == 1);
        org.junit.Assert.assertNotNull(wildcardClass48);
    }

    @Test
    public void test2015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2015");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        boolean boolean18 = board15.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet19 = board15.getEmptyPositions();
        boolean boolean20 = board15.moveUp();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy21 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean22 = board15.move(moveStrategy21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test2016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2016");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(1, (int) (byte) 0);
        java.lang.String str3 = position2.toString();
        java.lang.String str4 = position2.toString();
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { (-1) };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        boolean boolean13 = position2.equals((java.lang.Object) intList7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom15 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom16 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom16);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1, 0)" + "'", str3, "(1, 0)");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(1, 0)" + "'", str4, "(1, 0)");
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { (-1) });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test2017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2017");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int12 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
    }

    @Test
    public void test2018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2018");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int3 = cell2.getValue();
        ar.edu.unrc.game2048.Board.Position position6 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str7 = position6.toString();
        boolean boolean8 = cell2.equals((java.lang.Object) str7);
        boolean boolean9 = cell2.isEmpty();
        boolean boolean10 = cell2.isEmpty();
        java.lang.Object obj11 = new java.lang.Object();
        boolean boolean12 = cell2.equals(obj11);
        ar.edu.unrc.game2048.Cell cell13 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int14 = cell13.getValue();
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        boolean boolean17 = cell13.equals((java.lang.Object) cell15);
        boolean boolean18 = cell15.isEmpty();
        boolean boolean19 = cell15.isEmpty();
        int int20 = cell15.getValue();
        boolean boolean21 = cell2.canMergeWith(cell15);
        java.lang.String str22 = cell15.toString();
        ar.edu.unrc.game2048.Cell cell23 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        ar.edu.unrc.game2048.Cell cell25 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str26 = cell25.toString();
        ar.edu.unrc.game2048.Cell cell27 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean28 = cell25.canMergeWith(cell27);
        boolean boolean29 = cell23.canMergeWith(cell25);
        boolean boolean30 = cell23.isEmpty();
        ar.edu.unrc.game2048.Cell cell31 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int32 = cell31.getValue();
        ar.edu.unrc.game2048.Cell cell33 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str34 = cell33.toString();
        boolean boolean35 = cell31.equals((java.lang.Object) cell33);
        boolean boolean36 = cell33.isEmpty();
        ar.edu.unrc.game2048.Cell cell37 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int38 = cell37.getValue();
        ar.edu.unrc.game2048.Cell cell39 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str40 = cell39.toString();
        boolean boolean41 = cell37.equals((java.lang.Object) cell39);
        java.lang.String str42 = cell39.toString();
        boolean boolean43 = cell33.canMergeWith(cell39);
        ar.edu.unrc.game2048.Cell cell44 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int45 = cell44.getValue();
        boolean boolean46 = cell33.canMergeWith(cell44);
        java.lang.Integer[] intArray52 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList53 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean54 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList53, intArray52);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom55 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList53);
        ar.edu.unrc.game2048.Board board56 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom55);
        boolean boolean57 = board56.hasEmptyCells();
        boolean boolean58 = board56.isFull();
        boolean boolean59 = board56.moveUp();
        ar.edu.unrc.game2048.Cell cell60 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str61 = cell60.toString();
        ar.edu.unrc.game2048.Cell cell62 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean63 = cell60.canMergeWith(cell62);
        boolean boolean64 = board56.equals((java.lang.Object) cell62);
        boolean boolean65 = cell44.canMergeWith(cell62);
        int int66 = cell44.getValue();
        ar.edu.unrc.game2048.Cell cell67 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int68 = cell67.getValue();
        ar.edu.unrc.game2048.Cell cell69 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str70 = cell69.toString();
        boolean boolean71 = cell67.equals((java.lang.Object) cell69);
        boolean boolean72 = cell44.canMergeWith(cell67);
        boolean boolean73 = cell23.canMergeWith(cell44);
        java.lang.String str74 = cell23.toString();
        boolean boolean75 = cell15.canMergeWith(cell23);
        boolean boolean76 = cell0.canMergeWith(cell15);
        int int77 = cell0.getValue();
        int int78 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(2048, 0)" + "'", str7, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "." + "'", str40, ".");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(intArray52);
        org.junit.Assert.assertArrayEquals(intArray52, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "." + "'", str61, ".");
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + 0 + "'", int68 == 0);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "." + "'", str70, ".");
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 0 + "'", int77 == 0);
        org.junit.Assert.assertTrue("'" + int78 + "' != '" + 0 + "'", int78 == 0);
    }

    @Test
    public void test2019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2019");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell2.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell2);
        boolean boolean7 = cell0.isEmpty();
        boolean boolean8 = cell0.isEmpty();
        boolean boolean9 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test2020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2020");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.hasEmptyCells();
        java.lang.String str13 = board10.toString();
        java.lang.String str14 = board10.toString();
        boolean boolean15 = board10.moveLeft();
        java.lang.String str16 = board10.toString();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy17 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = board10.move(moveStrategy17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Score: 0\n+-----+\n|    2|\n+-----+\n" + "'", str13, "Score: 0\n+-----+\n|    2|\n+-----+\n");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Score: 0\n+-----+\n|    2|\n+-----+\n" + "'", str14, "Score: 0\n+-----+\n|    2|\n+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Score: 0\n+-----+\n|    2|\n+-----+\n" + "'", str16, "Score: 0\n+-----+\n|    2|\n+-----+\n");
    }

    @Test
    public void test2021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2021");
        java.lang.Integer[] intArray8 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList9 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean10 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList9, intArray8);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        int int13 = deterministicRandom11.nextRandom();
        int int14 = deterministicRandom11.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        int int16 = deterministicRandom11.nextRandom();
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board(52, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board((int) (short) 100, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 1 + "'", int13 == 1);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10 + "'", int16 == 10);
    }

    @Test
    public void test2022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2022");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean11 = board9.isFull();
        boolean boolean12 = board9.moveDown();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean14 = board13.isFull();
        boolean boolean15 = board13.moveDown();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test2023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2023");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', 0);
        int int3 = position2.col;
        int int4 = position2.row;
        java.lang.String str5 = position2.toString();
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        java.lang.String str17 = board15.toString();
        java.lang.String str18 = board15.toString();
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board(board15);
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board(board19);
        boolean boolean21 = board20.moveRight();
        boolean boolean22 = board20.moveRight();
        ar.edu.unrc.game2048.Board board23 = new ar.edu.unrc.game2048.Board(board20);
        boolean boolean24 = position2.equals((java.lang.Object) board20);
        int int25 = board20.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(97, 0)" + "'", str5, "(97, 0)");
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str17, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str18, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 4 + "'", int25 == 4);
    }

    @Test
    public void test2024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2024");
        java.lang.Integer[] intArray4 = new java.lang.Integer[] { 100, 32, 4, 10 };
        java.util.ArrayList<java.lang.Integer> intList5 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean6 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList5, intArray4);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom7 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList5);
        ar.edu.unrc.game2048.Board board8 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom7);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell11 = board8.getCell(32, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, 32) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray4);
        org.junit.Assert.assertArrayEquals(intArray4, new java.lang.Integer[] { 100, 32, 4, 10 });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test2025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2025");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet11 = board9.getEmptyPositions();
        int int12 = board9.getSize();
        boolean boolean13 = board9.moveRight();
        int int14 = board9.getScore();
        boolean boolean15 = board9.moveUp();
        boolean boolean16 = board9.isFull();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy17 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean18 = board9.move(moveStrategy17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test2026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2026");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        java.lang.String str5 = position2.toString();
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = position2.equals((java.lang.Object) deterministicRandom14);
        java.lang.Integer[] intArray21 = new java.lang.Integer[] { 1, 100, 10, 32 };
        java.util.ArrayList<java.lang.Integer> intList22 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean23 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList22, intArray21);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom24 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList22);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom25 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList22);
        boolean boolean26 = position2.equals((java.lang.Object) intList22);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(2048, 0)" + "'", str5, "(2048, 0)");
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(intArray21);
        org.junit.Assert.assertArrayEquals(intArray21, new java.lang.Integer[] { 1, 100, 10, 32 });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test2027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2027");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.lang.String str11 = board9.toString();
        java.lang.String str12 = board9.toString();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board9);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(board13);
        int int15 = board13.getScore();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(board13);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test2028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2028");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int11 = deterministicRandom9.nextRandom();
        int int12 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int14 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean16 = board15.hasEmptyCells();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test2029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2029");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int11 = deterministicRandom9.nextRandom();
        int int12 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean15 = board14.isFull();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(board14);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet17 = board14.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(positionSet17);
    }

    @Test
    public void test2030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2030");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        int int10 = board9.getSize();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet11 = board9.getEmptyPositions();
        boolean boolean12 = board9.moveLeft();
        int int13 = board9.getSize();
        java.lang.String str14 = board9.toString();
        boolean boolean15 = board9.isFull();
        boolean boolean16 = board9.moveDown();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n" + "'", str14, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test2031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2031");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board12.moveRight();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test2032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2032");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board(10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(board15);
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test2033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2033");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.moveLeft();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet13 = board10.getEmptyPositions();
        boolean boolean14 = board10.moveRight();
        java.lang.Integer[] intArray21 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList22 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean23 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList22, intArray21);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom24 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList22);
        ar.edu.unrc.game2048.Board board25 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom24);
        ar.edu.unrc.game2048.Board board26 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom24);
        boolean boolean28 = board10.equals((java.lang.Object) board27);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(intArray21);
        org.junit.Assert.assertArrayEquals(intArray21, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
    }

    @Test
    public void test2034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2034");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        boolean boolean18 = board15.moveRight();
        java.lang.String str19 = board15.toString();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy20 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = board15.move(moveStrategy20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    4|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str19, "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    4|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test2035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2035");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) cell2);
        int int5 = cell2.getValue();
        java.lang.Object obj6 = null;
        boolean boolean7 = cell2.equals(obj6);
        int int8 = cell2.getValue();
        int int9 = cell2.getValue();
        ar.edu.unrc.game2048.Board.Position position12 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (byte) 0);
        java.lang.String str13 = position12.toString();
        boolean boolean14 = cell2.equals((java.lang.Object) str13);
        java.lang.String str15 = cell2.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "(-1, 0)" + "'", str13, "(-1, 0)");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
    }

    @Test
    public void test2036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2036");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell0.canMergeWith(cell2);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.Cell cell5 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean8 = cell5.canMergeWith(cell7);
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int10 = cell9.getValue();
        ar.edu.unrc.game2048.Cell cell11 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        boolean boolean13 = cell9.equals((java.lang.Object) cell11);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = cell11.isEmpty();
        boolean boolean16 = cell7.canMergeWith(cell11);
        ar.edu.unrc.game2048.Cell cell18 = new ar.edu.unrc.game2048.Cell(4);
        boolean boolean19 = cell7.canMergeWith(cell18);
        ar.edu.unrc.game2048.Board.Position position22 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        int int23 = position22.row;
        boolean boolean24 = cell18.equals((java.lang.Object) int23);
        boolean boolean25 = cell0.canMergeWith(cell18);
        ar.edu.unrc.game2048.Cell cell26 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int27 = cell26.getValue();
        ar.edu.unrc.game2048.Board.Position position30 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str31 = position30.toString();
        boolean boolean32 = cell26.equals((java.lang.Object) str31);
        ar.edu.unrc.game2048.Cell cell33 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int34 = cell33.getValue();
        ar.edu.unrc.game2048.Cell cell35 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str36 = cell35.toString();
        boolean boolean37 = cell33.equals((java.lang.Object) cell35);
        int int38 = cell35.getValue();
        ar.edu.unrc.game2048.Cell cell39 = null;
        boolean boolean40 = cell35.canMergeWith(cell39);
        boolean boolean41 = cell26.canMergeWith(cell35);
        java.lang.String str42 = cell35.toString();
        boolean boolean43 = cell0.canMergeWith(cell35);
        java.lang.Class<?> wildcardClass44 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 2048 + "'", int23 == 2048);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "(2048, 0)" + "'", str31, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(wildcardClass44);
    }

    @Test
    public void test2037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2037");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean11 = board9.isFull();
        boolean boolean12 = board9.moveRight();
        int int13 = board9.getScore();
        int int14 = board9.getScore();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board(board9);
        java.lang.String str16 = board15.toString();
        boolean boolean17 = board15.moveDown();
        java.lang.Integer[] intArray25 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList26 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean27 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList26, intArray25);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom28 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList26);
        ar.edu.unrc.game2048.Board board29 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom28);
        boolean boolean30 = board29.hasEmptyCells();
        boolean boolean31 = board29.isFull();
        boolean boolean32 = board29.moveUp();
        ar.edu.unrc.game2048.Cell cell33 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str34 = cell33.toString();
        ar.edu.unrc.game2048.Cell cell35 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean36 = cell33.canMergeWith(cell35);
        boolean boolean37 = board29.equals((java.lang.Object) cell35);
        ar.edu.unrc.game2048.Cell cell40 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int41 = cell40.getValue();
        int int42 = cell40.getValue();
        boolean boolean43 = cell40.isEmpty();
        ar.edu.unrc.game2048.Cell cell44 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str45 = cell44.toString();
        ar.edu.unrc.game2048.Cell cell46 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str47 = cell46.toString();
        ar.edu.unrc.game2048.Cell cell48 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean49 = cell46.canMergeWith(cell48);
        boolean boolean50 = cell44.canMergeWith(cell46);
        boolean boolean51 = cell40.canMergeWith(cell44);
        board29.setCell(0, (int) (short) 0, cell40);
        // The following exception was thrown during execution in test generation
        try {
            board15.setCell(1, 2048, cell40);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (1, 2048) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str16, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
    }

    @Test
    public void test2038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2038");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.moveRight();
        int int13 = board10.getScore();
        boolean boolean14 = board10.moveUp();
        boolean boolean15 = board10.isFull();
        boolean boolean16 = board10.moveLeft();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test2039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2039");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board10);
        int int12 = board10.getScore();
        int int13 = board10.getSize();
        int int14 = board10.getSize();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 1 + "'", int13 == 1);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
    }

    @Test
    public void test2040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2040");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean16 = position2.equals((java.lang.Object) board15);
        int int17 = board15.getSize();
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board(board15);
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board(board15);
        boolean boolean20 = board15.moveUp();
        boolean boolean21 = board15.moveUp();
        ar.edu.unrc.game2048.Board board22 = new ar.edu.unrc.game2048.Board(board15);
        boolean boolean23 = board15.moveLeft();
        boolean boolean24 = board15.moveUp();
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test2041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2041");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveUp();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.hasEmptyCells();
        java.lang.String str14 = board10.toString();
        boolean boolean15 = board10.moveLeft();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(board10);
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board(board10);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Score: 0\n+-----+\n|    2|\n+-----+\n" + "'", str14, "Score: 0\n+-----+\n|    2|\n+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test2042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2042");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.Integer[] intArray8 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList9 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean10 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList9, intArray8);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        boolean boolean13 = board12.moveRight();
        java.lang.String str14 = board12.toString();
        java.lang.String str15 = board12.toString();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(board12);
        boolean boolean17 = position2.equals((java.lang.Object) board16);
        ar.edu.unrc.game2048.Board.Position position20 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (short) 10);
        boolean boolean21 = position2.equals((java.lang.Object) position20);
        java.lang.String str22 = position2.toString();
        java.lang.String str23 = position2.toString();
        java.lang.String str24 = position2.toString();
        java.lang.Class<?> wildcardClass25 = position2.getClass();
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str14, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "(2048, 0)" + "'", str22, "(2048, 0)");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "(2048, 0)" + "'", str23, "(2048, 0)");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "(2048, 0)" + "'", str24, "(2048, 0)");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test2043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2043");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.Integer[] intArray8 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList9 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean10 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList9, intArray8);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        boolean boolean13 = board12.moveRight();
        java.lang.String str14 = board12.toString();
        java.lang.String str15 = board12.toString();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(board12);
        boolean boolean17 = position2.equals((java.lang.Object) board16);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet18 = board16.getEmptyPositions();
        boolean boolean19 = board16.moveRight();
        boolean boolean20 = board16.moveUp();
        int int21 = board16.getScore();
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str14, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(positionSet18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 4 + "'", int21 == 4);
    }

    @Test
    public void test2044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2044");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', 0);
        int int3 = position2.col;
        int int4 = position2.row;
        java.lang.String str5 = position2.toString();
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        java.lang.String str17 = board15.toString();
        java.lang.String str18 = board15.toString();
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board(board15);
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board(board19);
        boolean boolean21 = board20.moveRight();
        boolean boolean22 = board20.moveRight();
        ar.edu.unrc.game2048.Board board23 = new ar.edu.unrc.game2048.Board(board20);
        boolean boolean24 = position2.equals((java.lang.Object) board20);
        int int25 = position2.row;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(97, 0)" + "'", str5, "(97, 0)");
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str17, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str18, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 97 + "'", int25 == 97);
    }

    @Test
    public void test2045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2045");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        int int10 = board9.getSize();
        boolean boolean11 = board9.moveDown();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy13 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = board9.move(moveStrategy13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(positionSet12);
    }

    @Test
    public void test2046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2046");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        int int3 = position2.row;
        int int4 = position2.row;
        int int5 = position2.col;
        int int6 = position2.row;
        int int7 = position2.col;
        java.lang.String str8 = position2.toString();
        ar.edu.unrc.game2048.Board.Position position11 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (short) 1);
        boolean boolean12 = position2.equals((java.lang.Object) position11);
        ar.edu.unrc.game2048.Cell cell13 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean16 = cell13.canMergeWith(cell15);
        boolean boolean17 = cell13.isEmpty();
        ar.edu.unrc.game2048.Cell cell18 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        ar.edu.unrc.game2048.Cell cell20 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean21 = cell18.canMergeWith(cell20);
        ar.edu.unrc.game2048.Cell cell22 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int23 = cell22.getValue();
        ar.edu.unrc.game2048.Cell cell24 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        boolean boolean26 = cell22.equals((java.lang.Object) cell24);
        java.lang.String str27 = cell24.toString();
        boolean boolean28 = cell24.isEmpty();
        boolean boolean29 = cell20.canMergeWith(cell24);
        ar.edu.unrc.game2048.Cell cell31 = new ar.edu.unrc.game2048.Cell(4);
        boolean boolean32 = cell20.canMergeWith(cell31);
        ar.edu.unrc.game2048.Board.Position position35 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        int int36 = position35.row;
        boolean boolean37 = cell31.equals((java.lang.Object) int36);
        boolean boolean38 = cell13.canMergeWith(cell31);
        java.lang.Integer[] intArray44 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList45 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean46 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList45, intArray44);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom47 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList45);
        ar.edu.unrc.game2048.Board board48 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom47);
        boolean boolean49 = board48.hasEmptyCells();
        boolean boolean51 = board48.equals((java.lang.Object) (short) 1);
        int int52 = board48.getSize();
        boolean boolean53 = cell13.equals((java.lang.Object) board48);
        boolean boolean54 = cell13.isEmpty();
        java.lang.Integer[] intArray61 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList62 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean63 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList62, intArray61);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom64 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList62);
        ar.edu.unrc.game2048.Board board65 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom64);
        boolean boolean66 = board65.moveRight();
        boolean boolean67 = board65.moveRight();
        int int68 = board65.getScore();
        boolean boolean69 = board65.moveUp();
        boolean boolean70 = board65.moveDown();
        boolean boolean71 = cell13.equals((java.lang.Object) board65);
        boolean boolean72 = position11.equals((java.lang.Object) boolean71);
        int int73 = position11.row;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2048 + "'", int3 == 2048);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2048 + "'", int4 == 2048);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2048 + "'", int6 == 2048);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(2048, 0)" + "'", str8, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 2048 + "'", int36 == 2048);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(intArray44);
        org.junit.Assert.assertArrayEquals(intArray44, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 4 + "'", int52 == 4);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(intArray61);
        org.junit.Assert.assertArrayEquals(intArray61, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + 0 + "'", int68 == 0);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + int73 + "' != '" + (-1) + "'", int73 == (-1));
    }

    @Test
    public void test2047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2047");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(97, 1);
        int int3 = position2.col;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
    }

    @Test
    public void test2048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2048");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) cell2);
        boolean boolean5 = cell2.isEmpty();
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int7 = cell6.getValue();
        ar.edu.unrc.game2048.Cell cell8 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        boolean boolean10 = cell6.equals((java.lang.Object) cell8);
        java.lang.String str11 = cell8.toString();
        boolean boolean12 = cell2.canMergeWith(cell8);
        ar.edu.unrc.game2048.Cell cell14 = new ar.edu.unrc.game2048.Cell(0);
        boolean boolean15 = cell14.isEmpty();
        int int16 = cell14.getValue();
        ar.edu.unrc.game2048.Board.Position position19 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean21 = position19.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int22 = position19.col;
        java.lang.Integer[] intArray28 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList29 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean30 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList29, intArray28);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom31 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList29);
        ar.edu.unrc.game2048.Board board32 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom31);
        boolean boolean33 = board32.moveRight();
        boolean boolean34 = position19.equals((java.lang.Object) board32);
        boolean boolean35 = board32.moveLeft();
        int int36 = board32.getScore();
        boolean boolean37 = cell14.equals((java.lang.Object) int36);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell38 = cell2.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(intArray28);
        org.junit.Assert.assertArrayEquals(intArray28, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 4 + "'", int36 == 4);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test2049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2049");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean16 = position2.equals((java.lang.Object) board15);
        int int17 = board15.getSize();
        boolean boolean18 = board15.hasEmptyCells();
        boolean boolean19 = board15.moveRight();
        int int20 = board15.getScore();
        java.lang.Integer[] intArray27 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList28 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean29 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList28, intArray27);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom30 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList28);
        ar.edu.unrc.game2048.Board board31 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom30);
        boolean boolean32 = board31.moveRight();
        boolean boolean33 = board31.hasEmptyCells();
        boolean boolean34 = board31.moveLeft();
        ar.edu.unrc.game2048.Board board35 = new ar.edu.unrc.game2048.Board(board31);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet36 = board35.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet37 = board35.getEmptyPositions();
        boolean boolean38 = board15.equals((java.lang.Object) board35);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet39 = board35.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(intArray27);
        org.junit.Assert.assertArrayEquals(intArray27, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(positionSet36);
        org.junit.Assert.assertNotNull(positionSet37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(positionSet39);
    }

    @Test
    public void test2050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2050");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell0.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int5 = cell4.getValue();
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell4.equals((java.lang.Object) cell6);
        java.lang.String str9 = cell6.toString();
        boolean boolean10 = cell6.isEmpty();
        boolean boolean11 = cell2.canMergeWith(cell6);
        ar.edu.unrc.game2048.Cell cell13 = new ar.edu.unrc.game2048.Cell(4);
        boolean boolean14 = cell2.canMergeWith(cell13);
        ar.edu.unrc.game2048.Board.Position position17 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        int int18 = position17.row;
        java.lang.String str19 = position17.toString();
        int int20 = position17.col;
        int int21 = position17.col;
        boolean boolean22 = cell13.equals((java.lang.Object) position17);
        ar.edu.unrc.game2048.Cell cell23 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int24 = cell23.getValue();
        ar.edu.unrc.game2048.Board.Position position27 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str28 = position27.toString();
        boolean boolean29 = cell23.equals((java.lang.Object) str28);
        boolean boolean30 = cell23.isEmpty();
        boolean boolean31 = cell23.isEmpty();
        boolean boolean32 = position17.equals((java.lang.Object) cell23);
        int int33 = position17.row;
        int int34 = position17.col;
        int int35 = position17.row;
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 32 + "'", int18 == 32);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "(32, 100)" + "'", str19, "(32, 100)");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 100 + "'", int20 == 100);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 100 + "'", int21 == 100);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "(2048, 0)" + "'", str28, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 32 + "'", int33 == 32);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 100 + "'", int34 == 100);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 32 + "'", int35 == 32);
    }

    @Test
    public void test2051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2051");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Board.Position position4 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str5 = position4.toString();
        boolean boolean6 = cell0.equals((java.lang.Object) str5);
        boolean boolean7 = cell0.isEmpty();
        boolean boolean8 = cell0.isEmpty();
        java.lang.String str9 = cell0.toString();
        int int10 = cell0.getValue();
        java.lang.String str11 = cell0.toString();
        java.lang.Integer[] intArray18 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList19 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean20 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList19, intArray18);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom21 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList19);
        ar.edu.unrc.game2048.Board board22 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom21);
        int int23 = deterministicRandom21.nextRandom();
        int int24 = deterministicRandom21.nextRandom();
        ar.edu.unrc.game2048.Board board25 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom21);
        ar.edu.unrc.game2048.Board board26 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom21);
        boolean boolean27 = board26.isFull();
        boolean boolean28 = board26.isFull();
        boolean boolean29 = cell0.equals((java.lang.Object) board26);
        java.lang.String str30 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(2048, 0)" + "'", str5, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(intArray18);
        org.junit.Assert.assertArrayEquals(intArray18, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 1 + "'", int23 == 1);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 10 + "'", int24 == 10);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
    }

    @Test
    public void test2052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2052");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean16 = position2.equals((java.lang.Object) board15);
        int int17 = board15.getSize();
        boolean boolean18 = board15.hasEmptyCells();
        boolean boolean19 = board15.moveRight();
        int int20 = board15.getScore();
        java.lang.String str21 = board15.toString();
        java.lang.String str22 = board15.toString();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet23 = board15.getEmptyPositions();
        ar.edu.unrc.game2048.Board.Position position26 = new ar.edu.unrc.game2048.Board.Position((int) '#', 32);
        boolean boolean27 = board15.equals((java.lang.Object) 32);
        boolean boolean28 = board15.isFull();
        java.lang.String str29 = board15.toString();
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str21, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str22, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str29, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test2053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2053");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board27.moveRight();
        java.lang.String str29 = board27.toString();
        java.lang.String str30 = board27.toString();
        boolean boolean31 = board15.equals((java.lang.Object) str30);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet32 = board15.getEmptyPositions();
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy33 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean34 = board15.move(moveStrategy33);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str29, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str30, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(positionSet32);
    }

    @Test
    public void test2054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2054");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell2.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        ar.edu.unrc.game2048.Cell cell11 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean12 = cell9.canMergeWith(cell11);
        boolean boolean13 = cell7.canMergeWith(cell9);
        java.lang.String str14 = cell9.toString();
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        ar.edu.unrc.game2048.Cell cell17 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean18 = cell15.canMergeWith(cell17);
        java.lang.String str19 = cell15.toString();
        boolean boolean20 = cell9.canMergeWith(cell15);
        boolean boolean21 = cell0.canMergeWith(cell9);
        int int22 = cell9.getValue();
        java.lang.String str23 = cell9.toString();
        java.lang.String str24 = cell9.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
    }

    @Test
    public void test2055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2055");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (short) 100, 2048);
        int int3 = position2.col;
        ar.edu.unrc.game2048.Board.Position position6 = new ar.edu.unrc.game2048.Board.Position(1, (int) (byte) 0);
        java.lang.String str7 = position6.toString();
        java.lang.String str8 = position6.toString();
        java.lang.Integer[] intArray10 = new java.lang.Integer[] { (-1) };
        java.util.ArrayList<java.lang.Integer> intList11 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList11, intArray10);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom13 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom15 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom16 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        boolean boolean17 = position6.equals((java.lang.Object) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom18 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom19 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom20 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom21 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        boolean boolean22 = position2.equals((java.lang.Object) deterministicRandom21);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2048 + "'", int3 == 2048);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "(1, 0)" + "'", str7, "(1, 0)");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(1, 0)" + "'", str8, "(1, 0)");
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new java.lang.Integer[] { (-1) });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test2056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2056");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (short) 10);
        int int3 = position2.row;
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int5 = cell4.getValue();
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell4.equals((java.lang.Object) cell6);
        boolean boolean9 = cell6.isEmpty();
        ar.edu.unrc.game2048.Cell cell10 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int11 = cell10.getValue();
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        boolean boolean14 = cell10.equals((java.lang.Object) cell12);
        java.lang.String str15 = cell12.toString();
        boolean boolean16 = cell6.canMergeWith(cell12);
        boolean boolean17 = position2.equals((java.lang.Object) cell12);
        java.lang.String str18 = position2.toString();
        java.lang.String str19 = position2.toString();
        int int20 = position2.col;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "(-1, 10)" + "'", str18, "(-1, 10)");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "(-1, 10)" + "'", str19, "(-1, 10)");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 10 + "'", int20 == 10);
    }

    @Test
    public void test2057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2057");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board(8, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test2058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2058");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        int int6 = position2.row;
        int int7 = position2.row;
        java.lang.Integer[] intArray14 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList15 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList15, intArray14);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom17 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList15);
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom17);
        int int19 = board18.getScore();
        boolean boolean20 = board18.moveLeft();
        boolean boolean21 = board18.moveRight();
        boolean boolean22 = board18.hasEmptyCells();
        boolean boolean23 = position2.equals((java.lang.Object) boolean22);
        ar.edu.unrc.game2048.Board.Position position26 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.Integer[] intArray32 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList33 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean34 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList33, intArray32);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom35 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList33);
        ar.edu.unrc.game2048.Board board36 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom35);
        boolean boolean37 = board36.moveRight();
        java.lang.String str38 = board36.toString();
        java.lang.String str39 = board36.toString();
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board(board36);
        boolean boolean41 = position26.equals((java.lang.Object) board40);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet42 = board40.getEmptyPositions();
        boolean boolean43 = position2.equals((java.lang.Object) positionSet42);
        java.lang.String str44 = position2.toString();
        java.lang.Integer[] intArray51 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList52 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean53 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList52, intArray51);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom54 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList52);
        ar.edu.unrc.game2048.Board board55 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom54);
        boolean boolean56 = board55.moveUp();
        boolean boolean57 = board55.moveUp();
        boolean boolean58 = board55.hasEmptyCells();
        boolean boolean59 = board55.hasEmptyCells();
        boolean boolean60 = position2.equals((java.lang.Object) boolean59);
        java.lang.Integer[] intArray67 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList68 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean69 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList68, intArray67);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom70 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList68);
        ar.edu.unrc.game2048.Board board71 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom70);
        boolean boolean72 = board71.moveUp();
        boolean boolean73 = board71.moveUp();
        ar.edu.unrc.game2048.Cell cell74 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int75 = cell74.getValue();
        int int76 = cell74.getValue();
        boolean boolean77 = board71.equals((java.lang.Object) int76);
        boolean boolean78 = position2.equals((java.lang.Object) board71);
        int int79 = position2.row;
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2048 + "'", int6 == 2048);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2048 + "'", int7 == 2048);
        org.junit.Assert.assertNotNull(intArray14);
        org.junit.Assert.assertArrayEquals(intArray14, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(intArray32);
        org.junit.Assert.assertArrayEquals(intArray32, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str38, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str39, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(positionSet42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "(2048, 0)" + "'", str44, "(2048, 0)");
        org.junit.Assert.assertNotNull(intArray51);
        org.junit.Assert.assertArrayEquals(intArray51, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(intArray67);
        org.junit.Assert.assertArrayEquals(intArray67, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(cell74);
        org.junit.Assert.assertTrue("'" + int75 + "' != '" + 0 + "'", int75 == 0);
        org.junit.Assert.assertTrue("'" + int76 + "' != '" + 0 + "'", int76 == 0);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + 2048 + "'", int79 == 2048);
    }

    @Test
    public void test2059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2059");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        int int18 = board15.getSize();
        java.lang.Integer[] intArray25 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList26 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean27 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList26, intArray25);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom28 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList26);
        ar.edu.unrc.game2048.Board board29 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom28);
        boolean boolean30 = board29.moveRight();
        boolean boolean31 = board29.moveLeft();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet32 = board29.getEmptyPositions();
        int int33 = board29.getScore();
        boolean boolean34 = board29.moveRight();
        boolean boolean35 = board15.equals((java.lang.Object) board29);
        boolean boolean36 = board29.moveUp();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 4 + "'", int18 == 4);
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(positionSet32);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
    }

    @Test
    public void test2060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2060");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        int int3 = position2.row;
        int int4 = position2.row;
        java.lang.Integer[] intArray12 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList13 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean14 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList13, intArray12);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom15 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList13);
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom15);
        int int17 = deterministicRandom15.nextRandom();
        int int18 = deterministicRandom15.nextRandom();
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom15);
        boolean boolean20 = board19.moveUp();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet21 = board19.getEmptyPositions();
        boolean boolean22 = board19.moveLeft();
        boolean boolean23 = position2.equals((java.lang.Object) boolean22);
        int int24 = position2.col;
        int int25 = position2.row;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 32 + "'", int4 == 32);
        org.junit.Assert.assertNotNull(intArray12);
        org.junit.Assert.assertArrayEquals(intArray12, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 1 + "'", int17 == 1);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 10 + "'", int18 == 10);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(positionSet21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 100 + "'", int24 == 100);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 32 + "'", int25 == 32);
    }

    @Test
    public void test2061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2061");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int12 = deterministicRandom10.nextRandom();
        int int13 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board.Position position18 = new ar.edu.unrc.game2048.Board.Position((int) 'a', 0);
        int int19 = position18.col;
        int int20 = position18.row;
        java.lang.String str21 = position18.toString();
        java.lang.Integer[] intArray27 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList28 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean29 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList28, intArray27);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom30 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList28);
        ar.edu.unrc.game2048.Board board31 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom30);
        boolean boolean32 = board31.moveRight();
        java.lang.String str33 = board31.toString();
        java.lang.String str34 = board31.toString();
        ar.edu.unrc.game2048.Board board35 = new ar.edu.unrc.game2048.Board(board31);
        ar.edu.unrc.game2048.Board board36 = new ar.edu.unrc.game2048.Board(board35);
        boolean boolean37 = board36.moveRight();
        boolean boolean38 = board36.moveRight();
        ar.edu.unrc.game2048.Board board39 = new ar.edu.unrc.game2048.Board(board36);
        boolean boolean40 = position18.equals((java.lang.Object) board36);
        int int41 = position18.col;
        ar.edu.unrc.game2048.Board.Position position44 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray51 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList52 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean53 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList52, intArray51);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom54 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList52);
        ar.edu.unrc.game2048.Board board55 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom54);
        int int56 = deterministicRandom54.nextRandom();
        ar.edu.unrc.game2048.Board board57 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom54);
        boolean boolean58 = position44.equals((java.lang.Object) board57);
        int int59 = position44.col;
        int int60 = position44.col;
        int int61 = position44.row;
        int int62 = position44.row;
        java.lang.String str63 = position44.toString();
        boolean boolean64 = position18.equals((java.lang.Object) str63);
        boolean boolean65 = board15.equals((java.lang.Object) boolean64);
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 97 + "'", int20 == 97);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "(97, 0)" + "'", str21, "(97, 0)");
        org.junit.Assert.assertNotNull(intArray27);
        org.junit.Assert.assertArrayEquals(intArray27, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str33, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str34, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertNotNull(intArray51);
        org.junit.Assert.assertArrayEquals(intArray51, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 1 + "'", int56 == 1);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 100 + "'", int59 == 100);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 100 + "'", int60 == 100);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 32 + "'", int61 == 32);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 32 + "'", int62 == 32);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "(32, 100)" + "'", str63, "(32, 100)");
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
    }

    @Test
    public void test2062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2062");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(10, 1);
        int int3 = position2.col;
        int int4 = position2.row;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
    }

    @Test
    public void test2063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2063");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        boolean boolean18 = board15.hasEmptyCells();
        ar.edu.unrc.game2048.Cell cell21 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int22 = cell21.getValue();
        ar.edu.unrc.game2048.Cell cell23 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        boolean boolean25 = cell21.equals((java.lang.Object) cell23);
        boolean boolean26 = cell23.isEmpty();
        ar.edu.unrc.game2048.Cell cell27 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int28 = cell27.getValue();
        ar.edu.unrc.game2048.Cell cell29 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str30 = cell29.toString();
        boolean boolean31 = cell27.equals((java.lang.Object) cell29);
        java.lang.String str32 = cell29.toString();
        boolean boolean33 = cell23.canMergeWith(cell29);
        ar.edu.unrc.game2048.Cell cell34 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int35 = cell34.getValue();
        boolean boolean36 = cell23.canMergeWith(cell34);
        java.lang.Integer[] intArray43 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList44 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean45 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList44, intArray43);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom46 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList44);
        ar.edu.unrc.game2048.Board board47 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom46);
        boolean boolean48 = board47.moveLeft();
        boolean boolean49 = cell23.equals((java.lang.Object) boolean48);
        boolean boolean51 = cell23.equals((java.lang.Object) 1);
        ar.edu.unrc.game2048.Cell cell52 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int53 = cell52.getValue();
        ar.edu.unrc.game2048.Board.Position position56 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str57 = position56.toString();
        boolean boolean58 = cell52.equals((java.lang.Object) str57);
        ar.edu.unrc.game2048.Cell cell59 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int60 = cell59.getValue();
        ar.edu.unrc.game2048.Cell cell61 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str62 = cell61.toString();
        boolean boolean63 = cell59.equals((java.lang.Object) cell61);
        int int64 = cell61.getValue();
        ar.edu.unrc.game2048.Cell cell65 = null;
        boolean boolean66 = cell61.canMergeWith(cell65);
        boolean boolean67 = cell52.canMergeWith(cell61);
        ar.edu.unrc.game2048.Cell cell68 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int69 = cell68.getValue();
        ar.edu.unrc.game2048.Board.Position position72 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str73 = position72.toString();
        boolean boolean74 = cell68.equals((java.lang.Object) str73);
        boolean boolean75 = cell68.isEmpty();
        boolean boolean76 = cell68.isEmpty();
        java.lang.Object obj77 = new java.lang.Object();
        boolean boolean78 = cell68.equals(obj77);
        ar.edu.unrc.game2048.Cell cell79 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int80 = cell79.getValue();
        ar.edu.unrc.game2048.Cell cell81 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str82 = cell81.toString();
        boolean boolean83 = cell79.equals((java.lang.Object) cell81);
        boolean boolean84 = cell81.isEmpty();
        boolean boolean85 = cell81.isEmpty();
        int int86 = cell81.getValue();
        boolean boolean87 = cell68.canMergeWith(cell81);
        boolean boolean88 = cell81.isEmpty();
        boolean boolean89 = cell61.canMergeWith(cell81);
        boolean boolean90 = cell23.canMergeWith(cell81);
        java.lang.String str91 = cell81.toString();
        // The following exception was thrown during execution in test generation
        try {
            board15.setCell((-1), (int) (short) 0, cell81);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(intArray43);
        org.junit.Assert.assertArrayEquals(intArray43, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 0 + "'", int53 == 0);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "(2048, 0)" + "'", str57, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 0 + "'", int60 == 0);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + int64 + "' != '" + 0 + "'", int64 == 0);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertTrue("'" + int69 + "' != '" + 0 + "'", int69 == 0);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "(2048, 0)" + "'", str73, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertNotNull(cell79);
        org.junit.Assert.assertTrue("'" + int80 + "' != '" + 0 + "'", int80 == 0);
        org.junit.Assert.assertNotNull(cell81);
        org.junit.Assert.assertEquals("'" + str82 + "' != '" + "." + "'", str82, ".");
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + true + "'", boolean83 == true);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + true + "'", boolean84 == true);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertTrue("'" + int86 + "' != '" + 0 + "'", int86 == 0);
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + true + "'", boolean88 == true);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + false + "'", boolean89 == false);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + false + "'", boolean90 == false);
        org.junit.Assert.assertEquals("'" + str91 + "' != '" + "." + "'", str91, ".");
    }

    @Test
    public void test2064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2064");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        int int2 = cell0.getValue();
        boolean boolean3 = cell0.isEmpty();
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.Cell cell5 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int6 = cell5.getValue();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell5.equals((java.lang.Object) cell7);
        ar.edu.unrc.game2048.Cell cell10 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int11 = cell10.getValue();
        int int12 = cell10.getValue();
        boolean boolean13 = cell10.isEmpty();
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        ar.edu.unrc.game2048.Cell cell16 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        ar.edu.unrc.game2048.Cell cell18 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean19 = cell16.canMergeWith(cell18);
        boolean boolean20 = cell14.canMergeWith(cell16);
        boolean boolean21 = cell10.canMergeWith(cell14);
        int int22 = cell14.getValue();
        ar.edu.unrc.game2048.Cell cell24 = new ar.edu.unrc.game2048.Cell(32);
        int int25 = cell24.getValue();
        boolean boolean26 = cell14.canMergeWith(cell24);
        boolean boolean27 = cell7.canMergeWith(cell24);
        ar.edu.unrc.game2048.Cell cell28 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int29 = cell28.getValue();
        ar.edu.unrc.game2048.Cell cell30 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        boolean boolean32 = cell28.equals((java.lang.Object) cell30);
        boolean boolean33 = cell30.isEmpty();
        ar.edu.unrc.game2048.Cell cell34 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int35 = cell34.getValue();
        ar.edu.unrc.game2048.Cell cell36 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str37 = cell36.toString();
        boolean boolean38 = cell34.equals((java.lang.Object) cell36);
        java.lang.String str39 = cell36.toString();
        boolean boolean40 = cell30.canMergeWith(cell36);
        ar.edu.unrc.game2048.Cell cell41 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int42 = cell41.getValue();
        boolean boolean43 = cell30.canMergeWith(cell41);
        ar.edu.unrc.game2048.Cell cell44 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int45 = cell44.getValue();
        boolean boolean46 = cell30.canMergeWith(cell44);
        boolean boolean47 = cell24.canMergeWith(cell44);
        boolean boolean48 = cell0.canMergeWith(cell44);
        ar.edu.unrc.game2048.Cell cell49 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str50 = cell49.toString();
        ar.edu.unrc.game2048.Cell cell51 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean52 = cell49.canMergeWith(cell51);
        ar.edu.unrc.game2048.Cell cell53 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int54 = cell53.getValue();
        ar.edu.unrc.game2048.Cell cell55 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str56 = cell55.toString();
        boolean boolean57 = cell53.equals((java.lang.Object) cell55);
        java.lang.String str58 = cell55.toString();
        boolean boolean59 = cell55.isEmpty();
        boolean boolean60 = cell51.canMergeWith(cell55);
        boolean boolean61 = cell0.canMergeWith(cell51);
        java.lang.Integer[] intArray67 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList68 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean69 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList68, intArray67);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom70 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList68);
        ar.edu.unrc.game2048.Board board71 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom70);
        boolean boolean72 = board71.hasEmptyCells();
        boolean boolean73 = board71.isFull();
        boolean boolean74 = board71.moveUp();
        ar.edu.unrc.game2048.Cell cell75 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str76 = cell75.toString();
        ar.edu.unrc.game2048.Cell cell77 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean78 = cell75.canMergeWith(cell77);
        boolean boolean79 = board71.equals((java.lang.Object) cell77);
        ar.edu.unrc.game2048.Cell cell82 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int83 = cell82.getValue();
        int int84 = cell82.getValue();
        boolean boolean85 = cell82.isEmpty();
        ar.edu.unrc.game2048.Cell cell86 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str87 = cell86.toString();
        ar.edu.unrc.game2048.Cell cell88 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str89 = cell88.toString();
        ar.edu.unrc.game2048.Cell cell90 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean91 = cell88.canMergeWith(cell90);
        boolean boolean92 = cell86.canMergeWith(cell88);
        boolean boolean93 = cell82.canMergeWith(cell86);
        board71.setCell(0, (int) (short) 0, cell82);
        int int95 = cell82.getValue();
        boolean boolean96 = cell82.isEmpty();
        boolean boolean97 = cell51.equals((java.lang.Object) boolean96);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 32 + "'", int25 == 32);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + 0 + "'", int54 == 0);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertNotNull(intArray67);
        org.junit.Assert.assertArrayEquals(intArray67, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "." + "'", str76, ".");
        org.junit.Assert.assertNotNull(cell77);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertNotNull(cell82);
        org.junit.Assert.assertTrue("'" + int83 + "' != '" + 0 + "'", int83 == 0);
        org.junit.Assert.assertTrue("'" + int84 + "' != '" + 0 + "'", int84 == 0);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(cell86);
        org.junit.Assert.assertEquals("'" + str87 + "' != '" + "." + "'", str87, ".");
        org.junit.Assert.assertNotNull(cell88);
        org.junit.Assert.assertEquals("'" + str89 + "' != '" + "." + "'", str89, ".");
        org.junit.Assert.assertNotNull(cell90);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + false + "'", boolean92 == false);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + false + "'", boolean93 == false);
        org.junit.Assert.assertTrue("'" + int95 + "' != '" + 0 + "'", int95 == 0);
        org.junit.Assert.assertTrue("'" + boolean96 + "' != '" + true + "'", boolean96 == true);
        org.junit.Assert.assertTrue("'" + boolean97 + "' != '" + false + "'", boolean97 == false);
    }

    @Test
    public void test2065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2065");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        int int3 = position2.row;
        java.lang.String str4 = position2.toString();
        int int5 = position2.col;
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int7 = cell6.getValue();
        ar.edu.unrc.game2048.Board.Position position10 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str11 = position10.toString();
        boolean boolean12 = cell6.equals((java.lang.Object) str11);
        boolean boolean13 = position2.equals((java.lang.Object) cell6);
        int int14 = position2.row;
        java.lang.String str15 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 32 + "'", int3 == 32);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "(32, 100)" + "'", str4, "(32, 100)");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "(2048, 0)" + "'", str11, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 32 + "'", int14 == 32);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(32, 100)" + "'", str15, "(32, 100)");
    }

    @Test
    public void test2066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2066");
        ar.edu.unrc.game2048.Cell cell1 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int2 = cell1.getValue();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        boolean boolean5 = cell1.equals((java.lang.Object) cell3);
        boolean boolean6 = cell3.isEmpty();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int8 = cell7.getValue();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) cell9);
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell3.canMergeWith(cell14);
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board27.moveLeft();
        boolean boolean29 = cell3.equals((java.lang.Object) boolean28);
        java.lang.Integer[] intArray36 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList37 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean38 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList37, intArray36);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom39 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList37);
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int41 = deterministicRandom39.nextRandom();
        int int42 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board43 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean44 = cell3.equals((java.lang.Object) deterministicRandom39);
        ar.edu.unrc.game2048.Board board45 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean46 = board45.moveRight();
        int int47 = board45.getScore();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet48 = board45.getEmptyPositions();
        int int49 = board45.getSize();
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 1 + "'", int41 == 1);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(positionSet48);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 32 + "'", int49 == 32);
    }

    @Test
    public void test2067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2067");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((int) '#', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean13 = board12.moveRight();
        ar.edu.unrc.game2048.Cell cell16 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int17 = cell16.getValue();
        ar.edu.unrc.game2048.Cell cell18 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        boolean boolean20 = cell16.equals((java.lang.Object) cell18);
        boolean boolean21 = cell18.isEmpty();
        board12.setCell((int) (byte) 0, 0, cell18);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test2068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2068");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell2.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        ar.edu.unrc.game2048.Cell cell11 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean12 = cell9.canMergeWith(cell11);
        boolean boolean13 = cell7.canMergeWith(cell9);
        java.lang.String str14 = cell9.toString();
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        ar.edu.unrc.game2048.Cell cell17 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean18 = cell15.canMergeWith(cell17);
        java.lang.String str19 = cell15.toString();
        boolean boolean20 = cell9.canMergeWith(cell15);
        boolean boolean21 = cell0.canMergeWith(cell9);
        int int22 = cell9.getValue();
        boolean boolean23 = cell9.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test2069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2069");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.lang.String str11 = board9.toString();
        java.lang.String str12 = board9.toString();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board9);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(board13);
        boolean boolean15 = board14.moveRight();
        boolean boolean16 = board14.moveRight();
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board(board14);
        boolean boolean18 = board14.moveRight();
        int int19 = board14.getSize();
        boolean boolean20 = board14.moveRight();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet21 = board14.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 4 + "'", int19 == 4);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(positionSet21);
    }

    @Test
    public void test2070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2070");
        ar.edu.unrc.game2048.Cell cell1 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int2 = cell1.getValue();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        boolean boolean5 = cell1.equals((java.lang.Object) cell3);
        boolean boolean6 = cell3.isEmpty();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int8 = cell7.getValue();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) cell9);
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell3.canMergeWith(cell14);
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board27.moveLeft();
        boolean boolean29 = cell3.equals((java.lang.Object) boolean28);
        java.lang.Integer[] intArray36 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList37 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean38 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList37, intArray36);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom39 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList37);
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int41 = deterministicRandom39.nextRandom();
        int int42 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board43 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean44 = cell3.equals((java.lang.Object) deterministicRandom39);
        ar.edu.unrc.game2048.Board board45 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        ar.edu.unrc.game2048.Board board46 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        ar.edu.unrc.game2048.Board board47 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        ar.edu.unrc.game2048.Board board48 = new ar.edu.unrc.game2048.Board(board47);
        boolean boolean49 = board47.moveRight();
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 1 + "'", int41 == 1);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
    }

    @Test
    public void test2071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2071");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int11 = deterministicRandom9.nextRandom();
        int int12 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        ar.edu.unrc.game2048.Board board23 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom22);
        boolean boolean24 = board23.hasEmptyCells();
        boolean boolean25 = board23.moveRight();
        boolean boolean26 = board13.equals((java.lang.Object) board23);
        ar.edu.unrc.game2048.Cell cell29 = board23.getCell((int) (short) 1, 0);
        ar.edu.unrc.game2048.Board board30 = new ar.edu.unrc.game2048.Board(board23);
        int int31 = board23.getSize();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 4 + "'", int31 == 4);
    }

    @Test
    public void test2072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2072");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) cell2);
        boolean boolean5 = cell2.isEmpty();
        boolean boolean6 = cell2.isEmpty();
        ar.edu.unrc.game2048.Board.Position position9 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean11 = position9.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int12 = position9.col;
        int int13 = position9.row;
        boolean boolean14 = cell2.equals((java.lang.Object) position9);
        java.lang.String str15 = position9.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 2048 + "'", int13 == 2048);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "(2048, 0)" + "'", str15, "(2048, 0)");
    }

    @Test
    public void test2073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2073");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.lang.String str11 = board9.toString();
        java.lang.String str12 = board9.toString();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board9);
        int int14 = board9.getScore();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean16 = board15.hasEmptyCells();
        java.lang.String str17 = board15.toString();
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board(board15);
        int int19 = board15.getSize();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str17, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 4 + "'", int19 == 4);
    }

    @Test
    public void test2074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2074");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveUp();
        boolean boolean12 = board10.moveUp();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board10);
        boolean boolean14 = board13.hasEmptyCells();
        boolean boolean15 = board13.isFull();
        boolean boolean16 = board13.isFull();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test2075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2075");
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        int int15 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board((int) 'a', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int18 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board(4, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board(8, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board21 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 1 + "'", int18 == 1);
    }

    @Test
    public void test2076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2076");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        boolean boolean11 = board9.isFull();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet12 = board9.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(positionSet12);
    }

    @Test
    public void test2077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2077");
        ar.edu.unrc.game2048.Cell cell1 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int2 = cell1.getValue();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        boolean boolean5 = cell1.equals((java.lang.Object) cell3);
        boolean boolean6 = cell3.isEmpty();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int8 = cell7.getValue();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) cell9);
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell3.canMergeWith(cell14);
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board27.moveLeft();
        boolean boolean29 = cell3.equals((java.lang.Object) boolean28);
        java.lang.Integer[] intArray36 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList37 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean38 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList37, intArray36);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom39 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList37);
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int41 = deterministicRandom39.nextRandom();
        int int42 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board43 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean44 = cell3.equals((java.lang.Object) deterministicRandom39);
        ar.edu.unrc.game2048.Board board45 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean46 = board45.moveRight();
        ar.edu.unrc.game2048.Cell cell49 = board45.getCell(10, 4);
        java.lang.String str50 = cell49.toString();
        java.lang.Integer[] intArray57 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList58 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean59 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList58, intArray57);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom60 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList58);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom61 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList58);
        int int62 = deterministicRandom61.nextRandom();
        ar.edu.unrc.game2048.Board board63 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom61);
        ar.edu.unrc.game2048.Board board64 = new ar.edu.unrc.game2048.Board(1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom61);
        ar.edu.unrc.game2048.Board board65 = new ar.edu.unrc.game2048.Board(board64);
        boolean boolean66 = cell49.equals((java.lang.Object) board65);
        java.lang.String str67 = cell49.toString();
        boolean boolean68 = cell49.isEmpty();
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 1 + "'", int41 == 1);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertNotNull(intArray57);
        org.junit.Assert.assertArrayEquals(intArray57, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 100 + "'", int62 == 100);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
    }

    @Test
    public void test2078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2078");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Cell cell16 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int17 = cell16.getValue();
        java.lang.String str18 = cell16.toString();
        ar.edu.unrc.game2048.Cell cell19 = null;
        boolean boolean20 = cell16.canMergeWith(cell19);
        // The following exception was thrown during execution in test generation
        try {
            board13.setCell((int) (byte) -1, 0, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (-1, 0) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test2079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2079");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        int int4 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test2080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2080");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int12 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean15 = board14.moveDown();
        boolean boolean16 = board14.moveDown();
        java.lang.String str17 = board14.toString();
        java.lang.Class<?> wildcardClass18 = board14.getClass();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|    2|    2|\n+-----+-----+-----+-----+\n" + "'", str17, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|    2|    2|\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test2081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2081");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        int int3 = position2.row;
        int int4 = position2.row;
        java.lang.String str5 = position2.toString();
        int int6 = position2.col;
        int int7 = position2.row;
        int int8 = position2.row;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2048 + "'", int3 == 2048);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2048 + "'", int4 == 2048);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(2048, 0)" + "'", str5, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2048 + "'", int7 == 2048);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2048 + "'", int8 == 2048);
    }

    @Test
    public void test2082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2082");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int12 = deterministicRandom10.nextRandom();
        int int13 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(32, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        boolean boolean15 = board14.isFull();
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test2083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2083");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.hasEmptyCells();
        boolean boolean13 = board10.moveLeft();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(board10);
        int int15 = board10.getScore();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(board10);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test2084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2084");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        int int2 = cell0.getValue();
        boolean boolean3 = cell0.isEmpty();
        int int4 = cell0.getValue();
        java.lang.String str5 = cell0.toString();
        int int6 = cell0.getValue();
        java.lang.String str7 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
    }

    @Test
    public void test2085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2085");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (short) 10);
        int int3 = position2.col;
        int int4 = position2.col;
        int int5 = position2.col;
        java.lang.Class<?> wildcardClass6 = position2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 10 + "'", int3 == 10);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 10 + "'", int4 == 10);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test2086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2086");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean11 = board9.isFull();
        boolean boolean12 = board9.moveRight();
        java.lang.String str13 = board9.toString();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str13, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test2087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2087");
        java.lang.Integer[] intArray2 = new java.lang.Integer[] { (-1) };
        java.util.ArrayList<java.lang.Integer> intList3 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean4 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList3, intArray2);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom5 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList3);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom6 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList3);
        ar.edu.unrc.game2048.Board board7 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom6);
        boolean boolean8 = board7.hasEmptyCells();
        org.junit.Assert.assertNotNull(intArray2);
        org.junit.Assert.assertArrayEquals(intArray2, new java.lang.Integer[] { (-1) });
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test2088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2088");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        int int18 = board15.getSize();
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board(board15);
        boolean boolean20 = board19.moveUp();
        java.lang.Class<?> wildcardClass21 = board19.getClass();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 4 + "'", int18 == 4);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test2089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2089");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        java.lang.String str5 = cell0.toString();
        java.lang.String str6 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test2090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2090");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet13 = board10.getEmptyPositions();
        boolean boolean14 = board10.moveUp();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test2091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2091");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.lang.String str11 = board9.toString();
        java.lang.String str12 = board9.toString();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board9);
        int int14 = board13.getScore();
        int int15 = board13.getScore();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test2092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2092");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveLeft();
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        ar.edu.unrc.game2048.Board board23 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom22);
        boolean boolean24 = board23.hasEmptyCells();
        boolean boolean26 = board23.equals((java.lang.Object) (short) 1);
        int int27 = board23.getScore();
        java.lang.Integer[] intArray33 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList34 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean35 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList34, intArray33);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom36 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList34);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom37 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList34);
        ar.edu.unrc.game2048.Board board38 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom37);
        boolean boolean39 = board23.equals((java.lang.Object) deterministicRandom37);
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom37);
        ar.edu.unrc.game2048.Cell cell41 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str42 = cell41.toString();
        ar.edu.unrc.game2048.Cell cell43 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean44 = cell41.canMergeWith(cell43);
        ar.edu.unrc.game2048.Board.Position position47 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray54 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList55 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean56 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList55, intArray54);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom57 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList55);
        ar.edu.unrc.game2048.Board board58 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom57);
        int int59 = deterministicRandom57.nextRandom();
        ar.edu.unrc.game2048.Board board60 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom57);
        boolean boolean61 = position47.equals((java.lang.Object) board60);
        int int62 = board60.getSize();
        ar.edu.unrc.game2048.Board board63 = new ar.edu.unrc.game2048.Board(board60);
        boolean boolean64 = cell41.equals((java.lang.Object) board63);
        boolean boolean65 = board40.equals((java.lang.Object) cell41);
        board10.setCell((int) (byte) 0, (int) (byte) 0, cell41);
        ar.edu.unrc.game2048.Cell cell67 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int68 = cell67.getValue();
        ar.edu.unrc.game2048.Cell cell69 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str70 = cell69.toString();
        boolean boolean71 = cell67.equals((java.lang.Object) cell69);
        boolean boolean72 = cell69.isEmpty();
        ar.edu.unrc.game2048.Cell cell73 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int74 = cell73.getValue();
        ar.edu.unrc.game2048.Cell cell75 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str76 = cell75.toString();
        boolean boolean77 = cell73.equals((java.lang.Object) cell75);
        java.lang.String str78 = cell75.toString();
        boolean boolean79 = cell69.canMergeWith(cell75);
        boolean boolean80 = cell75.isEmpty();
        java.lang.String str81 = cell75.toString();
        boolean boolean82 = cell41.canMergeWith(cell75);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(intArray33);
        org.junit.Assert.assertArrayEquals(intArray33, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(intArray54);
        org.junit.Assert.assertArrayEquals(intArray54, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 1 + "'", int59 == 1);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 4 + "'", int62 == 4);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + int68 + "' != '" + 0 + "'", int68 == 0);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "." + "'", str70, ".");
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertNotNull(cell73);
        org.junit.Assert.assertTrue("'" + int74 + "' != '" + 0 + "'", int74 == 0);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "." + "'", str76, ".");
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + true + "'", boolean77 == true);
        org.junit.Assert.assertEquals("'" + str78 + "' != '" + "." + "'", str78, ".");
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + true + "'", boolean80 == true);
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "." + "'", str81, ".");
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
    }

    @Test
    public void test2093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2093");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((int) (byte) 100, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        java.lang.Class<?> wildcardClass13 = board12.getClass();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test2094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2094");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.hasEmptyCells();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board10);
        boolean boolean14 = board13.moveRight();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test2095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2095");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (short) 0, (int) (byte) 1);
        ar.edu.unrc.game2048.Board.Position position5 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean7 = position5.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        java.lang.String str8 = position5.toString();
        java.lang.Integer[] intArray14 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList15 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList15, intArray14);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom17 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList15);
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom17);
        boolean boolean19 = position5.equals((java.lang.Object) deterministicRandom17);
        java.lang.Class<?> wildcardClass20 = deterministicRandom17.getClass();
        boolean boolean21 = position2.equals((java.lang.Object) wildcardClass20);
        int int22 = position2.row;
        java.lang.String str23 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(2048, 0)" + "'", str8, "(2048, 0)");
        org.junit.Assert.assertNotNull(intArray14);
        org.junit.Assert.assertArrayEquals(intArray14, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(wildcardClass20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "(0, 1)" + "'", str23, "(0, 1)");
    }

    @Test
    public void test2096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2096");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int12 = deterministicRandom10.nextRandom();
        int int13 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(32, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board(board14);
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy16 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean17 = board15.move(moveStrategy16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
    }

    @Test
    public void test2097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2097");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.lang.String str11 = board9.toString();
        java.lang.String str12 = board9.toString();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board9);
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        boolean boolean23 = board9.equals((java.lang.Object) deterministicRandom22);
        int int24 = deterministicRandom22.nextRandom();
        int int25 = deterministicRandom22.nextRandom();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 100 + "'", int24 == 100);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 1 + "'", int25 == 1);
    }

    @Test
    public void test2098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2098");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean16 = position2.equals((java.lang.Object) board15);
        int int17 = position2.col;
        int int18 = position2.col;
        int int19 = position2.col;
        ar.edu.unrc.game2048.Board.Position position22 = new ar.edu.unrc.game2048.Board.Position(4, (int) ' ');
        java.lang.Integer[] intArray28 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList29 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean30 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList29, intArray28);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom31 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList29);
        ar.edu.unrc.game2048.Board board32 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom31);
        boolean boolean33 = board32.moveRight();
        java.lang.Class<?> wildcardClass34 = board32.getClass();
        boolean boolean35 = position22.equals((java.lang.Object) board32);
        boolean boolean36 = position2.equals((java.lang.Object) boolean35);
        int int37 = position2.col;
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 100 + "'", int17 == 100);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 100 + "'", int18 == 100);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 100 + "'", int19 == 100);
        org.junit.Assert.assertNotNull(intArray28);
        org.junit.Assert.assertArrayEquals(intArray28, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(wildcardClass34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 100 + "'", int37 == 100);
    }

    @Test
    public void test2099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2099");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        int int11 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board(35, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
    }

    @Test
    public void test2100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2100");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (byte) 100, (-1));
        int int3 = position2.col;
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
    }

    @Test
    public void test2101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2101");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet11 = board9.getEmptyPositions();
        java.lang.String str12 = board9.toString();
        boolean boolean13 = board9.moveDown();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(board9);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board(board14);
        java.lang.Object obj16 = null;
        boolean boolean17 = board14.equals(obj16);
        boolean boolean18 = board14.hasEmptyCells();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test2102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2102");
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board(1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean20 = board19.isFull();
        boolean boolean21 = board19.moveUp();
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test2103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2103");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean11 = board9.isFull();
        boolean boolean12 = board9.moveRight();
        int int13 = board9.getScore();
        int int14 = board9.getScore();
        java.lang.Integer[] intArray21 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList22 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean23 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList22, intArray21);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom24 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList22);
        ar.edu.unrc.game2048.Board board25 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom24);
        boolean boolean26 = board25.moveRight();
        boolean boolean27 = board25.hasEmptyCells();
        boolean boolean28 = board25.moveLeft();
        ar.edu.unrc.game2048.Board board29 = new ar.edu.unrc.game2048.Board(board25);
        boolean boolean30 = board9.equals((java.lang.Object) board25);
        boolean boolean31 = board25.isFull();
        ar.edu.unrc.game2048.Board board32 = new ar.edu.unrc.game2048.Board(board25);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(intArray21);
        org.junit.Assert.assertArrayEquals(intArray21, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
    }

    @Test
    public void test2104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2104");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        int int6 = position2.row;
        ar.edu.unrc.game2048.Board.Position position9 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray16 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList17 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean18 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList17, intArray16);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom19 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList17);
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom19);
        int int21 = deterministicRandom19.nextRandom();
        ar.edu.unrc.game2048.Board board22 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom19);
        boolean boolean23 = position9.equals((java.lang.Object) board22);
        int int24 = board22.getSize();
        int int25 = board22.getSize();
        boolean boolean26 = board22.moveUp();
        java.lang.String str27 = board22.toString();
        boolean boolean28 = position2.equals((java.lang.Object) board22);
        ar.edu.unrc.game2048.Board.Position position31 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean33 = position31.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int34 = position31.col;
        java.lang.Integer[] intArray40 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList41 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean42 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList41, intArray40);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom43 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList41);
        ar.edu.unrc.game2048.Board board44 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom43);
        boolean boolean45 = board44.moveRight();
        boolean boolean46 = position31.equals((java.lang.Object) board44);
        int int47 = board44.getSize();
        java.lang.Integer[] intArray54 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList55 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean56 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList55, intArray54);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom57 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList55);
        ar.edu.unrc.game2048.Board board58 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom57);
        boolean boolean59 = board58.moveRight();
        boolean boolean60 = board58.moveLeft();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet61 = board58.getEmptyPositions();
        int int62 = board58.getScore();
        boolean boolean63 = board58.moveRight();
        boolean boolean64 = board44.equals((java.lang.Object) board58);
        boolean boolean65 = board58.hasEmptyCells();
        boolean boolean66 = board22.equals((java.lang.Object) boolean65);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet67 = board22.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2048 + "'", int6 == 2048);
        org.junit.Assert.assertNotNull(intArray16);
        org.junit.Assert.assertArrayEquals(intArray16, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 1 + "'", int21 == 1);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 4 + "'", int24 == 4);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 4 + "'", int25 == 4);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |    2|    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str27, "Score: 0\n+-----+-----+-----+-----+\n|     |     |    2|    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertNotNull(intArray40);
        org.junit.Assert.assertArrayEquals(intArray40, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 4 + "'", int47 == 4);
        org.junit.Assert.assertNotNull(intArray54);
        org.junit.Assert.assertArrayEquals(intArray54, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(positionSet61);
        org.junit.Assert.assertTrue("'" + int62 + "' != '" + 0 + "'", int62 == 0);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(positionSet67);
    }

    @Test
    public void test2105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2105");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        boolean boolean18 = board15.hasEmptyCells();
        int int19 = board15.getSize();
        ar.edu.unrc.game2048.Cell cell22 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        ar.edu.unrc.game2048.Cell cell24 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        ar.edu.unrc.game2048.Cell cell26 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean27 = cell24.canMergeWith(cell26);
        boolean boolean28 = cell22.canMergeWith(cell24);
        ar.edu.unrc.game2048.Cell cell29 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str30 = cell29.toString();
        ar.edu.unrc.game2048.Cell cell31 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        ar.edu.unrc.game2048.Cell cell33 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean34 = cell31.canMergeWith(cell33);
        boolean boolean35 = cell29.canMergeWith(cell31);
        java.lang.String str36 = cell31.toString();
        ar.edu.unrc.game2048.Cell cell37 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str38 = cell37.toString();
        ar.edu.unrc.game2048.Cell cell39 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean40 = cell37.canMergeWith(cell39);
        java.lang.String str41 = cell37.toString();
        boolean boolean42 = cell31.canMergeWith(cell37);
        boolean boolean43 = cell22.canMergeWith(cell31);
        board15.setCell((int) (byte) 1, (int) (byte) 0, cell31);
        boolean boolean45 = board15.moveLeft();
        boolean boolean46 = board15.isFull();
        int int47 = board15.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 4 + "'", int19 == 4);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 4 + "'", int47 == 4);
    }

    @Test
    public void test2106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2106");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.lang.String str11 = board9.toString();
        java.lang.String str12 = board9.toString();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean14 = board13.hasEmptyCells();
        java.lang.String str15 = board13.toString();
        int int16 = board13.getScore();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell19 = board13.getCell(32, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (32, -1) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test2107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2107");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', 0);
        int int3 = position2.col;
        int int4 = position2.row;
        java.lang.String str5 = position2.toString();
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        java.lang.String str17 = board15.toString();
        java.lang.String str18 = board15.toString();
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board(board15);
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board(board19);
        boolean boolean21 = board20.moveRight();
        boolean boolean22 = board20.moveRight();
        ar.edu.unrc.game2048.Board board23 = new ar.edu.unrc.game2048.Board(board20);
        boolean boolean24 = position2.equals((java.lang.Object) board20);
        int int25 = position2.col;
        ar.edu.unrc.game2048.Board.Position position28 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray35 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList36 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean37 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList36, intArray35);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom38 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList36);
        ar.edu.unrc.game2048.Board board39 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom38);
        int int40 = deterministicRandom38.nextRandom();
        ar.edu.unrc.game2048.Board board41 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom38);
        boolean boolean42 = position28.equals((java.lang.Object) board41);
        int int43 = position28.col;
        int int44 = position28.col;
        int int45 = position28.row;
        int int46 = position28.row;
        java.lang.String str47 = position28.toString();
        boolean boolean48 = position2.equals((java.lang.Object) str47);
        ar.edu.unrc.game2048.Board.Position position51 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (short) 10);
        int int52 = position51.row;
        ar.edu.unrc.game2048.Cell cell53 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int54 = cell53.getValue();
        ar.edu.unrc.game2048.Cell cell55 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str56 = cell55.toString();
        boolean boolean57 = cell53.equals((java.lang.Object) cell55);
        boolean boolean58 = cell55.isEmpty();
        ar.edu.unrc.game2048.Cell cell59 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int60 = cell59.getValue();
        ar.edu.unrc.game2048.Cell cell61 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str62 = cell61.toString();
        boolean boolean63 = cell59.equals((java.lang.Object) cell61);
        java.lang.String str64 = cell61.toString();
        boolean boolean65 = cell55.canMergeWith(cell61);
        boolean boolean66 = position51.equals((java.lang.Object) cell61);
        java.lang.Integer[] intArray73 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList74 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean75 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList74, intArray73);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom76 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList74);
        ar.edu.unrc.game2048.Board board77 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom76);
        boolean boolean78 = board77.moveUp();
        int int79 = board77.getScore();
        boolean boolean80 = cell61.equals((java.lang.Object) board77);
        int int81 = cell61.getValue();
        java.lang.String str82 = cell61.toString();
        boolean boolean83 = position2.equals((java.lang.Object) cell61);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 97 + "'", int4 == 97);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(97, 0)" + "'", str5, "(97, 0)");
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str17, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str18, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(intArray35);
        org.junit.Assert.assertArrayEquals(intArray35, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 1 + "'", int40 == 1);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 100 + "'", int43 == 100);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 100 + "'", int44 == 100);
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 32 + "'", int45 == 32);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 32 + "'", int46 == 32);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "(32, 100)" + "'", str47, "(32, 100)");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + (-1) + "'", int52 == (-1));
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + 0 + "'", int54 == 0);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + true + "'", boolean58 == true);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 0 + "'", int60 == 0);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "." + "'", str64, ".");
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(intArray73);
        org.junit.Assert.assertArrayEquals(intArray73, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + 0 + "'", int79 == 0);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertTrue("'" + int81 + "' != '" + 0 + "'", int81 == 0);
        org.junit.Assert.assertEquals("'" + str82 + "' != '" + "." + "'", str82, ".");
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
    }

    @Test
    public void test2108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2108");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((int) '#', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int17 = deterministicRandom9.nextRandom();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 10 + "'", int17 == 10);
    }

    @Test
    public void test2109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2109");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.hasEmptyCells();
        boolean boolean13 = board10.moveLeft();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(board10);
        int int15 = board10.getScore();
        ar.edu.unrc.game2048.Cell cell18 = board10.getCell(0, 0);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell18);
    }

    @Test
    public void test2110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2110");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        int int12 = board11.getScore();
        boolean boolean13 = board11.moveUp();
        boolean boolean14 = board11.moveLeft();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board11.getEmptyPositions();
        boolean boolean16 = board11.isFull();
        boolean boolean17 = board11.moveLeft();
        boolean boolean18 = board11.hasEmptyCells();
        java.lang.Integer[] intArray24 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList25 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean26 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList25, intArray24);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom27 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList25);
        ar.edu.unrc.game2048.Board board28 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom27);
        boolean boolean29 = board28.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet30 = board28.getEmptyPositions();
        boolean boolean31 = board11.equals((java.lang.Object) positionSet30);
        ar.edu.unrc.game2048.strategy.MoveStrategy moveStrategy32 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean33 = board11.move(moveStrategy32);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(intArray24);
        org.junit.Assert.assertArrayEquals(intArray24, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(positionSet30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test2111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2111");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (short) 10);
        int int3 = position2.row;
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int5 = cell4.getValue();
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        boolean boolean8 = cell4.equals((java.lang.Object) cell6);
        boolean boolean9 = cell6.isEmpty();
        ar.edu.unrc.game2048.Cell cell10 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int11 = cell10.getValue();
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        boolean boolean14 = cell10.equals((java.lang.Object) cell12);
        java.lang.String str15 = cell12.toString();
        boolean boolean16 = cell6.canMergeWith(cell12);
        boolean boolean17 = position2.equals((java.lang.Object) cell12);
        ar.edu.unrc.game2048.Board.Position position20 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean22 = position20.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int23 = position20.row;
        java.lang.String str24 = position20.toString();
        int int25 = position20.col;
        boolean boolean26 = position2.equals((java.lang.Object) position20);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + (-1) + "'", int3 == (-1));
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 2048 + "'", int23 == 2048);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "(2048, 0)" + "'", str24, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test2112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2112");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int12 = deterministicRandom10.nextRandom();
        int int13 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        boolean boolean15 = board14.moveUp();
        boolean boolean16 = board14.moveDown();
        boolean boolean17 = board14.moveUp();
        int int18 = board14.getScore();
        int int19 = board14.getScore();
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test2113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2113");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        int int12 = board11.getScore();
        boolean boolean13 = board11.moveUp();
        boolean boolean14 = board11.moveLeft();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board11.getEmptyPositions();
        boolean boolean16 = board11.isFull();
        boolean boolean17 = board11.moveLeft();
        boolean boolean18 = board11.hasEmptyCells();
        ar.edu.unrc.game2048.Board.Position position21 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean23 = position21.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int24 = position21.col;
        java.lang.Integer[] intArray30 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList31 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList31, intArray30);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom33 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList31);
        ar.edu.unrc.game2048.Board board34 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom33);
        boolean boolean35 = board34.moveRight();
        boolean boolean36 = position21.equals((java.lang.Object) board34);
        int int37 = board34.getSize();
        ar.edu.unrc.game2048.Board board38 = new ar.edu.unrc.game2048.Board(board34);
        boolean boolean39 = board38.moveDown();
        boolean boolean40 = board11.equals((java.lang.Object) board38);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(intArray30);
        org.junit.Assert.assertArrayEquals(intArray30, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 4 + "'", int37 == 4);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test2114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2114");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell0.canMergeWith(cell2);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.Cell cell5 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean8 = cell5.canMergeWith(cell7);
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int10 = cell9.getValue();
        ar.edu.unrc.game2048.Cell cell11 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        boolean boolean13 = cell9.equals((java.lang.Object) cell11);
        java.lang.String str14 = cell11.toString();
        boolean boolean15 = cell11.isEmpty();
        boolean boolean16 = cell7.canMergeWith(cell11);
        ar.edu.unrc.game2048.Cell cell18 = new ar.edu.unrc.game2048.Cell(4);
        boolean boolean19 = cell7.canMergeWith(cell18);
        ar.edu.unrc.game2048.Board.Position position22 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        int int23 = position22.row;
        boolean boolean24 = cell18.equals((java.lang.Object) int23);
        boolean boolean25 = cell0.canMergeWith(cell18);
        java.lang.Integer[] intArray31 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList32 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean33 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList32, intArray31);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom34 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList32);
        ar.edu.unrc.game2048.Board board35 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom34);
        boolean boolean36 = board35.hasEmptyCells();
        boolean boolean38 = board35.equals((java.lang.Object) (short) 1);
        int int39 = board35.getSize();
        boolean boolean40 = cell0.equals((java.lang.Object) board35);
        boolean boolean41 = board35.hasEmptyCells();
        boolean boolean42 = board35.moveRight();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 2048 + "'", int23 == 2048);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(intArray31);
        org.junit.Assert.assertArrayEquals(intArray31, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 4 + "'", int39 == 4);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
    }

    @Test
    public void test2115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2115");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        java.lang.String str12 = board10.toString();
        java.lang.String str13 = board10.toString();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(board10);
        boolean boolean15 = board14.hasEmptyCells();
        java.lang.String str16 = board14.toString();
        boolean boolean17 = board14.hasEmptyCells();
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom27 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board28 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom27);
        boolean boolean29 = board14.equals((java.lang.Object) deterministicRandom27);
        ar.edu.unrc.game2048.Board board30 = new ar.edu.unrc.game2048.Board((int) (short) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom27);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str13, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str16, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test2116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2116");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        int int3 = position2.row;
        int int4 = position2.row;
        java.lang.String str5 = position2.toString();
        java.lang.String str6 = position2.toString();
        int int7 = position2.row;
        int int8 = position2.row;
        java.lang.String str9 = position2.toString();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 2048 + "'", int3 == 2048);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 2048 + "'", int4 == 2048);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(2048, 0)" + "'", str5, "(2048, 0)");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "(2048, 0)" + "'", str6, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2048 + "'", int7 == 2048);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2048 + "'", int8 == 2048);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(2048, 0)" + "'", str9, "(2048, 0)");
    }

    @Test
    public void test2117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2117");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int14 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) '#', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int19 = deterministicRandom10.nextRandom();
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 100 + "'", int14 == 100);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 1 + "'", int19 == 1);
    }

    @Test
    public void test2118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2118");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        int int6 = position2.row;
        int int7 = position2.row;
        int int8 = position2.col;
        java.lang.String str9 = position2.toString();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2048 + "'", int6 == 2048);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 2048 + "'", int7 == 2048);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "(2048, 0)" + "'", str9, "(2048, 0)");
    }

    @Test
    public void test2119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2119");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        int int10 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int12 = deterministicRandom9.nextRandom();
        int int13 = deterministicRandom9.nextRandom();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 100 + "'", int10 == 100);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 100 + "'", int12 == 100);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 1 + "'", int13 == 1);
    }

    @Test
    public void test2120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2120");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.moveRight();
        boolean boolean14 = board10.equals((java.lang.Object) '4');
        boolean boolean15 = board10.moveDown();
        java.lang.String str16 = board10.toString();
        int int17 = board10.getScore();
        ar.edu.unrc.game2048.Board.Position position20 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.Integer[] intArray26 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList27 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean28 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList27, intArray26);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom29 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList27);
        ar.edu.unrc.game2048.Board board30 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom29);
        boolean boolean31 = board30.moveRight();
        java.lang.String str32 = board30.toString();
        java.lang.String str33 = board30.toString();
        ar.edu.unrc.game2048.Board board34 = new ar.edu.unrc.game2048.Board(board30);
        boolean boolean35 = position20.equals((java.lang.Object) board34);
        ar.edu.unrc.game2048.Board.Position position38 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (short) 10);
        boolean boolean39 = position20.equals((java.lang.Object) position38);
        int int40 = position38.col;
        java.lang.Integer[] intArray47 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList48 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean49 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList48, intArray47);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom50 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList48);
        ar.edu.unrc.game2048.Board board51 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom50);
        ar.edu.unrc.game2048.Board board52 = new ar.edu.unrc.game2048.Board(32, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom50);
        boolean boolean53 = position38.equals((java.lang.Object) 32);
        ar.edu.unrc.game2048.Board.Position position56 = new ar.edu.unrc.game2048.Board.Position((int) (short) 0, 0);
        boolean boolean57 = position38.equals((java.lang.Object) 0);
        java.lang.Integer[] intArray63 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList64 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean65 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList64, intArray63);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom66 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList64);
        ar.edu.unrc.game2048.Board board67 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom66);
        boolean boolean68 = board67.moveRight();
        java.lang.String str69 = board67.toString();
        java.lang.String str70 = board67.toString();
        ar.edu.unrc.game2048.Board board71 = new ar.edu.unrc.game2048.Board(board67);
        java.lang.String str72 = board67.toString();
        ar.edu.unrc.game2048.Board board73 = new ar.edu.unrc.game2048.Board(board67);
        ar.edu.unrc.game2048.Board.Position position76 = new ar.edu.unrc.game2048.Board.Position(4, 10);
        int int77 = position76.row;
        boolean boolean78 = board67.equals((java.lang.Object) position76);
        boolean boolean79 = position38.equals((java.lang.Object) board67);
        boolean boolean80 = board10.equals((java.lang.Object) board67);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Score: 0\n+-----+\n|    2|\n+-----+\n" + "'", str16, "Score: 0\n+-----+\n|    2|\n+-----+\n");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(intArray26);
        org.junit.Assert.assertArrayEquals(intArray26, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str32, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str33, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 10 + "'", int40 == 10);
        org.junit.Assert.assertNotNull(intArray47);
        org.junit.Assert.assertArrayEquals(intArray47, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(intArray63);
        org.junit.Assert.assertArrayEquals(intArray63, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str69, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str70, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str72, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 4 + "'", int77 == 4);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
    }

    @Test
    public void test2121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2121");
        ar.edu.unrc.game2048.Cell cell1 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int2 = cell1.getValue();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        boolean boolean5 = cell1.equals((java.lang.Object) cell3);
        boolean boolean6 = cell3.isEmpty();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int8 = cell7.getValue();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) cell9);
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell3.canMergeWith(cell14);
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board27.moveLeft();
        boolean boolean29 = cell3.equals((java.lang.Object) boolean28);
        java.lang.Integer[] intArray36 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList37 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean38 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList37, intArray36);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom39 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList37);
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int41 = deterministicRandom39.nextRandom();
        int int42 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board43 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean44 = cell3.equals((java.lang.Object) deterministicRandom39);
        ar.edu.unrc.game2048.Board board45 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet46 = board45.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell49 = board45.getCell((int) (short) 100, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (100, 100) is out of bounds for board size 32");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 1 + "'", int41 == 1);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(positionSet46);
    }

    @Test
    public void test2122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2122");
        ar.edu.unrc.game2048.Board.Position position4 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean6 = position4.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int7 = position4.col;
        int int8 = position4.row;
        int int9 = position4.row;
        boolean boolean11 = position4.equals((java.lang.Object) 32);
        java.lang.String str12 = position4.toString();
        java.lang.Integer[] intArray20 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList21 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList21, intArray20);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom23 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList21);
        ar.edu.unrc.game2048.Board board24 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom23);
        int int25 = deterministicRandom23.nextRandom();
        int int26 = deterministicRandom23.nextRandom();
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board(1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom23);
        int int28 = deterministicRandom23.nextRandom();
        boolean boolean29 = position4.equals((java.lang.Object) deterministicRandom23);
        ar.edu.unrc.game2048.Board board30 = new ar.edu.unrc.game2048.Board(100, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom23);
        ar.edu.unrc.game2048.Board board31 = new ar.edu.unrc.game2048.Board(100, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom23);
        int int32 = deterministicRandom23.nextRandom();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 2048 + "'", int8 == 2048);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 2048 + "'", int9 == 2048);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "(2048, 0)" + "'", str12, "(2048, 0)");
        org.junit.Assert.assertNotNull(intArray20);
        org.junit.Assert.assertArrayEquals(intArray20, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 1 + "'", int25 == 1);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 10 + "'", int26 == 10);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 1 + "'", int28 == 1);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 100 + "'", int32 == 100);
    }

    @Test
    public void test2123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2123");
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        int int15 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int17 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) '4', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board(52, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean20 = board19.moveUp();
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 1 + "'", int17 == 1);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test2124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2124");
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int3 = cell2.getValue();
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        boolean boolean6 = cell2.equals((java.lang.Object) cell4);
        boolean boolean7 = cell4.isEmpty();
        ar.edu.unrc.game2048.Cell cell8 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int9 = cell8.getValue();
        ar.edu.unrc.game2048.Cell cell10 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        boolean boolean12 = cell8.equals((java.lang.Object) cell10);
        java.lang.String str13 = cell10.toString();
        boolean boolean14 = cell4.canMergeWith(cell10);
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int16 = cell15.getValue();
        boolean boolean17 = cell4.canMergeWith(cell15);
        java.lang.Integer[] intArray24 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList25 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean26 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList25, intArray24);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom27 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList25);
        ar.edu.unrc.game2048.Board board28 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom27);
        boolean boolean29 = board28.moveLeft();
        boolean boolean30 = cell4.equals((java.lang.Object) boolean29);
        java.lang.Integer[] intArray37 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList38 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean39 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList38, intArray37);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom40 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList38);
        ar.edu.unrc.game2048.Board board41 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom40);
        int int42 = deterministicRandom40.nextRandom();
        int int43 = deterministicRandom40.nextRandom();
        ar.edu.unrc.game2048.Board board44 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom40);
        boolean boolean45 = cell4.equals((java.lang.Object) deterministicRandom40);
        ar.edu.unrc.game2048.Board board46 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom40);
        ar.edu.unrc.game2048.Board board47 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom40);
        ar.edu.unrc.game2048.Board board48 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom40);
        int int49 = deterministicRandom40.nextRandom();
        int int50 = deterministicRandom40.nextRandom();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(intArray24);
        org.junit.Assert.assertArrayEquals(intArray24, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(intArray37);
        org.junit.Assert.assertArrayEquals(intArray37, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 1 + "'", int42 == 1);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 10 + "'", int43 == 10);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 100 + "'", int49 == 100);
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 1 + "'", int50 == 1);
    }

    @Test
    public void test2125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2125");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int12 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        boolean boolean16 = board15.moveDown();
        boolean boolean17 = board15.moveRight();
        boolean boolean18 = board15.moveDown();
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test2126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2126");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (short) 1, (int) (byte) 1);
    }

    @Test
    public void test2127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2127");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean12 = board9.equals((java.lang.Object) (short) 1);
        int int13 = board9.getSize();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet14 = board9.getEmptyPositions();
        java.lang.String str15 = board9.toString();
        int int16 = board9.getScore();
        boolean boolean17 = board9.moveDown();
        java.lang.String str18 = board9.toString();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 4 + "'", int13 == 4);
        org.junit.Assert.assertNotNull(positionSet14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n" + "'", str18, "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test2128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2128");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(1, (int) (byte) 0);
        java.lang.String str3 = position2.toString();
        java.lang.Integer[] intArray10 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList11 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList11, intArray10);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom13 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom13);
        boolean boolean15 = board14.moveRight();
        boolean boolean16 = board14.moveRight();
        int int17 = board14.getScore();
        boolean boolean18 = board14.moveUp();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet19 = board14.getEmptyPositions();
        boolean boolean20 = position2.equals((java.lang.Object) positionSet19);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(1, 0)" + "'", str3, "(1, 0)");
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test2129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2129");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom13 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom15 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom16 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom17 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom18 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test2130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2130");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        java.lang.String str11 = board9.toString();
        java.lang.String str12 = board9.toString();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board9);
        java.lang.Integer[] intArray19 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList20 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean21 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList20, intArray19);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom22 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList20);
        boolean boolean23 = board9.equals((java.lang.Object) deterministicRandom22);
        int int24 = deterministicRandom22.nextRandom();
        ar.edu.unrc.game2048.Board board25 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom22);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str12, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(intArray19);
        org.junit.Assert.assertArrayEquals(intArray19, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 100 + "'", int24 == 100);
    }

    @Test
    public void test2131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2131");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean16 = position2.equals((java.lang.Object) board15);
        int int17 = board15.getSize();
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board(board15);
        int int19 = board15.getScore();
        int int20 = board15.getScore();
        ar.edu.unrc.game2048.Board board21 = new ar.edu.unrc.game2048.Board(board15);
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test2132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2132");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        int int6 = position2.row;
        int int7 = position2.col;
        java.lang.String str8 = position2.toString();
        ar.edu.unrc.game2048.Board.Position position11 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (short) 10);
        boolean boolean12 = position2.equals((java.lang.Object) (byte) -1);
        ar.edu.unrc.game2048.Cell cell14 = new ar.edu.unrc.game2048.Cell((int) ' ');
        ar.edu.unrc.game2048.Cell cell16 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int17 = cell16.getValue();
        ar.edu.unrc.game2048.Cell cell18 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        boolean boolean20 = cell16.equals((java.lang.Object) cell18);
        boolean boolean21 = cell18.isEmpty();
        ar.edu.unrc.game2048.Cell cell22 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int23 = cell22.getValue();
        ar.edu.unrc.game2048.Cell cell24 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        boolean boolean26 = cell22.equals((java.lang.Object) cell24);
        java.lang.String str27 = cell24.toString();
        boolean boolean28 = cell18.canMergeWith(cell24);
        ar.edu.unrc.game2048.Cell cell29 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int30 = cell29.getValue();
        boolean boolean31 = cell18.canMergeWith(cell29);
        java.lang.Integer[] intArray38 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList39 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean40 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList39, intArray38);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom41 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList39);
        ar.edu.unrc.game2048.Board board42 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom41);
        boolean boolean43 = board42.moveLeft();
        boolean boolean44 = cell18.equals((java.lang.Object) boolean43);
        java.lang.Integer[] intArray51 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList52 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean53 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList52, intArray51);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom54 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList52);
        ar.edu.unrc.game2048.Board board55 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom54);
        int int56 = deterministicRandom54.nextRandom();
        int int57 = deterministicRandom54.nextRandom();
        ar.edu.unrc.game2048.Board board58 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom54);
        boolean boolean59 = cell18.equals((java.lang.Object) deterministicRandom54);
        ar.edu.unrc.game2048.Board board60 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom54);
        boolean boolean61 = board60.moveRight();
        ar.edu.unrc.game2048.Cell cell64 = board60.getCell(10, 4);
        boolean boolean65 = cell14.canMergeWith(cell64);
        ar.edu.unrc.game2048.Cell cell66 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int67 = cell66.getValue();
        ar.edu.unrc.game2048.Cell cell68 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str69 = cell68.toString();
        boolean boolean70 = cell66.equals((java.lang.Object) cell68);
        boolean boolean71 = cell68.isEmpty();
        ar.edu.unrc.game2048.Cell cell72 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int73 = cell72.getValue();
        ar.edu.unrc.game2048.Cell cell74 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str75 = cell74.toString();
        boolean boolean76 = cell72.equals((java.lang.Object) cell74);
        java.lang.String str77 = cell74.toString();
        boolean boolean78 = cell68.canMergeWith(cell74);
        ar.edu.unrc.game2048.Cell cell79 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int80 = cell79.getValue();
        boolean boolean81 = cell68.canMergeWith(cell79);
        ar.edu.unrc.game2048.Cell cell82 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int83 = cell82.getValue();
        boolean boolean84 = cell68.canMergeWith(cell82);
        boolean boolean85 = cell64.equals((java.lang.Object) boolean84);
        boolean boolean86 = cell64.isEmpty();
        boolean boolean87 = position2.equals((java.lang.Object) cell64);
        int int88 = position2.row;
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 2048 + "'", int6 == 2048);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "(2048, 0)" + "'", str8, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(intArray38);
        org.junit.Assert.assertArrayEquals(intArray38, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(intArray51);
        org.junit.Assert.assertArrayEquals(intArray51, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 1 + "'", int56 == 1);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 10 + "'", int57 == 10);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertNotNull(cell64);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 0 + "'", int67 == 0);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "." + "'", str69, ".");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertNotNull(cell72);
        org.junit.Assert.assertTrue("'" + int73 + "' != '" + 0 + "'", int73 == 0);
        org.junit.Assert.assertNotNull(cell74);
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "." + "'", str75, ".");
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertEquals("'" + str77 + "' != '" + "." + "'", str77, ".");
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertNotNull(cell79);
        org.junit.Assert.assertTrue("'" + int80 + "' != '" + 0 + "'", int80 == 0);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertNotNull(cell82);
        org.junit.Assert.assertTrue("'" + int83 + "' != '" + 0 + "'", int83 == 0);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + true + "'", boolean86 == true);
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertTrue("'" + int88 + "' != '" + 2048 + "'", int88 == 2048);
    }

    @Test
    public void test2133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2133");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.moveLeft();
        boolean boolean13 = board10.moveRight();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(board10);
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int16 = cell15.getValue();
        ar.edu.unrc.game2048.Cell cell17 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        boolean boolean19 = cell15.equals((java.lang.Object) cell17);
        boolean boolean20 = cell17.isEmpty();
        ar.edu.unrc.game2048.Cell cell21 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int22 = cell21.getValue();
        ar.edu.unrc.game2048.Cell cell23 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        boolean boolean25 = cell21.equals((java.lang.Object) cell23);
        java.lang.String str26 = cell23.toString();
        boolean boolean27 = cell17.canMergeWith(cell23);
        java.lang.String str28 = cell17.toString();
        boolean boolean29 = cell17.isEmpty();
        boolean boolean31 = cell17.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        boolean boolean32 = board14.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        ar.edu.unrc.game2048.Cell cell35 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int36 = cell35.getValue();
        ar.edu.unrc.game2048.Board.Position position39 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str40 = position39.toString();
        boolean boolean41 = cell35.equals((java.lang.Object) str40);
        ar.edu.unrc.game2048.Cell cell42 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int43 = cell42.getValue();
        ar.edu.unrc.game2048.Cell cell44 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str45 = cell44.toString();
        boolean boolean46 = cell42.equals((java.lang.Object) cell44);
        boolean boolean47 = cell44.isEmpty();
        ar.edu.unrc.game2048.Cell cell48 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int49 = cell48.getValue();
        ar.edu.unrc.game2048.Cell cell50 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str51 = cell50.toString();
        boolean boolean52 = cell48.equals((java.lang.Object) cell50);
        java.lang.String str53 = cell50.toString();
        boolean boolean54 = cell44.canMergeWith(cell50);
        ar.edu.unrc.game2048.Cell cell55 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int56 = cell55.getValue();
        boolean boolean57 = cell44.canMergeWith(cell55);
        java.lang.Integer[] intArray63 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList64 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean65 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList64, intArray63);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom66 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList64);
        ar.edu.unrc.game2048.Board board67 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom66);
        boolean boolean68 = board67.hasEmptyCells();
        boolean boolean69 = board67.isFull();
        boolean boolean70 = board67.moveUp();
        ar.edu.unrc.game2048.Cell cell71 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str72 = cell71.toString();
        ar.edu.unrc.game2048.Cell cell73 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean74 = cell71.canMergeWith(cell73);
        boolean boolean75 = board67.equals((java.lang.Object) cell73);
        boolean boolean76 = cell55.canMergeWith(cell73);
        int int77 = cell55.getValue();
        ar.edu.unrc.game2048.Cell cell78 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int79 = cell78.getValue();
        ar.edu.unrc.game2048.Cell cell80 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str81 = cell80.toString();
        boolean boolean82 = cell78.equals((java.lang.Object) cell80);
        boolean boolean83 = cell55.canMergeWith(cell78);
        boolean boolean84 = cell35.canMergeWith(cell78);
        // The following exception was thrown during execution in test generation
        try {
            board14.setCell((int) (byte) 0, 32, cell35);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 32) is out of bounds for board size 1");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "(2048, 0)" + "'", str40, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertNotNull(cell55);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 0 + "'", int56 == 0);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(intArray63);
        org.junit.Assert.assertArrayEquals(intArray63, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertNotNull(cell71);
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "." + "'", str72, ".");
        org.junit.Assert.assertNotNull(cell73);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 0 + "'", int77 == 0);
        org.junit.Assert.assertNotNull(cell78);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + 0 + "'", int79 == 0);
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "." + "'", str81, ".");
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + true + "'", boolean82 == true);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
    }

    @Test
    public void test2134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2134");
        ar.edu.unrc.game2048.Board.Position position3 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        int int4 = position3.col;
        java.lang.Integer[] intArray10 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList11 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList11, intArray10);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom13 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom15 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom16 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom17 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom18 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom19 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom20 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList11);
        boolean boolean21 = position3.equals((java.lang.Object) deterministicRandom20);
        ar.edu.unrc.game2048.Board board22 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom20);
        int int23 = deterministicRandom20.nextRandom();
        java.lang.Class<?> wildcardClass24 = deterministicRandom20.getClass();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(intArray10);
        org.junit.Assert.assertArrayEquals(intArray10, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 1 + "'", int23 == 1);
        org.junit.Assert.assertNotNull(wildcardClass24);
    }

    @Test
    public void test2135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2135");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) cell2);
        int int5 = cell2.getValue();
        java.lang.Object obj6 = null;
        boolean boolean7 = cell2.equals(obj6);
        java.lang.Integer[] intArray14 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList15 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList15, intArray14);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom17 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList15);
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom17);
        boolean boolean19 = board18.moveRight();
        boolean boolean20 = cell2.equals((java.lang.Object) board18);
        ar.edu.unrc.game2048.Board board21 = new ar.edu.unrc.game2048.Board(board18);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet22 = board21.getEmptyPositions();
        boolean boolean23 = board21.isFull();
        boolean boolean24 = board21.moveUp();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(intArray14);
        org.junit.Assert.assertArrayEquals(intArray14, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(positionSet22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test2136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2136");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (short) 10, 32);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(10, 32)" + "'", str3, "(10, 32)");
    }

    @Test
    public void test2137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2137");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        int int18 = position2.row;
        java.lang.Integer[] intArray24 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList25 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean26 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList25, intArray24);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom27 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList25);
        ar.edu.unrc.game2048.Board board28 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom27);
        ar.edu.unrc.game2048.Board board29 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom27);
        ar.edu.unrc.game2048.Cell cell32 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        ar.edu.unrc.game2048.Cell cell34 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean35 = cell32.canMergeWith(cell34);
        boolean boolean36 = cell32.isEmpty();
        ar.edu.unrc.game2048.Cell cell37 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str38 = cell37.toString();
        ar.edu.unrc.game2048.Cell cell39 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean40 = cell37.canMergeWith(cell39);
        ar.edu.unrc.game2048.Cell cell41 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int42 = cell41.getValue();
        ar.edu.unrc.game2048.Cell cell43 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str44 = cell43.toString();
        boolean boolean45 = cell41.equals((java.lang.Object) cell43);
        java.lang.String str46 = cell43.toString();
        boolean boolean47 = cell43.isEmpty();
        boolean boolean48 = cell39.canMergeWith(cell43);
        ar.edu.unrc.game2048.Cell cell50 = new ar.edu.unrc.game2048.Cell(4);
        boolean boolean51 = cell39.canMergeWith(cell50);
        ar.edu.unrc.game2048.Board.Position position54 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        int int55 = position54.row;
        boolean boolean56 = cell50.equals((java.lang.Object) int55);
        boolean boolean57 = cell32.canMergeWith(cell50);
        board29.setCell(1, (int) (short) 0, cell32);
        boolean boolean59 = position2.equals((java.lang.Object) cell32);
        java.lang.Integer[] intArray65 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList66 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean67 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList66, intArray65);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom68 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList66);
        ar.edu.unrc.game2048.Board board69 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom68);
        boolean boolean70 = board69.moveRight();
        ar.edu.unrc.game2048.Board board71 = new ar.edu.unrc.game2048.Board(board69);
        ar.edu.unrc.game2048.Board board72 = new ar.edu.unrc.game2048.Board(board69);
        boolean boolean73 = board69.moveRight();
        boolean boolean74 = board69.moveLeft();
        java.lang.String str75 = board69.toString();
        boolean boolean76 = cell32.equals((java.lang.Object) board69);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 2048 + "'", int18 == 2048);
        org.junit.Assert.assertNotNull(intArray24);
        org.junit.Assert.assertArrayEquals(intArray24, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 2048 + "'", int55 == 2048);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(intArray65);
        org.junit.Assert.assertArrayEquals(intArray65, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|    2|    4|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str75, "Score: 4\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|    2|    4|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
    }

    @Test
    public void test2138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2138");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveLeft();
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board(board10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board12);
        boolean boolean14 = board12.moveLeft();
        boolean boolean15 = board12.moveUp();
        boolean boolean16 = board12.moveLeft();
        ar.edu.unrc.game2048.Cell cell19 = null;
        // The following exception was thrown during execution in test generation
        try {
            board12.setCell((int) (byte) 0, 100, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (0, 100) is out of bounds for board size 1");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test2139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2139");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean3 = cell0.canMergeWith(cell2);
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str5 = cell4.toString();
        ar.edu.unrc.game2048.Cell cell6 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        ar.edu.unrc.game2048.Cell cell8 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean9 = cell6.canMergeWith(cell8);
        boolean boolean10 = cell4.canMergeWith(cell6);
        boolean boolean11 = cell0.equals((java.lang.Object) boolean10);
        boolean boolean12 = cell0.isEmpty();
        int int13 = cell0.getValue();
        java.lang.Class<?> wildcardClass14 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test2140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2140");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board(board9);
        boolean boolean13 = board9.moveRight();
        ar.edu.unrc.game2048.Board.Position position16 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, (int) (byte) 100);
        boolean boolean17 = board9.equals((java.lang.Object) position16);
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test2141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2141");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveUp();
        boolean boolean12 = board10.moveUp();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board(board10);
        int int14 = board10.getScore();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet15 = board10.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet16 = board10.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(positionSet16);
    }

    @Test
    public void test2142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2142");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (byte) -1, 35);
    }

    @Test
    public void test2143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2143");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(4, (int) ' ');
        java.lang.Integer[] intArray8 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList9 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean10 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList9, intArray8);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        boolean boolean13 = board12.moveRight();
        java.lang.Class<?> wildcardClass14 = board12.getClass();
        boolean boolean15 = position2.equals((java.lang.Object) board12);
        int int16 = position2.col;
        ar.edu.unrc.game2048.Cell cell19 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int20 = cell19.getValue();
        ar.edu.unrc.game2048.Cell cell21 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        boolean boolean23 = cell19.equals((java.lang.Object) cell21);
        boolean boolean24 = cell21.isEmpty();
        ar.edu.unrc.game2048.Cell cell25 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int26 = cell25.getValue();
        ar.edu.unrc.game2048.Cell cell27 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        boolean boolean29 = cell25.equals((java.lang.Object) cell27);
        java.lang.String str30 = cell27.toString();
        boolean boolean31 = cell21.canMergeWith(cell27);
        ar.edu.unrc.game2048.Cell cell32 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int33 = cell32.getValue();
        boolean boolean34 = cell21.canMergeWith(cell32);
        java.lang.Integer[] intArray41 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList42 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean43 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList42, intArray41);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom44 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList42);
        ar.edu.unrc.game2048.Board board45 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom44);
        boolean boolean46 = board45.moveLeft();
        boolean boolean47 = cell21.equals((java.lang.Object) boolean46);
        java.lang.Integer[] intArray54 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList55 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean56 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList55, intArray54);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom57 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList55);
        ar.edu.unrc.game2048.Board board58 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom57);
        int int59 = deterministicRandom57.nextRandom();
        int int60 = deterministicRandom57.nextRandom();
        ar.edu.unrc.game2048.Board board61 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom57);
        boolean boolean62 = cell21.equals((java.lang.Object) deterministicRandom57);
        ar.edu.unrc.game2048.Board board63 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom57);
        ar.edu.unrc.game2048.Board board64 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom57);
        boolean boolean65 = position2.equals((java.lang.Object) board64);
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(wildcardClass14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 32 + "'", int16 == 32);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(intArray41);
        org.junit.Assert.assertArrayEquals(intArray41, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(intArray54);
        org.junit.Assert.assertArrayEquals(intArray54, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 1 + "'", int59 == 1);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 10 + "'", int60 == 10);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
    }

    @Test
    public void test2144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2144");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) (short) 0, (int) (short) 10);
    }

    @Test
    public void test2145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2145");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int12 = deterministicRandom10.nextRandom();
        int int13 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(32, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board(board14);
        int int16 = board14.getScore();
        ar.edu.unrc.game2048.Board.Position position21 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean23 = position21.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int24 = position21.col;
        java.lang.Integer[] intArray30 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList31 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean32 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList31, intArray30);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom33 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList31);
        ar.edu.unrc.game2048.Board board34 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom33);
        boolean boolean35 = board34.moveRight();
        boolean boolean36 = position21.equals((java.lang.Object) board34);
        int int37 = position21.row;
        java.lang.Integer[] intArray43 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList44 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean45 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList44, intArray43);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom46 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList44);
        ar.edu.unrc.game2048.Board board47 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom46);
        ar.edu.unrc.game2048.Board board48 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom46);
        ar.edu.unrc.game2048.Cell cell51 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str52 = cell51.toString();
        ar.edu.unrc.game2048.Cell cell53 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean54 = cell51.canMergeWith(cell53);
        boolean boolean55 = cell51.isEmpty();
        ar.edu.unrc.game2048.Cell cell56 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str57 = cell56.toString();
        ar.edu.unrc.game2048.Cell cell58 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean59 = cell56.canMergeWith(cell58);
        ar.edu.unrc.game2048.Cell cell60 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int61 = cell60.getValue();
        ar.edu.unrc.game2048.Cell cell62 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str63 = cell62.toString();
        boolean boolean64 = cell60.equals((java.lang.Object) cell62);
        java.lang.String str65 = cell62.toString();
        boolean boolean66 = cell62.isEmpty();
        boolean boolean67 = cell58.canMergeWith(cell62);
        ar.edu.unrc.game2048.Cell cell69 = new ar.edu.unrc.game2048.Cell(4);
        boolean boolean70 = cell58.canMergeWith(cell69);
        ar.edu.unrc.game2048.Board.Position position73 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        int int74 = position73.row;
        boolean boolean75 = cell69.equals((java.lang.Object) int74);
        boolean boolean76 = cell51.canMergeWith(cell69);
        board48.setCell(1, (int) (short) 0, cell51);
        boolean boolean78 = position21.equals((java.lang.Object) cell51);
        java.lang.Integer[] intArray85 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList86 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean87 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList86, intArray85);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom88 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList86);
        ar.edu.unrc.game2048.Board board89 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom88);
        ar.edu.unrc.game2048.Board board90 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom88);
        ar.edu.unrc.game2048.Board board91 = new ar.edu.unrc.game2048.Board((int) '#', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom88);
        boolean boolean92 = cell51.equals((java.lang.Object) board91);
        ar.edu.unrc.game2048.Board.Position position95 = new ar.edu.unrc.game2048.Board.Position((int) (short) 0, (int) (byte) -1);
        boolean boolean96 = cell51.equals((java.lang.Object) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            board14.setCell(4, 32, cell51);
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (4, 32) is out of bounds for board size 32");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(intArray30);
        org.junit.Assert.assertArrayEquals(intArray30, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 2048 + "'", int37 == 2048);
        org.junit.Assert.assertNotNull(intArray43);
        org.junit.Assert.assertArrayEquals(intArray43, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "." + "'", str52, ".");
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertNotNull(cell56);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 0 + "'", int61 == 0);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "." + "'", str63, ".");
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + int74 + "' != '" + 2048 + "'", int74 == 2048);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertNotNull(intArray85);
        org.junit.Assert.assertArrayEquals(intArray85, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + true + "'", boolean87 == true);
        org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + false + "'", boolean92 == false);
        org.junit.Assert.assertTrue("'" + boolean96 + "' != '" + false + "'", boolean96 == false);
    }

    @Test
    public void test2146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2146");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveUp();
        boolean boolean12 = board10.moveUp();
        ar.edu.unrc.game2048.Cell cell13 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int14 = cell13.getValue();
        int int15 = cell13.getValue();
        boolean boolean16 = board10.equals((java.lang.Object) int15);
        boolean boolean17 = board10.hasEmptyCells();
        int int18 = board10.getScore();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test2147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2147");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.moveRight();
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board(board9);
        int int12 = board11.getScore();
        boolean boolean13 = board11.moveUp();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(board11);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board(board11);
        boolean boolean16 = board11.isFull();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.Cell cell19 = board11.getCell(10, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IndexOutOfBoundsException; message: Position (10, 97) is out of bounds for board size 4");
        } catch (java.lang.IndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test2148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2148");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 1, 100, 10, 32 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board(100, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveLeft();
        java.lang.Class<?> wildcardClass12 = board10.getClass();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 1, 100, 10, 32 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test2149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2149");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) 'a', (int) (short) 0);
        boolean boolean4 = position2.equals((java.lang.Object) "(100, 97)");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test2150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2150");
        ar.edu.unrc.game2048.Cell cell1 = new ar.edu.unrc.game2048.Cell((int) (short) 0);
        boolean boolean2 = cell1.isEmpty();
        int int3 = cell1.getValue();
        java.lang.String str4 = cell1.toString();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
    }

    @Test
    public void test2151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2151");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.Integer[] intArray8 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList9 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean10 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList9, intArray8);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom11 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList9);
        ar.edu.unrc.game2048.Board board12 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom11);
        boolean boolean13 = board12.moveRight();
        java.lang.String str14 = board12.toString();
        java.lang.String str15 = board12.toString();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(board12);
        boolean boolean17 = position2.equals((java.lang.Object) board16);
        java.lang.String str18 = position2.toString();
        java.lang.Integer[] intArray25 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList26 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean27 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList26, intArray25);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom28 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList26);
        ar.edu.unrc.game2048.Board board29 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom28);
        boolean boolean30 = board29.moveLeft();
        ar.edu.unrc.game2048.Board board31 = new ar.edu.unrc.game2048.Board(board29);
        boolean boolean32 = board29.hasEmptyCells();
        java.lang.Integer[] intArray39 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList40 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean41 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList40, intArray39);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom42 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList40);
        ar.edu.unrc.game2048.Board board43 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom42);
        boolean boolean44 = board43.moveRight();
        boolean boolean45 = board43.hasEmptyCells();
        boolean boolean46 = board43.hasEmptyCells();
        boolean boolean47 = board29.equals((java.lang.Object) boolean46);
        boolean boolean48 = position2.equals((java.lang.Object) board29);
        int int49 = position2.col;
        int int50 = position2.col;
        org.junit.Assert.assertNotNull(intArray8);
        org.junit.Assert.assertArrayEquals(intArray8, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str14, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "(2048, 0)" + "'", str18, "(2048, 0)");
        org.junit.Assert.assertNotNull(intArray25);
        org.junit.Assert.assertArrayEquals(intArray25, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(intArray39);
        org.junit.Assert.assertArrayEquals(intArray39, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 0 + "'", int50 == 0);
    }

    @Test
    public void test2152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2152");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int12 = deterministicRandom10.nextRandom();
        int int13 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board(32, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board(board14);
        boolean boolean16 = board14.moveRight();
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test2153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2153");
        ar.edu.unrc.game2048.Cell cell1 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int2 = cell1.getValue();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        boolean boolean5 = cell1.equals((java.lang.Object) cell3);
        boolean boolean6 = cell3.isEmpty();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int8 = cell7.getValue();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) cell9);
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell3.canMergeWith(cell14);
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board27.moveLeft();
        boolean boolean29 = cell3.equals((java.lang.Object) boolean28);
        java.lang.Integer[] intArray36 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList37 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean38 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList37, intArray36);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom39 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList37);
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int41 = deterministicRandom39.nextRandom();
        int int42 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board43 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean44 = cell3.equals((java.lang.Object) deterministicRandom39);
        ar.edu.unrc.game2048.Board board45 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        ar.edu.unrc.game2048.Board board46 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int47 = board46.getScore();
        java.lang.Class<?> wildcardClass48 = board46.getClass();
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 1 + "'", int41 == 1);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(wildcardClass48);
    }

    @Test
    public void test2154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2154");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet13 = board10.getEmptyPositions();
        int int14 = board10.getScore();
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int16 = cell15.getValue();
        ar.edu.unrc.game2048.Cell cell17 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        boolean boolean19 = cell15.equals((java.lang.Object) cell17);
        boolean boolean20 = cell17.isEmpty();
        ar.edu.unrc.game2048.Cell cell21 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int22 = cell21.getValue();
        ar.edu.unrc.game2048.Cell cell23 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        boolean boolean25 = cell21.equals((java.lang.Object) cell23);
        java.lang.String str26 = cell23.toString();
        boolean boolean27 = cell17.canMergeWith(cell23);
        ar.edu.unrc.game2048.Cell cell28 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int29 = cell28.getValue();
        boolean boolean30 = cell17.canMergeWith(cell28);
        java.lang.Integer[] intArray37 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList38 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean39 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList38, intArray37);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom40 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList38);
        ar.edu.unrc.game2048.Board board41 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom40);
        boolean boolean42 = board41.moveLeft();
        boolean boolean43 = cell17.equals((java.lang.Object) boolean42);
        ar.edu.unrc.game2048.Cell cell45 = new ar.edu.unrc.game2048.Cell(32);
        int int46 = cell45.getValue();
        boolean boolean47 = cell17.canMergeWith(cell45);
        ar.edu.unrc.game2048.Cell cell48 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int49 = cell48.getValue();
        ar.edu.unrc.game2048.Board.Position position52 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str53 = position52.toString();
        boolean boolean54 = cell48.equals((java.lang.Object) str53);
        boolean boolean55 = cell48.isEmpty();
        boolean boolean56 = cell48.isEmpty();
        java.lang.Object obj57 = new java.lang.Object();
        boolean boolean58 = cell48.equals(obj57);
        ar.edu.unrc.game2048.Cell cell59 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int60 = cell59.getValue();
        ar.edu.unrc.game2048.Cell cell61 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str62 = cell61.toString();
        boolean boolean63 = cell59.equals((java.lang.Object) cell61);
        boolean boolean64 = cell61.isEmpty();
        boolean boolean65 = cell61.isEmpty();
        int int66 = cell61.getValue();
        boolean boolean67 = cell48.canMergeWith(cell61);
        boolean boolean68 = cell45.canMergeWith(cell48);
        boolean boolean69 = board10.equals((java.lang.Object) boolean68);
        boolean boolean70 = board10.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet71 = board10.getEmptyPositions();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(intArray37);
        org.junit.Assert.assertArrayEquals(intArray37, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 32 + "'", int46 == 32);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 0 + "'", int49 == 0);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "(2048, 0)" + "'", str53, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(cell59);
        org.junit.Assert.assertTrue("'" + int60 + "' != '" + 0 + "'", int60 == 0);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "." + "'", str62, ".");
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(positionSet71);
    }

    @Test
    public void test2155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2155");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean4 = position2.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int5 = position2.col;
        java.lang.Integer[] intArray11 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList12 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList12, intArray11);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom14 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList12);
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom14);
        boolean boolean16 = board15.moveRight();
        boolean boolean17 = position2.equals((java.lang.Object) board15);
        boolean boolean18 = board15.moveLeft();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet19 = board15.getEmptyPositions();
        boolean boolean20 = board15.moveDown();
        boolean boolean21 = board15.hasEmptyCells();
        int int22 = board15.getSize();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(intArray11);
        org.junit.Assert.assertArrayEquals(intArray11, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 4 + "'", int22 == 4);
    }

    @Test
    public void test2156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2156");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.moveRight();
        boolean boolean14 = board10.equals((java.lang.Object) '4');
        int int15 = board10.getSize();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 1 + "'", int15 == 1);
    }

    @Test
    public void test2157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2157");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean16 = position2.equals((java.lang.Object) board15);
        int int17 = board15.getSize();
        boolean boolean18 = board15.hasEmptyCells();
        java.lang.Integer[] intArray24 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList25 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean26 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList25, intArray24);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom27 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList25);
        ar.edu.unrc.game2048.Board board28 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom27);
        boolean boolean29 = board28.moveRight();
        ar.edu.unrc.game2048.Board board30 = new ar.edu.unrc.game2048.Board(board28);
        int int31 = board30.getScore();
        boolean boolean32 = board30.moveUp();
        ar.edu.unrc.game2048.Board board33 = new ar.edu.unrc.game2048.Board(board30);
        ar.edu.unrc.game2048.Board board34 = new ar.edu.unrc.game2048.Board(board30);
        boolean boolean35 = board15.equals((java.lang.Object) board34);
        ar.edu.unrc.game2048.Board.Position position38 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray45 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList46 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean47 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList46, intArray45);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom48 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList46);
        ar.edu.unrc.game2048.Board board49 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom48);
        int int50 = deterministicRandom48.nextRandom();
        ar.edu.unrc.game2048.Board board51 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom48);
        boolean boolean52 = position38.equals((java.lang.Object) board51);
        int int53 = board51.getSize();
        boolean boolean54 = board51.hasEmptyCells();
        int int55 = board51.getSize();
        boolean boolean56 = board51.hasEmptyCells();
        boolean boolean57 = board34.equals((java.lang.Object) boolean56);
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet58 = board34.getEmptyPositions();
        int int59 = board34.getSize();
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(intArray24);
        org.junit.Assert.assertArrayEquals(intArray24, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(intArray45);
        org.junit.Assert.assertArrayEquals(intArray45, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 1 + "'", int50 == 1);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 4 + "'", int53 == 4);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 4 + "'", int55 == 4);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(positionSet58);
        org.junit.Assert.assertTrue("'" + int59 + "' != '" + 4 + "'", int59 == 4);
    }

    @Test
    public void test2158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2158");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(0, (int) (short) 0);
        java.lang.String str3 = position2.toString();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "(0, 0)" + "'", str3, "(0, 0)");
    }

    @Test
    public void test2159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2159");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int11 = deterministicRandom9.nextRandom();
        int int12 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int14 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int16 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean18 = board17.moveRight();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 10 + "'", int16 == 10);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test2160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2160");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveUp();
        boolean boolean12 = board10.moveUp();
        boolean boolean13 = board10.hasEmptyCells();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet14 = board10.getEmptyPositions();
        boolean boolean15 = board10.moveLeft();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(positionSet14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test2161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2161");
        java.lang.Integer[] intArray7 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList8 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean9 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList8, intArray7);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom10 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList8);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int12 = deterministicRandom10.nextRandom();
        int int13 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        int int15 = deterministicRandom10.nextRandom();
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board(52, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom10);
        org.junit.Assert.assertNotNull(intArray7);
        org.junit.Assert.assertArrayEquals(intArray7, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 10 + "'", int13 == 10);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 10 + "'", int15 == 10);
    }

    @Test
    public void test2162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2162");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position(100, 8);
    }

    @Test
    public void test2163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2163");
        java.lang.Integer[] intArray5 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList6 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean7 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList6, intArray5);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom8 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList6);
        ar.edu.unrc.game2048.Board board9 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom8);
        boolean boolean10 = board9.hasEmptyCells();
        boolean boolean11 = board9.isFull();
        boolean boolean12 = board9.moveUp();
        ar.edu.unrc.game2048.Cell cell13 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        ar.edu.unrc.game2048.Cell cell15 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean16 = cell13.canMergeWith(cell15);
        boolean boolean17 = board9.equals((java.lang.Object) cell15);
        boolean boolean18 = board9.moveUp();
        boolean boolean19 = board9.hasEmptyCells();
        java.lang.String str20 = board9.toString();
        org.junit.Assert.assertNotNull(intArray5);
        org.junit.Assert.assertArrayEquals(intArray5, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Score: 4\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str20, "Score: 4\n+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test2164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2164");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Board.Position position4 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        java.lang.String str5 = position4.toString();
        boolean boolean6 = cell0.equals((java.lang.Object) str5);
        boolean boolean7 = cell0.isEmpty();
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int10 = cell9.getValue();
        ar.edu.unrc.game2048.Cell cell11 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        boolean boolean13 = cell9.equals((java.lang.Object) cell11);
        boolean boolean14 = cell11.isEmpty();
        boolean boolean15 = cell11.isEmpty();
        int int16 = cell11.getValue();
        boolean boolean17 = cell0.canMergeWith(cell11);
        boolean boolean18 = cell11.isEmpty();
        ar.edu.unrc.game2048.Cell cell19 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int20 = cell19.getValue();
        ar.edu.unrc.game2048.Cell cell21 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        boolean boolean23 = cell19.equals((java.lang.Object) cell21);
        boolean boolean24 = cell21.isEmpty();
        ar.edu.unrc.game2048.Cell cell25 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int26 = cell25.getValue();
        ar.edu.unrc.game2048.Cell cell27 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        boolean boolean29 = cell25.equals((java.lang.Object) cell27);
        java.lang.String str30 = cell27.toString();
        boolean boolean31 = cell21.canMergeWith(cell27);
        java.lang.String str32 = cell21.toString();
        boolean boolean33 = cell21.isEmpty();
        boolean boolean34 = cell11.canMergeWith(cell21);
        int int35 = cell21.getValue();
        java.lang.String str36 = cell21.toString();
        boolean boolean37 = cell21.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "(2048, 0)" + "'", str5, "(2048, 0)");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test2165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2165");
        ar.edu.unrc.game2048.Board.Position position2 = new ar.edu.unrc.game2048.Board.Position((int) ' ', (int) (byte) 100);
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        boolean boolean16 = position2.equals((java.lang.Object) board15);
        int int17 = board15.getSize();
        boolean boolean18 = board15.hasEmptyCells();
        boolean boolean19 = board15.moveRight();
        int int20 = board15.getScore();
        java.lang.String str21 = board15.toString();
        java.lang.String str22 = board15.toString();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet23 = board15.getEmptyPositions();
        boolean boolean24 = board15.isFull();
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str21, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str22, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test2166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2166");
        java.lang.Integer[] intArray9 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList10 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList10, intArray9);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom12 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList10);
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        int int14 = deterministicRandom12.nextRandom();
        ar.edu.unrc.game2048.Board board15 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board16 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board((int) (byte) 10, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board19 = new ar.edu.unrc.game2048.Board(1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board20 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        ar.edu.unrc.game2048.Board board21 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom12);
        org.junit.Assert.assertNotNull(intArray9);
        org.junit.Assert.assertArrayEquals(intArray9, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
    }

    @Test
    public void test2167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2167");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) cell2);
        boolean boolean5 = cell2.isEmpty();
        boolean boolean6 = cell2.isEmpty();
        int int7 = cell2.getValue();
        int int8 = cell2.getValue();
        boolean boolean9 = cell2.isEmpty();
        ar.edu.unrc.game2048.Cell cell10 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        ar.edu.unrc.game2048.Cell cell12 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean13 = cell10.canMergeWith(cell12);
        boolean boolean14 = cell10.isEmpty();
        int int15 = cell10.getValue();
        int int16 = cell10.getValue();
        boolean boolean17 = cell2.canMergeWith(cell10);
        int int18 = cell10.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test2168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2168");
        ar.edu.unrc.game2048.Cell cell1 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int2 = cell1.getValue();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        boolean boolean5 = cell1.equals((java.lang.Object) cell3);
        boolean boolean6 = cell3.isEmpty();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int8 = cell7.getValue();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) cell9);
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell3.canMergeWith(cell14);
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board27.moveLeft();
        boolean boolean29 = cell3.equals((java.lang.Object) boolean28);
        java.lang.Integer[] intArray36 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList37 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean38 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList37, intArray36);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom39 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList37);
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int41 = deterministicRandom39.nextRandom();
        int int42 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board43 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean44 = cell3.equals((java.lang.Object) deterministicRandom39);
        ar.edu.unrc.game2048.Board board45 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean46 = board45.isFull();
        int int47 = board45.getSize();
        int int48 = board45.getSize();
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 1 + "'", int41 == 1);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 32 + "'", int47 == 32);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 32 + "'", int48 == 32);
    }

    @Test
    public void test2169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2169");
        ar.edu.unrc.game2048.Cell cell1 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int2 = cell1.getValue();
        ar.edu.unrc.game2048.Cell cell3 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str4 = cell3.toString();
        boolean boolean5 = cell1.equals((java.lang.Object) cell3);
        boolean boolean6 = cell3.isEmpty();
        ar.edu.unrc.game2048.Cell cell7 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int8 = cell7.getValue();
        ar.edu.unrc.game2048.Cell cell9 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) cell9);
        java.lang.String str12 = cell9.toString();
        boolean boolean13 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.Cell cell14 = ar.edu.unrc.game2048.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell3.canMergeWith(cell14);
        java.lang.Integer[] intArray23 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList24 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean25 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList24, intArray23);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom26 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList24);
        ar.edu.unrc.game2048.Board board27 = new ar.edu.unrc.game2048.Board((int) (short) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom26);
        boolean boolean28 = board27.moveLeft();
        boolean boolean29 = cell3.equals((java.lang.Object) boolean28);
        java.lang.Integer[] intArray36 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList37 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean38 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList37, intArray36);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom39 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList37);
        ar.edu.unrc.game2048.Board board40 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int41 = deterministicRandom39.nextRandom();
        int int42 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board43 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        boolean boolean44 = cell3.equals((java.lang.Object) deterministicRandom39);
        ar.edu.unrc.game2048.Board board45 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        ar.edu.unrc.game2048.Board board46 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int47 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board48 = new ar.edu.unrc.game2048.Board((int) ' ', (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        int int49 = deterministicRandom39.nextRandom();
        ar.edu.unrc.game2048.Board board50 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom39);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(intArray23);
        org.junit.Assert.assertArrayEquals(intArray23, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(intArray36);
        org.junit.Assert.assertArrayEquals(intArray36, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 1 + "'", int41 == 1);
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 10 + "'", int42 == 10);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 1 + "'", int47 == 1);
        org.junit.Assert.assertTrue("'" + int49 + "' != '" + 1 + "'", int49 == 1);
    }

    @Test
    public void test2170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2170");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean11 = board10.moveRight();
        boolean boolean12 = board10.moveRight();
        int int13 = board10.getScore();
        boolean boolean14 = board10.moveUp();
        boolean boolean15 = board10.moveDown();
        ar.edu.unrc.game2048.Board.Position position18 = new ar.edu.unrc.game2048.Board.Position(2048, 0);
        boolean boolean20 = position18.equals((java.lang.Object) "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        int int21 = position18.col;
        java.lang.Integer[] intArray27 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList28 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean29 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList28, intArray27);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom30 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList28);
        ar.edu.unrc.game2048.Board board31 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom30);
        boolean boolean32 = board31.moveRight();
        boolean boolean33 = position18.equals((java.lang.Object) board31);
        boolean boolean34 = board31.moveLeft();
        java.util.Set<ar.edu.unrc.game2048.Board.Position> positionSet35 = board31.getEmptyPositions();
        java.lang.Class<?> wildcardClass36 = board31.getClass();
        boolean boolean37 = board10.equals((java.lang.Object) wildcardClass36);
        java.lang.Integer[] intArray44 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList45 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean46 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList45, intArray44);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom47 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList45);
        ar.edu.unrc.game2048.Board board48 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom47);
        boolean boolean49 = board48.moveRight();
        boolean boolean50 = board48.hasEmptyCells();
        boolean boolean51 = board48.moveLeft();
        ar.edu.unrc.game2048.Board board52 = new ar.edu.unrc.game2048.Board(board48);
        boolean boolean53 = board10.equals((java.lang.Object) board48);
        ar.edu.unrc.game2048.Board board54 = new ar.edu.unrc.game2048.Board(board10);
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertNotNull(intArray27);
        org.junit.Assert.assertArrayEquals(intArray27, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(positionSet35);
        org.junit.Assert.assertNotNull(wildcardClass36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(intArray44);
        org.junit.Assert.assertArrayEquals(intArray44, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
    }

    @Test
    public void test2171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2171");
        java.lang.Integer[] intArray6 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList7 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean8 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList7, intArray6);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom9 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList7);
        ar.edu.unrc.game2048.Board board10 = new ar.edu.unrc.game2048.Board((int) (byte) 1, (ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board11 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        int int12 = deterministicRandom9.nextRandom();
        ar.edu.unrc.game2048.Board board13 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        ar.edu.unrc.game2048.Board board14 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom9);
        boolean boolean15 = board14.moveDown();
        boolean boolean16 = board14.moveDown();
        int int17 = board14.getScore();
        ar.edu.unrc.game2048.Board board18 = new ar.edu.unrc.game2048.Board(board14);
        boolean boolean19 = board14.moveLeft();
        org.junit.Assert.assertNotNull(intArray6);
        org.junit.Assert.assertArrayEquals(intArray6, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test2172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest4.test2172");
        ar.edu.unrc.game2048.Cell cell0 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.Cell cell2 = ar.edu.unrc.game2048.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        ar.edu.unrc.game2048.Cell cell4 = ar.edu.unrc.game2048.Cell.EMPTY;
        boolean boolean5 = cell2.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell2);
        java.lang.String str7 = cell2.toString();
        java.lang.Integer[] intArray13 = new java.lang.Integer[] { 100, 1, 1, 10, 1 };
        java.util.ArrayList<java.lang.Integer> intList14 = new java.util.ArrayList<java.lang.Integer>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.Integer>) intList14, intArray13);
        ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom deterministicRandom16 = new ar.edu.unrc.game2048.RandomNumGeneration.DeterministicRandom((java.util.List<java.lang.Integer>) intList14);
        ar.edu.unrc.game2048.Board board17 = new ar.edu.unrc.game2048.Board((ar.edu.unrc.game2048.RandomNumGeneration.IRandom) deterministicRandom16);
        boolean boolean18 = board17.moveRight();
        java.lang.String str19 = board17.toString();
        java.lang.String str20 = board17.toString();
        ar.edu.unrc.game2048.Board board21 = new ar.edu.unrc.game2048.Board(board17);
        boolean boolean22 = board21.hasEmptyCells();
        java.lang.String str23 = board21.toString();
        boolean boolean24 = cell2.equals((java.lang.Object) str23);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(intArray13);
        org.junit.Assert.assertArrayEquals(intArray13, new java.lang.Integer[] { 100, 1, 1, 10, 1 });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str19, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str20, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str23, "Score: 0\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |    2|     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }
}

