
package ru.vsu.cg.math;

/**
 * Мутабельная квадратная матрица размером 4×4
 * с элементами типа float.
 *
 * <p>Элементы хранятся в построчном порядке (row-major).
 * При преобразованиях используются векторы-столбцы.</p>
 *
 * <p>Нестатическое умножение матриц изменяет текущую матрицу.
 * Статическое умножение создаёт новую матрицу,
 * не изменяя исходные аргументы.</p>
 */
public class Matrix4f {

    /** Элементы первой строки. */
    public float m00, m01, m02, m03;

    /** Элементы второй строки. */
    public float m10, m11, m12, m13;

    /** Элементы третьей строки. */
    public float m20, m21, m22, m23;

    /** Элементы четвёртой строки. */
    public float m30, m31, m32, m33;

    /**
     * Создаёт единичную матрицу размером 4×4.
     */
    public Matrix4f() {
        setIdentity();
    }

    /**
     * Создаёт матрицу из массива элементов,
     * расположенных в построчном порядке.
     *
     * @param values массив из 16 элементов
     * @throws IllegalArgumentException если размер массива не равен 16
     */
    public Matrix4f(float[] values) {
        setValues(values);
    }

    /**
     * Создаёт независимую копию матрицы.
     *
     * @param matrix копируемая матрица
     */
    public Matrix4f(Matrix4f matrix) {
        this(matrix.toArray());
    }

    /**
     * Заполняет текущую матрицу элементами массива
     * в построчном порядке.
     *
     * @param values массив из 16 элементов
     * @throws IllegalArgumentException если размер массива не равен 16
     */
    private void setValues(float[] values) {
        if (values.length != 16) {
            throw new IllegalArgumentException(
                    "Матрица должна иметь 16 элементов"
            );
        }

        m00 = values[0];
        m01 = values[1];
        m02 = values[2];
        m03 = values[3];

        m10 = values[4];
        m11 = values[5];
        m12 = values[6];
        m13 = values[7];

        m20 = values[8];
        m21 = values[9];
        m22 = values[10];
        m23 = values[11];

        m30 = values[12];
        m31 = values[13];
        m32 = values[14];
        m33 = values[15];
    }

    /**
     * Преобразует текущую матрицу в единичную.
     *
     * <p>Устанавливает единицы на главной диагонали
     * и нули во всех остальных позициях.</p>
     */
    public void setIdentity() {
        m00 = 1; m01 = 0; m02 = 0; m03 = 0;
        m10 = 0; m11 = 1; m12 = 0; m13 = 0;
        m20 = 0; m21 = 0; m22 = 1; m23 = 0;
        m30 = 0; m31 = 0; m32 = 0; m33 = 1;
    }

    /**
     * Умножает текущую матрицу на вектор-столбец
     * в однородных координатах (x, y, z, 1).
     *
     * <p>Если результирующая координата w не равна
     * нулю или единице, выполняется перспективное деление.</p>
     *
     * <p>Исходная матрица и вектор не изменяются.</p>
     *
     * @param v преобразуемый вектор
     * @return новый вектор с преобразованными координатами
     */
    public Vector3f mul(Vector3f v) {
        float x = m00 * v.x + m01 * v.y + m02 * v.z + m03;
        float y = m10 * v.x + m11 * v.y + m12 * v.z + m13;
        float z = m20 * v.x + m21 * v.y + m22 * v.z + m23;
        float w = m30 * v.x + m31 * v.y + m32 * v.z + m33;

        if (w != 0 && w != 1) {
            x /= w;
            y /= w;
            z /= w;
        }

        return new Vector3f(x, y, z);
    }

    /**
     * Умножает текущую матрицу на переданную.
     *
     * <p>Результат записывается в текущую матрицу.
     * Вычисление всех элементов производится до изменения
     * исходных значений.</p>
     *
     * @param other правый множитель
     * @return текущая матрица, содержащая произведение
     */
    public Matrix4f mul(Matrix4f other) {
        float[] a = this.toArray();
        float[] b = other.toArray();
        float[] res = new float[16];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                res[i * 4 + j] =
                        a[i * 4] * b[j]
                                + a[i * 4 + 1] * b[4 + j]
                                + a[i * 4 + 2] * b[8 + j]
                                + a[i * 4 + 3] * b[12 + j];
            }
        }

        setValues(res);
        return this;
    }

    /**
     * Вычисляет произведение двух матриц
     * без изменения исходных аргументов.
     *
     * @param first левый множитель
     * @param second правый множитель
     * @return новая матрица, содержащая произведение
     */
    public static Matrix4f mul(Matrix4f first, Matrix4f second) {
        return new Matrix4f(first).mul(second);
    }

    /**
     * Создаёт матрицу параллельного переноса.
     *
     * @param dx смещение вдоль оси X
     * @param dy смещение вдоль оси Y
     * @param dz смещение вдоль оси Z
     * @return новая матрица переноса
     */
    public static Matrix4f translation(float dx, float dy, float dz) {
        Matrix4f m = new Matrix4f();

        m.m03 = dx;
        m.m13 = dy;
        m.m23 = dz;

        return m;
    }

    /**
     * Создаёт матрицу масштабирования.
     *
     * @param sx коэффициент масштабирования по оси X
     * @param sy коэффициент масштабирования по оси Y
     * @param sz коэффициент масштабирования по оси Z
     * @return новая матрица масштабирования
     */
    public static Matrix4f scaling(float sx, float sy, float sz) {
        Matrix4f m = new Matrix4f();

        m.m00 = sx;
        m.m11 = sy;
        m.m22 = sz;

        return m;
    }

    /**
     * Создаёт матрицу поворота вокруг оси X.
     *
     * @param angle угол поворота в радианах
     * @return новая матрица поворота
     */
    public static Matrix4f rotationX(float angle) {
        Matrix4f m = new Matrix4f();

        float cos = (float) Math.cos(angle);
        float sin = (float) Math.sin(angle);

        m.m11 = cos;
        m.m12 = -sin;
        m.m21 = sin;
        m.m22 = cos;

        return m;
    }

    /**
     * Создаёт матрицу поворота вокруг оси Y.
     *
     * @param angle угол поворота в радианах
     * @return новая матрица поворота
     */
    public static Matrix4f rotationY(float angle) {
        Matrix4f m = new Matrix4f();

        float cos = (float) Math.cos(angle);
        float sin = (float) Math.sin(angle);

        m.m00 = cos;
        m.m02 = sin;
        m.m20 = -sin;
        m.m22 = cos;

        return m;
    }

    /**
     * Создаёт матрицу поворота вокруг оси Z.
     *
     * @param angle угол поворота в радианах
     * @return новая матрица поворота
     */
    public static Matrix4f rotationZ(float angle) {
        Matrix4f m = new Matrix4f();

        float cos = (float) Math.cos(angle);
        float sin = (float) Math.sin(angle);

        m.m00 = cos;
        m.m01 = -sin;
        m.m10 = sin;
        m.m11 = cos;

        return m;
    }

    /**
     * Возвращает независимый массив элементов матрицы
     * в построчном порядке.
     *
     * @return новый массив из 16 элементов
     */
    public float[] toArray() {
        return new float[]{
                m00, m01, m02, m03,
                m10, m11, m12, m13,
                m20, m21, m22, m23,
                m30, m31, m32, m33
        };
    }

    /**
     * Сравнивает соответствующие элементы двух матриц
     * с абсолютной погрешностью 10⁻⁷.
     *
     * <p>Предназначен для сравнения результатов
     * вычислений с плавающей точкой.</p>
     *
     * @param other сравниваемая матрица
     * @return true, если разность каждой пары элементов
     *         по модулю меньше допустимой погрешности
     */
    public boolean approximatelyEquals(Matrix4f other) {
        if (other == null) return false;

        final float eps = 1e-7f;

        return Math.abs(m00 - other.m00) < eps
                && Math.abs(m01 - other.m01) < eps
                && Math.abs(m02 - other.m02) < eps
                && Math.abs(m03 - other.m03) < eps

                && Math.abs(m10 - other.m10) < eps
                && Math.abs(m11 - other.m11) < eps
                && Math.abs(m12 - other.m12) < eps
                && Math.abs(m13 - other.m13) < eps

                && Math.abs(m20 - other.m20) < eps
                && Math.abs(m21 - other.m21) < eps
                && Math.abs(m22 - other.m22) < eps
                && Math.abs(m23 - other.m23) < eps

                && Math.abs(m30 - other.m30) < eps
                && Math.abs(m31 - other.m31) < eps
                && Math.abs(m32 - other.m32) < eps
                && Math.abs(m33 - other.m33) < eps;
    }

    /**
     * Проверяет точное равенство элементов двух матриц.
     *
     * <p>Для сравнения элементов используется
     * {@link Float#compare(float, float)}.</p>
     *
     * @param o сравниваемый объект
     * @return true, если объекты имеют одинаковый класс
     *         и все соответствующие элементы равны
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Matrix4f other = (Matrix4f) o;

        return Float.compare(m00, other.m00) == 0
                && Float.compare(m01, other.m01) == 0
                && Float.compare(m02, other.m02) == 0
                && Float.compare(m03, other.m03) == 0

                && Float.compare(m10, other.m10) == 0
                && Float.compare(m11, other.m11) == 0
                && Float.compare(m12, other.m12) == 0
                && Float.compare(m13, other.m13) == 0

                && Float.compare(m20, other.m20) == 0
                && Float.compare(m21, other.m21) == 0
                && Float.compare(m22, other.m22) == 0
                && Float.compare(m23, other.m23) == 0

                && Float.compare(m30, other.m30) == 0
                && Float.compare(m31, other.m31) == 0
                && Float.compare(m32, other.m32) == 0
                && Float.compare(m33, other.m33) == 0;
    }

    /**
     * Вычисляет хеш-код матрицы с учётом значений
     * и порядка её элементов.
     *
     * <p>Поскольку матрица мутабельна, изменение её
     * элементов может привести к изменению хеш-кода.</p>
     *
     * @return хеш-код текущей матрицы
     */
    @Override
    public int hashCode() {
        int result = Float.hashCode(m00);
        result = 31 * result + Float.hashCode(m01);
        result = 31 * result + Float.hashCode(m02);
        result = 31 * result + Float.hashCode(m03);

        result = 31 * result + Float.hashCode(m10);
        result = 31 * result + Float.hashCode(m11);
        result = 31 * result + Float.hashCode(m12);
        result = 31 * result + Float.hashCode(m13);

        result = 31 * result + Float.hashCode(m20);
        result = 31 * result + Float.hashCode(m21);
        result = 31 * result + Float.hashCode(m22);
        result = 31 * result + Float.hashCode(m23);

        result = 31 * result + Float.hashCode(m30);
        result = 31 * result + Float.hashCode(m31);
        result = 31 * result + Float.hashCode(m32);
        result = 31 * result + Float.hashCode(m33);

        return result;
    }

    /**
     * Возвращает строковое представление матрицы
     * в виде четырёх строк.
     *
     * <p>Каждый элемент отображается с точностью
     * до трёх знаков после десятичного разделителя.</p>
     *
     * @return строковое представление матрицы
     */
    @Override
    public String toString() {
        return String.format(
                "[%.3f, %.3f, %.3f, %.3f]%n" +
                        "[%.3f, %.3f, %.3f, %.3f]%n" +
                        "[%.3f, %.3f, %.3f, %.3f]%n" +
                        "[%.3f, %.3f, %.3f, %.3f]",
                m00, m01, m02, m03,
                m10, m11, m12, m13,
                m20, m21, m22, m23,
                m30, m31, m32, m33
        );
    }
}
