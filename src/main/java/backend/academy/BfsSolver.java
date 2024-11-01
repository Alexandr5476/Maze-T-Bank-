package backend.academy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.experimental.UtilityClass;

@UtilityClass
public final class BfsSolver {

    /**
     * <p>Ищет путь в лабиринте между двумя заданными точками, используя алгоритм поиска в ширину.</p>
     * @param maze готовый лабиринт
     * @param start координаты начальной точки пути
     * @param end координаты конечной точки пути
     * @return массив координат точек пути, в порядке от end (нулевой элемент) до start (последний элемент)
     */
    public static List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end) {
        if (start.equals(end)) {
            return List.of(start);
        }

        ArrayDeque<Coordinate> que = new ArrayDeque<>();
        que.addLast(start);

        // В path: ключ --- некоторая точка, значение --- из какой точки мы пришли в неё
        Map<Coordinate, Coordinate> path = new HashMap<>();

        Set<Coordinate> visited = new HashSet<>();
        visited.add(start);

        while (!que.isEmpty()) {
            Coordinate current = que.removeFirst();
            for (Coordinate c: maze.getAdjacentCells(current)) {
                if (visited.add(c)) {
                    que.addLast(c);
                    path.put(c, current);
                }
            }
        }
        // Записываем путь в массив координат
        List<Coordinate> result = new ArrayList<>();
        result.add(end);
        var endForMaven = end;
        while (endForMaven != start) {
            endForMaven = path.get(endForMaven);
            result.add(endForMaven);
        }
        return result;
    }
}

