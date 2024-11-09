package backend.academy;

import backend.academy.generator.Generator;
import backend.academy.generator.KruskalGenerator;
import backend.academy.generator.PrimGenerator;
import backend.academy.maze.Cell;
import backend.academy.maze.Coordinate;
import backend.academy.maze.Maze;
import backend.academy.maze.Renderer;
import backend.academy.solver.BfsSolver;
import backend.academy.solver.IterationSolver;
import backend.academy.solver.Solver;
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
     *
     * @param max          максимальное значение, которое разрешено вводить
     * @param errorMessage текст ошибки, который выведется в случае некорректного ввода
     * @return введённое число
     */
    private int validateInput(int max, String errorMessage) {
        int result;
        while (true) {
            if (in.hasNextInt()) {
                result = in.nextInt();
                if (result > 0 && result < max) {
                    return result;
                }
            } else if (!in.nextLine().isEmpty()) {
                continue;
            }
            out.println(errorMessage);
        }
    }


    /**
     * <p>Ввод координаты проходной точки лабиринта. Метод будет запрашивать числа до тех пор, пока не будут
     * введены корректные значения. Ввод координаты точки, являющейся стенкой, не засчитывается как корректный.</p>
     *
     * @param maze лабиринт, в котором выбирается точка
     * @return координаты введённой точки
     */
    private Coordinate pointInput(Maze maze) {
        int row;
        int col;
        while (true) {
            row = validateInput(maze.height() - 1, "Ошибка: введите номер строки, которая есть в лабиринте!");
            col = validateInput(maze.width() - 1, "Ошибка: введите номер столбца, который есть в лабиринте!");
            if (maze.getType(row, col) == Cell.WALL) {
                out.println("Ошибка: введите точку, которая не является стенкой!");
            } else {
                break;
            }
        }
        return new Coordinate(row, col);
    }


    /**
     * <p>Для выбора пользователем алгоритма генерации лабиринта.</p>
     *
     * @return объект {@link Generator}, соответсвующий выбранному алгоритму.
     */
    Generator generatorChoice() {
        return switch (validateInput(Values.MAX_FOR_MAZE_ALGORITHM_CHOICE, Values.INPUT_MAZE_ALGORITHM_CHOICE_ERROR)) {
            case Values.FOR_PRIM_CHOICE -> new PrimGenerator();
            case Values.FOR_KRUSKAL_CHOICE -> new KruskalGenerator();
            default -> throw new AssertionError();
        };
    }


    /**
     * <p>Для выбора пользователем алгоритма поиска пути.</p>
     *
     * @return объект {@link Solver}, соответсвующий выбранному алгоритму.
     */
    private Solver solverChoice() {
        return switch (validateInput(
            Values.MAX_FOR_PATH_ALGORITHM_CHOICE, Values.INPUT_SOLVER_ALGORITHM_CHOICE_ERROR)) {
            case Values.FOR_BFS_CHOICE -> new BfsSolver();
            case Values.FOR_KRUSKAL_CHOICE -> new IterationSolver();
            default -> throw new AssertionError();
        };
    }


    /**
     * <p>Запрашивает размеры лабиринта, алгоритм для генерации. Выводит лабиринт. Запрашивает начальную и конечную
     * точки для поиска пути в лабиринте. Выводит лабиринт с нарисованным путём между заданными точками.</p>
     */
    public void start() {
        // Ввод размера лабиринта
        out.println("Введите размер лабиринта (высоту, ширину):");
        int height = validateInput(Values.MAX_MAZE_SIZE_INPUT, Values.INPUT_MAZE_SIZE_ERROR);
        int width = validateInput(Values.MAX_MAZE_SIZE_INPUT, Values.INPUT_MAZE_SIZE_ERROR);

        // Выбор алгоритма генерации
        out.println(new StringJoiner(System.lineSeparator()).add(Values.OUT_FOR_CHOICE)
            .add(Values.FOR_PRIM_CHOICE + ". Сгенерировать лабиринт с помощью алгоритма Прима.")
            .add(Values.FOR_KRUSKAL_CHOICE + ". Сгенерировать лабиринт с помощью алгоритма Краскала."));
        Maze maze = generatorChoice().generate(height, width);

        // Вывод лабиринта
        out.println(Renderer.getString(maze));

        // Ввод начальной и конечной точки пути
        out.println("Введите начальную точку (номер строки, номер столбца):");
        Coordinate start = pointInput(maze);
        out.println("Введите конечную точку (номер строки, номер столбца):");
        Coordinate end = pointInput(maze);

        // Выбор алгоритма генерации
        out.println(new StringJoiner(System.lineSeparator()).add(Values.OUT_FOR_CHOICE)
            .add(Values.FOR_PRIM_CHOICE + ". Сгенерировать решение с помощью алгоритма поиска в ширину.")
            .add(Values.FOR_KRUSKAL_CHOICE + ". Сгенерировать лабиринт с помощью итерационного поиска пути в графе."));

        List<Coordinate> path = solverChoice().solve(maze, start, end);

        // Вывод лабиринта с нарисованным путём
        out.println(Renderer.getString(maze, path));
    }
}
