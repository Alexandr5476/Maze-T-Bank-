package backend.academy.maze;

import java.util.ArrayList;

public record Coordinate(int row, int col) {
    /**
     * <p>Создаёт сдвинутую по столбцу координату</p>
     * @param i на сколько нужно сдвинуть координату
     * @return сдвинутую координату
     */
    public Coordinate shiftRow(int i) {
        return new Coordinate(row + i, col);
    }


    /**
     * <p>Создаёт сдвинутую по строке координату</p>
     * @param i на сколько нужно сдвинуть координату
     * @return сдвинутую координату
     */
    public Coordinate shiftCol(int i) {
        return new Coordinate(row, col + i);
    }


    /**
     * Делает из набора чисел массив {@link Coordinate}. Считывает числа по парам, и считает, что в паре
     * первое число это номер строки, второе число &ndash; номер столбца. Если передано нечётное число аргументов,
     * то бросает исключение {@link IllegalArgumentException}.
     * @param elements числа, из которых нужно сделать координаты
     * @return массив координат
     */
    public static ArrayList<Coordinate> of(int... elements) {
        if (elements.length % 2 == 1) {
            throw new IllegalArgumentException("Количество аргументов: " + elements.length + " - нечётное.");
        }
        ArrayList<Coordinate> result = new ArrayList<>();
        for (int i = 0; i < elements.length - 1; i += 2) {
            result.add(new Coordinate(elements[i], elements[i + 1]));
        }
        return result;
    }
}
