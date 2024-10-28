package backend.academy;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PrimGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    static public Maze generate(int height, int width) {
        Maze maze = new Maze(height, width);

        Coordinate start = new Coordinate(RANDOM.nextInt(height / 2) * 2 + 1,
                                           RANDOM.nextInt(height / 2) * 2 + 1);

        Set<Coordinate> visited = new HashSet<>();
        visited.add(start);

        List<Coordinate> border = maze.getNeighbours(start);

        Coordinate current;
        while (!border.isEmpty()) {
            current = border.get(RANDOM.nextInt(border.size()));

            ArrayList<Coordinate> forChoice = new ArrayList<>(); // Для выбора с какой из внутренних вершин соединить
            for (Coordinate c: maze.getNeighbours(current)) {
                if (visited.contains(c)) {
                    forChoice.add(c);
                }
            }

            Coordinate internalVertex = forChoice.get(RANDOM.nextInt(forChoice.size()));
            maze.makePassage(internalVertex, current);

            border.remove(current);
            if (!visited.add(current)) {
                throw new AssertionError(current);
            }

            for (Coordinate c: maze.getNeighbours(current)) {
                if (!border.contains(c) && !visited.contains(c)) {
                    border.add(c);
                }
            }
        }
        return maze;
    }
}
