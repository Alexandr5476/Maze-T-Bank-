package backend.academy;

import lombok.experimental.UtilityClass;
import java.util.Scanner;
import java.util.StringJoiner;

@UtilityClass
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringJoiner str = new StringJoiner(System.lineSeparator());

        System.out.println("Введите размер лабиринта:");
        int height = sc.nextInt();
        int width = sc.nextInt();

        str.add("Выберете:")
            .add("1. Сгенерировать лабиринт с помощью алгоритма Прима.")
            .add("2. Сгенерировать лабиринт с помощью алгоритма Краскала");
        System.out.println(str);
        Maze maze;
        switch (sc.nextInt()) {
            case 1 -> maze = PrimGenerator.generate(height, width);
            case 2 -> maze = KruskalGenerator.generate(height, width);
            default -> throw new AssertionError("Так нельзя вводить.");
        }

        Renderer r = new Renderer();
        r.render(maze);
        System.out.println("Введите начальную точку:");
        Coordinate start = new Coordinate(sc.nextInt(), sc.nextInt());
        System.out.println("Введите конечную точку:");
        Coordinate end = new Coordinate(sc.nextInt(), sc.nextInt());
        var s = Solver.solve(maze, start, end);
        r.render(maze, s);
    }
}
