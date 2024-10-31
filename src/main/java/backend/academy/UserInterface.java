package backend.academy;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;

public final class UserInterface {
    private final PrintStream out;
    private final Scanner in;

    public UserInterface(PrintStream out, InputStream in) {
        this.in = new Scanner(in, Charset.defaultCharset());
        this.out = out;
    }

    /**
     * <p>Ввод положительного целого числа.
     * Метод будет запрашивать число до тех пор, пока оно не будет введено корректно.</p>
     * @param max максимальное значение, которое разрешено вводить
     * @param errorMessage ошибка, которая выведется в случае некорректного ввода
     * @return введённое число
     */
    private int choice(int max, String errorMessage) {
        int result = -1;
        while (true) {
            if (in.hasNextInt()) {
                result = in.nextInt();
            } else if (in.nextLine().isEmpty()) {
                continue;
            }
            if (result > 0 && result < max) {
                return result;
            } else {
                out.println(errorMessage);
            }
        }
    }

    /**
     * <p>Ввод координаты проходной точки лабиринта. Метод будет запрашивать числа до тех пор, пока не будут
     * введены корректные значения. Ввод координаты точки, являющейся стенкой, не засчитывается как корректный.</p>
     * @param maze лабиринт, в котором выбирается точка
     * @return координаты введённой точки
     */
    private Coordinate pointInput(Maze maze) {
        int row;
        int col;
        while (true) {
            row = choice(maze.height() - 1, "Ошибка: введите номер строки, которая есть в лабиринте!");
            col = choice(maze.width() - 1, "Ошибка: введите номер столбца, который есть в лабиринте!");
            if (maze.getType(row, col) == Cell.WALL) {
                out.println("Ошибка: введите точку, которая не является стенкой!");
            } else {
                break;
            }
        }
        return new Coordinate(row, col);
    }

    /**
     * <p>Запрашивает размеры лабиринта, алгоритм для генерации. Выводит лабиринт. Запрашивает начальную и конечную
     * точки для поиска пути в лабиринте. Выводит лабиринт с нарисованным путём между заданными точками.</p>
     */
    public void start() {
        // Ввод размера лабиринта
        out.println("Введите размер лабиринта (высоту, ширину):");
        int height = choice(Values.MAX_MAZE_SIZE_INPUT, "Ошибка: зачем такое большое число...");
        int width = choice(Values.MAX_MAZE_SIZE_INPUT, "Ошибка: так получится очень большой лабиринт...");

        // Выбор алгоритма генерации
        out.println(new StringJoiner(System.lineSeparator())
            .add("Выберете:")
            .add(Values.FOR_PRIM_CHOICE + ". Сгенерировать лабиринт с помощью алгоритма Прима.")
            .add(Values.FOR_KRUSKAL_CHOICE + ". Сгенерировать лабиринт с помощью алгоритма Краскала."));
        Maze maze;
        switch (choice(Values.MAX_FOR_MAZE_ALGORITHM_CHOICE, "Ошибка: введите число "
            + Values.FOR_PRIM_CHOICE + Values.ILI_FOR_MAVEN + Values.FOR_KRUSKAL_CHOICE + "!")) {
            case Values.FOR_PRIM_CHOICE -> maze = PrimGenerator.generate(height, width);
            case Values.FOR_KRUSKAL_CHOICE -> maze = KruskalGenerator.generate(height, width);
            default -> throw new AssertionError();
        }

        // Вывод лабиринта
        out.println(Renderer.getString(maze));

        // Ввод начальной точки пути
        out.println("Введите начальную точку (номер строки, номер столбца):");
        Coordinate start = pointInput(maze);
        // Ввод конечной точки пути
        out.println("Введите конечную точку (номер строки, номер столбца):");
        Coordinate end = pointInput(maze);

        // Выбор алгоритма генерации
        out.println(new StringJoiner(System.lineSeparator())
            .add("Выберете: ")
            .add(Values.FOR_PRIM_CHOICE + ". Сгенерировать решение с помощью алгоритма поиска в ширину.")
            .add(Values.FOR_KRUSKAL_CHOICE + ". Сгенерировать лабиринт с помощью итерационного поиска пути в графе."));
        List<Coordinate> path;
        switch (choice(Values.MAX_FOR_PATH_ALGORITHM_CHOICE, "Ошибка: введите число!"
            + Values.FOR_BFS_CHOICE + Values.ILI_FOR_MAVEN + Values.FOR_ITERATION_CHOICE + "!")) {
            case Values.FOR_BFS_CHOICE -> path = BfsSolver.solve(maze, start, end);
            case Values.FOR_KRUSKAL_CHOICE -> path = IterationSolver.solve(maze, start, end);
            default -> throw new AssertionError();
        }
        // Вывод лабиринта с нарисованным путём
        out.println(Renderer.getString(maze, path));
    }
}
