package ru.vsu.cg.render;

import ru.vsu.cg.math.Matrix4f;
import ru.vsu.cg.math.Vector3f;

public class GraphicConveyor {

    public static Matrix4f rotateScaleTranslate(Vector3f translation, Vector3f rotation, Vector3f scale) {
        Matrix4f scaleMatrix = Matrix4f.scaling(
                scale.x, scale.y, scale.z
        );

        Matrix4f rotationX = Matrix4f.rotationX(rotation.x);
        Matrix4f rotationY = Matrix4f.rotationY(rotation.y);
        Matrix4f rotationZ = Matrix4f.rotationZ(rotation.z);

        Matrix4f rotationMatrix = Matrix4f.mul(
                rotationZ,
                Matrix4f.mul(rotationY, rotationX)
        );

        Matrix4f translationMatrix = Matrix4f.translation(
                translation.x, translation.y, translation.z
        );

        return Matrix4f.mul(
                translationMatrix,
                Matrix4f.mul(rotationMatrix, scaleMatrix)
        );
    }

    public static Matrix4f lookAt(Vector3f eye, Vector3f target) {
        return lookAt(eye, target, new Vector3f(0F, 1.0F, 0F));
    }

    public static Matrix4f lookAt(Vector3f eye, Vector3f target, Vector3f up) {
        Vector3f resultZ = new Vector3f(target).sub(eye);
        Vector3f resultX = new Vector3f(up).cross(resultZ);
        Vector3f resultY = new Vector3f(resultZ).cross(resultX);

        resultX.normalized();
        resultY.normalized();
        resultZ.normalized();

        float[] matrix = new float[]{
                resultX.x, resultX.y, resultX.z, -resultX.dot(eye),
                resultY.x, resultY.y, resultY.z, -resultY.dot(eye),
                resultZ.x, resultZ.y, resultZ.z, -resultZ.dot(eye),
                0, 0, 0, 1
        };
        return new Matrix4f(matrix);
    }

    public static Matrix4f perspective(
            final float fov,
            final float aspectRatio,
            final float nearPlane,
            final float farPlane) {
        Matrix4f result = new Matrix4f();
        float tangentMinusOnDegree = (float) (1.0F / (Math.tan(fov * 0.5F)));

        result.m00 = tangentMinusOnDegree / aspectRatio;
        result.m11 = tangentMinusOnDegree;
        result.m22 = (farPlane + nearPlane) / (farPlane - nearPlane);
        result.m23 = 2 * (nearPlane * farPlane) / (nearPlane - farPlane);
        result.m32 = 1.0F;
        result.m33 = 0.0f;

        return result;
    }
}