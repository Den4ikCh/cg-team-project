package ru.vsu.cg.math;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestMatrix4 {

    @Test
    void testTranslation() {
        Vector3f v = new Vector3f(1, 2, 3);
        Matrix4f t = Matrix4f.translation(10, 20, 30);
        Vector3f result = t.mul(v);

        assertTrue(result.equals(new Vector3f(11, 22, 33)),
                "Translation failed. Expected (11, 22, 33), got " + result);
    }

    @Test
    void testScaling() {
        Vector3f v = new Vector3f(1, 2, 3);
        Matrix4f s = Matrix4f.scaling(2, 3, 4);
        Vector3f result = s.mul(v);

        assertTrue(result.equals(new Vector3f(2, 6, 12)),
                "Scaling failed. Expected (2, 6, 12), got " + result);
    }

    @Test
    void testRotationX() {
        Vector3f v = new Vector3f(0, 1, 0);
        Matrix4f r = Matrix4f.rotationX((float) Math.PI / 2);
        Vector3f result = r.mul(v);

        assertTrue(result.equals(new Vector3f(0, 0, 1)),
                "RotationX failed. Expected (0, 0, 1), got " + result);
    }

    @Test
    void testVectorAddition() {
        Vector3f v1 = new Vector3f(1, 2, 3);
        Vector3f v2 = new Vector3f(4, 5, 6);
        Vector3f result = new Vector3f(v1).add(v2);
        assertTrue(result.equals(new Vector3f(5, 7, 9)));
    }
}