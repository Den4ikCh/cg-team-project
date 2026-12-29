package ru.vsu.cg.math;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector3fTest {

    private static final float EPSILON = 1e-6f;

    private void assertVectorEquals(Vector3f expected, Vector3f actual) {
        Assertions.assertEquals(expected.x, actual.x, EPSILON);
        Assertions.assertEquals(expected.y, actual.y, EPSILON);
        Assertions.assertEquals(expected.z, actual.z, EPSILON);
    }

    @Test
    void testConstructor() {
        Vector3f v = new Vector3f(1, 2, 3);

        Assertions.assertEquals(1, v.x);
        Assertions.assertEquals(2, v.y);
        Assertions.assertEquals(3, v.z);
    }

    @Test
    void testCopyConstructor() {
        Vector3f original = new Vector3f(1, 2, 3);
        Vector3f copy = new Vector3f(original);

        assertVectorEquals(original, copy);
        assertNotSame(original, copy);

        copy.x = 10;
        Assertions.assertEquals(1, original.x);
    }

    @Test
    void testAddition() {
        Vector3f v = new Vector3f(1, 2, 3);
        Vector3f result = v.add(new Vector3f(4, 5, 6));

        assertVectorEquals(new Vector3f(5, 7, 9), result);
        assertSame(v, result);
    }

    @Test
    void testStaticAdditionDoesNotModifyArguments() {
        Vector3f first = new Vector3f(1, 2, 3);
        Vector3f second = new Vector3f(4, 5, 6);

        Vector3f result = Vector3f.add(first, second);

        assertVectorEquals(new Vector3f(5, 7, 9), result);
        assertVectorEquals(new Vector3f(1, 2, 3), first);
        assertVectorEquals(new Vector3f(4, 5, 6), second);
    }

    @Test
    void testSubtraction() {
        Vector3f v = new Vector3f(5, 7, 9);

        v.sub(new Vector3f(1, 2, 3));

        assertVectorEquals(new Vector3f(4, 5, 6), v);
    }

    @Test
    void testStaticSubtractionDoesNotModifyArguments() {
        Vector3f first = new Vector3f(5, 7, 9);
        Vector3f second = new Vector3f(1, 2, 3);

        Vector3f result = Vector3f.sub(first, second);

        assertVectorEquals(new Vector3f(4, 5, 6), result);
        assertVectorEquals(new Vector3f(5, 7, 9), first);
        assertVectorEquals(new Vector3f(1, 2, 3), second);
    }

    @Test
    void testMultiplicationByScalar() {
        Vector3f v = new Vector3f(1, 2, 3);

        v.mul(2);

        assertVectorEquals(new Vector3f(2, 4, 6), v);
    }

    @Test
    void testMultiplicationByZero() {
        Vector3f v = new Vector3f(1, 2, 3);

        v.mul(0);

        assertVectorEquals(new Vector3f(0, 0, 0), v);
    }

    @Test
    void testMultiplicationByNegativeScalar() {
        Vector3f v = new Vector3f(1, -2, 3);

        v.mul(-2);

        assertVectorEquals(new Vector3f(-2, 4, -6), v);
    }

    @Test
    void testStaticMultiplicationDoesNotModifyArgument() {
        Vector3f original = new Vector3f(1, 2, 3);

        Vector3f result = Vector3f.mul(original, 3);

        assertVectorEquals(new Vector3f(3, 6, 9), result);
        assertVectorEquals(new Vector3f(1, 2, 3), original);
    }

    @Test
    void testDotProduct() {
        Vector3f first = new Vector3f(1, 2, 3);
        Vector3f second = new Vector3f(4, 5, 6);

        Assertions.assertEquals(32, first.dot(second), EPSILON);
    }

    @Test
    void testDotProductOfPerpendicularVectors() {
        Vector3f first = new Vector3f(1, 0, 0);
        Vector3f second = new Vector3f(0, 1, 0);

        Assertions.assertEquals(0, first.dot(second), EPSILON);
    }

    @Test
    void testCrossProduct() {
        Vector3f first = new Vector3f(1, 0, 0);
        Vector3f second = new Vector3f(0, 1, 0);

        first.cross(second);

        assertVectorEquals(new Vector3f(0, 0, 1), first);
    }

    @Test
    void testCrossProductOfParallelVectors() {
        Vector3f first = new Vector3f(1, 2, 3);
        Vector3f second = new Vector3f(2, 4, 6);

        first.cross(second);

        assertVectorEquals(new Vector3f(0, 0, 0), first);
    }

    @Test
    void testCrossProductDoesNotModifySecondArgument() {
        Vector3f first = new Vector3f(1, 0, 0);
        Vector3f second = new Vector3f(0, 1, 0);

        first.cross(second);

        assertVectorEquals(new Vector3f(0, 1, 0), second);
    }

    @Test
    void testStaticCrossProductDoesNotModifyArguments() {
        Vector3f first = new Vector3f(1, 0, 0);
        Vector3f second = new Vector3f(0, 1, 0);

        Vector3f result = Vector3f.cross(first, second);

        assertVectorEquals(new Vector3f(0, 0, 1), result);
        assertVectorEquals(new Vector3f(1, 0, 0), first);
        assertVectorEquals(new Vector3f(0, 1, 0), second);
    }

    @Test
    void testLength() {
        Vector3f v = new Vector3f(2, 3, 6);

        Assertions.assertEquals(7, v.length(), EPSILON);
    }

    @Test
    void testZeroVectorLength() {
        Vector3f v = new Vector3f(0, 0, 0);

        Assertions.assertEquals(0, v.length(), EPSILON);
    }

    @Test
    void testNormalization() {
        Vector3f v = new Vector3f(3, 0, 4);

        v.normalized();

        assertVectorEquals(new Vector3f(0.6f, 0, 0.8f), v);
        Assertions.assertEquals(1, v.length(), EPSILON);
    }

    @Test
    void testNormalizationOfZeroVector() {
        Vector3f v = new Vector3f(0, 0, 0);

        v.normalized();

        assertVectorEquals(new Vector3f(0, 0, 0), v);
    }

    @Test
    void testNormalizationOfNegativeVector() {
        Vector3f v = new Vector3f(-3, 0, -4);

        v.normalized();

        assertVectorEquals(new Vector3f(-0.6f, 0, -0.8f), v);
    }

    @Test
    void testStaticNormalizationDoesNotModifyArgument() {
        Vector3f original = new Vector3f(3, 0, 4);

        Vector3f result = Vector3f.normalize(original);

        assertVectorEquals(new Vector3f(0.6f, 0, 0.8f), result);
        assertVectorEquals(new Vector3f(3, 0, 4), original);
    }

    @Test
    void testApproximatelyEquals() {
        Vector3f first = new Vector3f(1, 2, 3);
        Vector3f second = new Vector3f(1.00000001f, 2, 3);

        Assertions.assertTrue(first.approximatelyEquals(second));
    }

    @Test
    void testApproximatelyEqualsWithNull() {
        Vector3f v = new Vector3f(1, 2, 3);

        Assertions.assertFalse(v.approximatelyEquals(null));
    }

    @Test
    void testApproximatelyEqualsOutsideTolerance() {
        Vector3f first = new Vector3f(1, 2, 3);
        Vector3f second = new Vector3f(1.001f, 2, 3);

        Assertions.assertFalse(first.approximatelyEquals(second));
    }

    @Test
    void testEquals() {
        Vector3f first = new Vector3f(1, 2, 3);
        Vector3f second = new Vector3f(1, 2, 3);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void testEqualsWithNull() {
        Vector3f v = new Vector3f(1, 2, 3);

        assertNotEquals(v, null);
    }

    @Test
    void testEqualsWithDifferentCoordinates() {
        Vector3f first = new Vector3f(1, 2, 3);
        Vector3f second = new Vector3f(1, 2, 4);

        assertNotEquals(first, second);
    }

    @Test
    void testToString() {
        Vector3f v = new Vector3f(1, 2, 3);

        assertNotNull(v.toString());
        assertFalse(v.toString().isEmpty());
    }
}