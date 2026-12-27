
package ru.vsu.cg.math;

import java.util.Objects;

/**
 * Трёхмерный вектор с координатами типа float.
 *
 * Методы экземпляра изменяют текущий вектор и возвращают this,
 * за исключением операций, вычисляющих скалярные значения.
 *
 * Статические операции возвращают новый вектор,
 * не изменяя исходные аргументы.
 */
public class Vector3f {

    /** Координаты вектора. */
    public float x, y, z;

    /**
     * Создаёт вектор с заданными координатами.
     *
     * @param x координата по оси X
     * @param y координата по оси Y
     * @param z координата по оси Z
     */
    public Vector3f(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    /**
     * Создаёт независимую копию вектора.
     *
     * @param other копируемый вектор
     */
    public Vector3f(Vector3f other) {
        this(other.x, other.y, other.z);
    }

    /**
     * Прибавляет другой вектор к текущему.
     * Изменяет текущий вектор.
     *
     * @param other прибавляемый вектор
     * @return текущий вектор
     */
    public Vector3f add(Vector3f other) {
        this.x += other.x;
        this.y += other.y;
        this.z += other.z;
        return this;
    }

    /**
     * Складывает два вектора без изменения аргументов.
     *
     * @param first первый вектор
     * @param second второй вектор
     * @return новый вектор, содержащий сумму
     */
    public static Vector3f add(Vector3f first, Vector3f second) {
        return new Vector3f(first).add(second);
    }

    /**
     * Вычитает другой вектор из текущего.
     * Изменяет текущий вектор.
     *
     * @param vector вычитаемый вектор
     * @return текущий вектор
     */
    public Vector3f sub(Vector3f vector) {
        this.x -= vector.x;
        this.y -= vector.y;
        this.z -= vector.z;
        return this;
    }

    /**
     * Вычисляет разность двух векторов без их изменения.
     *
     * @param first уменьшаемый вектор
     * @param second вычитаемый вектор
     * @return новый вектор, содержащий разность
     */
    public static Vector3f sub(Vector3f first, Vector3f second) {
        return new Vector3f(first).sub(second);
    }

    /**
     * Умножает текущий вектор на скаляр.
     * Изменяет текущий вектор.
     *
     * @param scalar множитель
     * @return текущий вектор
     */
    public Vector3f mul(float scalar) {
        this.x *= scalar;
        this.y *= scalar;
        this.z *= scalar;
        return this;
    }

    /**
     * Умножает вектор на скаляр без изменения аргумента.
     *
     * @param vector исходный вектор
     * @param scalar множитель
     * @return новый масштабированный вектор
     */
    public static Vector3f mul(Vector3f vector, float scalar) {
        return new Vector3f(vector).mul(scalar);
    }

    /**
     * Вычисляет скалярное произведение двух векторов.
     * Не изменяет исходные векторы.
     *
     * @param other второй вектор
     * @return скалярное произведение
     */
    public float dot(Vector3f other) {
        return this.x * other.x
                + this.y * other.y
                + this.z * other.z;
    }

    /**
     * Вычисляет векторное произведение текущего
     * и переданного векторов.
     * Записывает результат в текущий вектор.
     *
     * @param other второй вектор
     * @return текущий вектор
     */
    public Vector3f cross(Vector3f other) {
        float newX = this.y * other.z - this.z * other.y;
        float newY = this.z * other.x - this.x * other.z;
        float newZ = this.x * other.y - this.y * other.x;

        this.x = newX;
        this.y = newY;
        this.z = newZ;

        return this;
    }

    /**
     * Вычисляет векторное произведение двух векторов
     * без изменения исходных аргументов.
     *
     * @param first первый вектор
     * @param second второй вектор
     * @return новый вектор, содержащий произведение
     */
    public static Vector3f cross(Vector3f first, Vector3f second) {
        return new Vector3f(first).cross(second);
    }

    /**
     * Вычисляет евклидову длину вектора.
     *
     * @return длина вектора
     */
    public float length() {
        return (float) Math.sqrt(x * x + y * y + z * z);
    }

    /**
     * Нормализует текущий вектор, приводя его длину к единице.
     * Нулевой вектор остаётся неизменным.
     *
     * @return текущий вектор
     */
    public Vector3f normalized() {
        float len = length();

        if (len != 0) {
            this.x /= len;
            this.y /= len;
            this.z /= len;
        }

        return this;
    }

    /**
     * Создаёт нормализованную копию исходного вектора.
     * Для нулевого вектора возвращает его нулевую копию.
     *
     * @param vector исходный вектор
     * @return новый нормализованный вектор
     */
    public static Vector3f normalize(Vector3f vector) {
        return new Vector3f(vector).normalized();
    }


    /**
     * Сравнивает координаты векторов с абсолютной
     * погрешностью 10^-7.
     *
     * @param other сравниваемый вектор
     * @return true, если координаты приблизительно равны
     */
    public boolean approximatelyEquals(Vector3f other) {
        if (other == null) return false;

        final float eps = 1e-7f;

        return Math.abs(x - other.x) < eps
                && Math.abs(y - other.y) < eps
                && Math.abs(z - other.z) < eps;
    }

    /**
     * Проверяет точное равенство координат векторов.
     *
     * @param o сравниваемый объект
     * @return true, если координаты совпадают
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Vector3f other = (Vector3f) o;

        return Float.compare(x, other.x) == 0
                && Float.compare(y, other.y) == 0
                && Float.compare(z, other.z) == 0;
    }

    /**
     * Вычисляет хеш-код на основе координат вектора.
     *
     * @return хеш-код вектора
     */
    @Override
    public int hashCode() {
        int result = Float.hashCode(x);
        result = 31 * result + Float.hashCode(y);
        result = 31 * result + Float.hashCode(z);
        return result;
    }

    /**
     * Возвращает строковое представление координат
     * с точностью до трёх знаков после разделителя.
     *
     * @return строковое представление вектора
     */
    @Override
    public String toString() {
        return String.format("{%.3f; %.3f; %.3f}", x, y, z);
    }
}
