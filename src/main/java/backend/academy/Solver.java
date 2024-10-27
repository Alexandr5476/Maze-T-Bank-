package backend.academy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Solver {

    static private ArrayList<Coordinate> getAdjacent (Maze maze, Coordinate cur) {
        ArrayList<Coordinate> result = new ArrayList<>();
        if (cur.row() + 1 < maze.height() && maze.getType(cur.shiftRow(1)) == Cell.Type.PASSAGE) {
            result.add(cur.shiftRow(1));
        }
        if (cur.row() - 1 > 0 && maze.getType(cur.shiftRow(-1)) == Cell.Type.PASSAGE) {
            result.add(cur.shiftRow(-1));
        }
        if (cur.col() + 1 < maze.width() && maze.getType(cur.shiftCol(1)) == Cell.Type.PASSAGE) {
            result.add(cur.shiftCol(1));
        }
        if (cur.col() - 1 > 0 && maze.getType(cur.shiftCol(-1)) == Cell.Type.PASSAGE) {
            result.add(cur.shiftCol(-1));
        }
        //System.out.println("cur = " + cur);
        //System.out.println("res = " + result);
        //new Renderer().render(maze);
        return result;
    }

    static public List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end) {
        ArrayDeque<Coordinate> que = new ArrayDeque<>();
        que.addLast(start);
        Map<Coordinate, Coordinate> path = new HashMap<>();
        Map<Coordinate, Boolean> visited = new HashMap<>();

        for (int i = 1; i < maze.height(); ++i) {
            for (int j = 1; j < maze.width(); ++j) {
                visited.put(new Coordinate(i, j), false);
            }
        }
        visited.put(start, true);

        while (!que.isEmpty()) {
            Coordinate cur = que.removeFirst();

            //System.out.println("cur = " + cur);
            for (Coordinate i: getAdjacent(maze, cur)) {
                if (maze.getType(i) == Cell.Type.WALL) {
                    throw new AssertionError(i);
                }
                //System.out.println(getAdjacent(maze, cur));
                if (!visited.get(i)) {
                    que.addLast(i);
                    visited.put(i, true);
                    path.put(i, cur);
                }
            }

        }
        List<Coordinate> result = new ArrayList<>();
        result.add(end);
        //System.out.println(path);
        while (end != start) {
            //System.out.println(end);
            end = path.get(end);
            result.add(end);
        }
        return result;
    }
}

