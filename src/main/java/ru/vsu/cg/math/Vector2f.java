package ru.vsu.cg.math;

/**
 * Двумерный мутабельный вектор с координатами типа double.
 *
 * <p>Мутирующие методы экземпляра изменяют текущий вектор
 * и возвращают this. Статические арифметические методы
 * возвращают новый вектор, не изменяя исходные.</p>
 */
public final class Vector2f {

    public double x;
    public double y;

    /**
     * Создаёт вектор с заданными координатами.
     *
     * @param x координата X
     * @param y координата Y
     */
    public Vector2f(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Создаёт независимую копию вектора.
     *
     * @param vector копируемый вектор
     */
    public Vector2f(Vector2f vector) {
        this(vector.x, vector.y);
    }

    /**
     * Создаёт новый нулевой вектор.
     *
     * @return вектор с координатами (0, 0)
     */
    public static Vector2f zero() {
        return new Vector2f(0, 0);
    }

    /**
     * Прибавляет другой вектор к текущему.
     *
     * @param other прибавляемый вектор
     * @return текущий вектор
     */
    public Vector2f add(Vector2f other) {
        this.x += other.x;
        this.y += other.y;
        return this;
    }

    /**
     * Вычисляет сумму двух векторов.
     *
     * @param first первый вектор
     * @param second второй вектор
     * @return новый вектор, равный сумме
     */
    public static Vector2f add(Vector2f first, Vector2f second) {
        return new Vector2f(first).add(second);
    }

    /**
     * Вычитает другой вектор из текущего.
     *
     * @param other вычитаемый вектор
     * @return текущий вектор
     */
    public Vector2f sub(Vector2f other) {
        this.x -= other.x;
        this.y -= other.y;
        return this;
    }

    /**
     * Вычисляет разность двух векторов.
     *
     * @param first уменьшаемый вектор
     * @param second вычитаемый вектор
     * @return новый вектор, равный разности
     */
    public static Vector2f sub(Vector2f first, Vector2f second) {
        return new Vector2f(first).sub(second);
    }

    /**
     * Умножает текущий вектор на скаляр.
     *
     * @param scalar множитель
     * @return текущий вектор
     */
    public Vector2f mul(double scalar) {
        this.x *= scalar;
        this.y *= scalar;
        return this;
    }

    /**
     * Вычисляет произведение вектора на скаляр.
     *
     * @param vector исходный вектор
     * @param scalar множитель
     * @return новый вектор
     */
    public static Vector2f mul(Vector2f vector, double scalar) {
        return new Vector2f(vector).mul(scalar);
    }

    /**
     * Делит текущий вектор на скаляр.
     *
     * @param scalar делитель
     * @return текущий вектор
     * @throws ArithmeticException если делитель равен нулю
     */
    public Vector2f div(double scalar) {
        if (scalar == 0) {
            throw new ArithmeticException("Нельзя делить на 0");
        }

        this.x /= scalar;
        this.y /= scalar;
        return this;
    }

    /**
     * Вычисляет результат деления вектора на скаляр.
     *
     * @param vector исходный вектор
     * @param scalar делитель
     * @return новый вектор
     * @throws ArithmeticException если делитель равен нулю
     */
    public static Vector2f div(Vector2f vector, double scalar) {
        return new Vector2f(vector).div(scalar);
    }

    /**
     * Вычисляет скалярное произведение двух векторов.
     *
     * @param other второй вектор
     * @return скалярное произведение
     */
    public double dot(Vector2f other) {
        return x * other.x + y * other.y;
    }

    /**
     * Вычисляет евклидову длину вектора.
     *
     * @return длина вектора
     */
    public double length() {
        return Math.hypot(x, y);
    }

    /**
     * Нормализует текущий вектор.
     * Нулевой вектор остаётся неизменным.
     *
     * @return текущий вектор
     */
    public Vector2f normalized() {
        double len = length();

        if (len == 0) {
            return this;
        }

        return div(len);
    }

    /**
     * Создаёт нормализованную копию заданного вектора.
     *
     * @param vector исходный вектор
     * @return новый нормализованный вектор
     */
    public static Vector2f normalize(Vector2f vector) {
        return new Vector2f(vector).normalized();
    }

    /**
     * Сравнивает координаты векторов с абсолютной
     * погрешностью 10^-7.
     *
     * @param other сравниваемый вектор
     * @return true, если разность каждой пары координат
     *         меньше допустимой погрешности
     */
    public boolean approximatelyEquals(Vector2f other) {
        if (other == null) return false;

        final double eps = 1e-7;

        return Math.abs(x - other.x) < eps
                && Math.abs(y - other.y) < eps;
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
        if (!(o instanceof Vector2f other)) return false;

        return Double.compare(x, other.x) == 0
                && Double.compare(y, other.y) == 0;
    }

    /**
     * Вычисляет хеш-код на основе координат вектора.
     * Хеш-код изменяется при изменении координат.
     *
     * @return хеш-код вектора
     */
    @Override
    public int hashCode() {
        int result = Double.hashCode(x);
        result = 31 * result + Double.hashCode(y);
        return result;
    }

    /**
     * Возвращает строковое представление вектора.
     *
     * @return строка с координатами вектора
     */
    @Override
    public String toString() {
        return String.format("{%f; %f}", x, y);
    }
}