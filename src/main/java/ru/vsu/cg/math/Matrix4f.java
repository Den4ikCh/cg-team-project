package ru.vsu.cg.math;

public class Matrix4f {
    public float m00, m01, m02, m03;
    public float m10, m11, m12, m13;
    public float m20, m21, m22, m23;
    public float m30, m31, m32, m33;

    // Конструктор по умолчанию (единичная матрица)
    public Matrix4f() {
        setIdentity();
    }

    // Конструктор из массива (заполняем по строкам)
    public Matrix4f(float[] values) {
        if (values.length != 16) throw new IllegalArgumentException("Матрица должна иметь 16 элементов");
        this.m00 = values[0];  this.m01 = values[1];  this.m02 = values[2];  this.m03 = values[3];
        this.m10 = values[4];  this.m11 = values[5];  this.m12 = values[6];  this.m13 = values[7];
        this.m20 = values[8];  this.m21 = values[9];  this.m22 = values[10]; this.m23 = values[11];
        this.m30 = values[12]; this.m31 = values[13]; this.m32 = values[14]; this.m33 = values[15];
    }

    public void setIdentity() {
        m00 = 1; m01 = 0; m02 = 0; m03 = 0;
        m10 = 0; m11 = 1; m12 = 0; m13 = 0;
        m20 = 0; m21 = 0; m22 = 1; m23 = 0;
        m30 = 0; m31 = 0; m32 = 0; m33 = 1;
    }

    // Умножение матрицы на вектор (вектор-столбец)
    public Vector3f mul(Vector3f v) {
        float x = m00 * v.x + m01 * v.y + m02 * v.z + m03;
        float y = m10 * v.x + m11 * v.y + m12 * v.z + m13;
        float z = m20 * v.x + m21 * v.y + m22 * v.z + m23;
        float w = m30 * v.x + m31 * v.y + m32 * v.z + m33;

        // деление (если w != 0; 1)
        if (w != 0 && w != 1) {
            x /= w;
            y /= w;
            z /= w;
        }
        return new Vector3f(x, y, z);
    }

    // Умножение матрицы на матрицу (возвращает новую матрицу)
    public Matrix4f mul(Matrix4f other) {
        float[] a = this.toArray();
        float[] b = other.toArray();
        float[] res = new float[16];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                res[i * 4 + j] = a[i * 4] * b[j] +
                        a[i * 4 + 1] * b[4 + j] +
                        a[i * 4 + 2] * b[8 + j] +
                        a[i * 4 + 3] * b[12 + j];
            }
        }
        return new Matrix4f(res);
    }

    public float[] toArray() {
        return new float[]{
                m00, m01, m02, m03,
                m10, m11, m12, m13,
                m20, m21, m22, m23,
                m30, m31, m32, m33
        };
    }
}