package backend.academy.maze;

import backend.academy.Values;
import java.util.List;
import java.util.StringJoiner;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class Renderer {
    /**
     * <p>Переводит лабиринт в строковое представление для вывода.</p>
     * <p>В IntelliJ IDEA эта строка правильно отображается в выводе в
     * виде лабиринта при настройках:<br>
     * Settings &rarr; Color Scheme &rarr; Console Font<br>
     * &emsp;Font: "JetBrains Mono",<br>&emsp;Size: "13.0",<br>&emsp;Line height: "0.9"</p>
     *
     * @param maze лабиринт, который нужно нарисовать
     * @return строку, представляющую лабиринт
     */
    public static String getString(Maze maze) {
        return getString(maze, List.of());
    }


    /**
     * <p>Переводит лабиринт в строковое представление для вывода с отображением пути в лабиринте.</p>
     * <p>В IntelliJ IDEA эта строка правильно отображается в выводе в
     * виде лабиринта при настройках:<br>
     * Settings &rarr; Color Scheme &rarr; Console Font<br>
     * &emsp;Font: "JetBrains Mono",<br>&emsp;Size: "13.0",<br>&emsp;Line height: "0.9"</p>
     *
     * @param maze лабиринт, который нужно нарисовать
     * @param path массив координат точек, по которым проходит путь
     * @return строку, представляющую лабиринт с путём в нём
     */
    public static String getString(Maze maze, List<Coordinate> path) {
        StringJoiner str = new StringJoiner(Values.EMPTY_STRING);
        StringJoiner plane = new StringJoiner(System.lineSeparator());

        for (int i = 0; i < maze.height(); ++i) {
            // Нумерация строк
            if (i != 0 && i != maze.height() - 1) {
                str.add(String.format(Values.LEFT_MARKER, i));
            } else {
                str.add(Values.SPECIAL_MARGIN);
            }
            for (int j = 0; j < maze.width(); ++j) {
                // Добавление в строку клеточек, соответствующих типу клетки
                if (path.contains(new Coordinate(i, j))) {
                    str.add(Values.PATH_MARKER);
                } else if (maze.getType(i, j) == Cell.WALL) {
                    str.add(Values.WALL_MARKER);
                } else if (maze.getType(i, j) == Cell.PASSAGE) {
                    str.add(Values.PASSAGE_MARKER);
                }
            }
            // Добавление строк одной к другой
            plane.add(str.toString());
            str = new StringJoiner(Values.EMPTY_STRING);
        }
        // Нумерация столбцов и возврат строки
        return colNumbering(plane.toString(), maze);
    }


    /**
     * <p>Для нумерации столбцов в методе getString. Нумерует нечётные столбцы сверху, чётные &ndash; снизу
     * (иначе числа будут сливаться).</p>
     *
     * @param plane строковое представление лабиринта без нумерации столбцов
     * @param maze лабиринт
     * @return строку, представляющую лабиринт, но с пронумерованными столбами
     */
    private static String colNumbering(String plane, Maze maze) {
        StringJoiner strNumUpper = new StringJoiner(Values.EMPTY_STRING);
        StringJoiner strMarkerUpper = new StringJoiner(Values.NUM_MARKER_SEPARATOR);
        StringJoiner strNumLower = new StringJoiner(Values.EMPTY_STRING);
        StringJoiner strMarkerLower = new StringJoiner(Values.NUM_MARKER_SEPARATOR);
        strMarkerUpper.add(Values.TOP_LEFT_MARGIN);
        strNumUpper.add(Values.TOP_LEFT_MARGIN);
        strMarkerLower.add(Values.BOTTOM_LEFT_MARGIN);
        strNumLower.add(Values.BOTTOM_LEFT_MARGIN);
        for (int i = 1; i < maze.width() - 1; ++i) {
            if (i % 2 != 0) { // Нумерация нечётных чисел сверху
                strNumUpper.add(String.format(Values.NUM_FORMAT, i));
                strMarkerUpper.add(Values.UP_MARKER);
            } else { // Нумерация чётных чисел снизу
                strNumLower.add(String.format(Values.NUM_FORMAT, i));
                strMarkerLower.add(Values.LOW_MARKER);
            }
        }
        StringJoiner newPlane = new StringJoiner(System.lineSeparator());
        newPlane
            .add(strNumUpper.toString())
            .add(strMarkerUpper.toString())
            .add(plane)
            .add(strMarkerLower.toString())
            .add(strNumLower.toString());

        return newPlane.toString();
    }
}
