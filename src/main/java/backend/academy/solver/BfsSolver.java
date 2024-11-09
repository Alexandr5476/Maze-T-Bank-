package backend.academy.solver;

import backend.academy.maze.Coordinate;
import backend.academy.maze.Maze;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class BfsSolver implements Solver {
    /* Из map, где хранится точка и из какой точки можно в неё прийти,
     * делает массив координат, содержащий путь от start до end
     */
    private ArrayList<Coordinate> pathWriter(
        HashMap<Coordinate, Coordinate> pathMap, Coordinate start, Coordinate end) {
        ArrayList<Coordinate> path = new ArrayList<>();
        path.add(end);
        var toWriteOnPath = end;
        while (toWriteOnPath != start) {
            toWriteOnPath = pathMap.get(toWriteOnPath);
            if (toWriteOnPath == null) {
                pathExistenceError(start, end);
            }
            path.add(toWriteOnPath);
        }
        return path;
    }

    /**
     * <p>Ищет путь в лабиринте между двумя заданными точками, используя алгоритм поиска в ширину.</p>
     *
     * @param maze готовый лабиринт
     * @param start координаты начальной точки пути
     * @param end координаты конечной точки пути
     * @return массив координат точек пути, в порядке от end (нулевой элемент) до start (последний элемент)
     */
    public List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end) {
        pointsCorrectnessChecker(maze, start, end);
        if (start.equals(end)) {
            return List.of(start);
        }

        ArrayDeque<Coordinate> que = new ArrayDeque<>();
        que.addLast(start);

        // В path: ключ --- некоторая точка, значение --- из какой точки мы пришли в неё
        HashMap<Coordinate, Coordinate> pathMap = new HashMap<>();

        Set<Coordinate> visited = new HashSet<>();
        visited.add(start);

        while (!que.isEmpty()) {
            Coordinate current = que.removeFirst();
            for (Coordinate c: maze.getAdjacentCells(current)) {
                if (visited.add(c)) {
                    que.addLast(c);
                    pathMap.put(c, current);
                }
            }
        }
        // Записываем путь в массив координат и возвращаем
        return pathWriter(pathMap, start, end);
    }
}

