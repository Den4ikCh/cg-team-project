package ru.vsu.cg.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestMatrix4 {

    private static final float EPSILON = 1e-6f;

    private void assertVectorEquals(Vector3f expected, Vector3f actual) {
        assertEquals(expected.x, actual.x, EPSILON, "X coordinate differs");
        assertEquals(expected.y, actual.y, EPSILON, "Y coordinate differs");
        assertEquals(expected.z, actual.z, EPSILON, "Z coordinate differs");
    }

    @Test
    void testTranslation() {
        Vector3f v = new Vector3f(1, 2, 3);
        Matrix4f t = Matrix4f.translation(10, 20, 30);
        Vector3f result = t.mul(v);

        assertVectorEquals(new Vector3f(11, 22, 33), result);
    }

    @Test
    void testScaling() {
        Vector3f v = new Vector3f(1, 2, 3);
        Matrix4f s = Matrix4f.scaling(2, 3, 4);
        Vector3f result = s.mul(v);

        assertVectorEquals(new Vector3f(2, 6, 12), result);
    }

    @Test
    void testRotationX() {
        Vector3f v = new Vector3f(0, 1, 0);
        Matrix4f r = Matrix4f.rotationX((float) Math.PI / 2);
        Vector3f result = r.mul(v);

        assertVectorEquals(new Vector3f(0, 0, 1), result);
    }

    @Test
    void testVectorAddition() {
        Vector3f v1 = new Vector3f(1, 2, 3);
        Vector3f v2 = new Vector3f(4, 5, 6);
        Vector3f result = new Vector3f(v1).add(v2);

        assertVectorEquals(new Vector3f(5, 7, 9), result);
    }
}
