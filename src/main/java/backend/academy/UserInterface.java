package backend.academy;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.Scanner;
import java.util.StringJoiner;

public class UserInterface {
    private final PrintStream out;
    private final Scanner in;

    public UserInterface(PrintStream out, InputStream in) {
        this.in = new Scanner(in, Charset.defaultCharset());
        this.out = out;
    }

    /* Ввод положительного целого числа */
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

    public void start () {
        out.println("Введите размер лабиринта (высоту, ширину):");
        int height = choice(10000, "Ошибка: зачем такое большое число...");
        int width = choice(10000, "Ошибка: зачем такое большое число...");

        out.println(new StringJoiner(System.lineSeparator())
            .add("Выберете:")
            .add("1. Сгенерировать лабиринт с помощью алгоритма Прима.")
            .add("2. Сгенерировать лабиринт с помощью алгоритма Краскала."));
        Maze maze;
        switch (choice(3, "Ошибка: введите число 1 или 2!")) {
            case 1 -> maze = PrimGenerator.generate(height, width);
            case 2 -> maze = KruskalGenerator.generate(height, width);
            default -> throw new AssertionError();
        }
        out.println(Renderer.getString(maze));
        System.out.println("Введите начальную точку (номер строки, номер столбца):");
        Coordinate start = new Coordinate(
            choice(maze.height() - 1, "Ошибка: введите номер строки, которая есть в лабиринте!"),
            choice(maze.width() - 1, "Ошибка: введите номер столбца, который есть в лабиринте!"));
        System.out.println("Введите конечную точку:");
        Coordinate end = new Coordinate(
            choice(maze.height() - 1, "Ошибка: введите номер строки, которая есть в лабиринте!"),
            choice(maze.width() - 1, "Ошибка: введите номер столбца, который есть в лабиринте!"));
        out.println(Renderer.getString(maze, Solver.solve(maze, start, end)));
    }
}
