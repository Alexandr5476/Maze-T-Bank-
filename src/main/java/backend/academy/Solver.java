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
public final class Solver {

    /**
     * <p>Ищет клетки смежные с заданной клеткой, которые не является стеной. То есть такие клетки, в которые можно
     * передвинуться из текущей клетки.</p>
     * @param maze готовый лабиринт
     * @param current координаты заданной клетки
     * @return массив смежных свободных клеток
     */
    private static ArrayList<Coordinate> getAdjacent(Maze maze, Coordinate current) {
        ArrayList<Coordinate> result = new ArrayList<>();
        if (current.row() + 1 < maze.height() && maze.getType(current.shiftRow(1)) == Cell.PASSAGE) {
            result.add(current.shiftRow(1));
        }
        if (current.row() - 1 > 0 && maze.getType(current.shiftRow(-1)) == Cell.PASSAGE) {
            result.add(current.shiftRow(-1));
        }
        if (current.col() + 1 < maze.width() && maze.getType(current.shiftCol(1)) == Cell.PASSAGE) {
            result.add(current.shiftCol(1));
        }
        if (current.col() - 1 > 0 && maze.getType(current.shiftCol(-1)) == Cell.PASSAGE) {
            result.add(current.shiftCol(-1));
        }
        return result;
    }

    /**
     * <p>Ищет путь в лабиринте между двумя заданными точками, используя Алгоритм поиска в ширину.</p>
     * @param maze готовый лабиринт
     * @param start координаты начальной точки пути
     * @param end координаты конечной точки пути
     * @return массив координат точек пути
     */
    public static List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end) {
        ArrayDeque<Coordinate> que = new ArrayDeque<>();
        que.addLast(start);

        // В path: ключ --- некоторая точка, значение --- из какой точки мы пришли в неё
        Map<Coordinate, Coordinate> path = new HashMap<>();

        Set<Coordinate> visited = new HashSet<>();
        visited.add(start);

        while (!que.isEmpty()) {
            Coordinate current = que.removeFirst();
            for (Coordinate c: getAdjacent(maze, current)) {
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

