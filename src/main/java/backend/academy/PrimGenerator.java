package backend.academy;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PrimGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    static public Maze generate(int height, int width) {
        Maze maze = BaseGenerator.generate(height, width);

        Coordinate current = new Coordinate(5, 3);

        Set<Coordinate> visited = new HashSet<>();
        visited.add(current);

        List<Coordinate> border = maze.getNeighbours(current);

        Coordinate cur;

        while (!border.isEmpty()) {
            cur = border.get(RANDOM.nextInt(border.size()));

            ArrayList<Coordinate> forChoice = new ArrayList<>();
            for (var i: maze.getNeighbours(cur)) {
                if (visited.contains(i)) {
                    forChoice.add(i);
                }
            }

            Coordinate next = forChoice.get(RANDOM.nextInt(forChoice.size()));
            maze.makePassage(next, cur);

            border.remove(cur);
            visited.add(cur);

            for (var i: maze.getNeighbours(cur)) {
                if (!border.contains(i) && !visited.contains(i)) {
                    border.add(i);
                }
            }
        }
        return maze;
    }
}
