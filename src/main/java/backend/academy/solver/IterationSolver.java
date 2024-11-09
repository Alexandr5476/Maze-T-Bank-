package backend.academy.solver;

import backend.academy.maze.Coordinate;
import backend.academy.maze.Maze;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class IterationSolver implements Solver {
    /**
     * <p>Находит все множества соседей точки start, расположенных на расстоянии одной точки от неё, двух точек,
     * трёх и т.д., пока не встретится множество соседей, содержащее точку end. Соседи &ndash; это точки, в которые
     * можно передвинуться из текущей точки (за один шаг).</p>
     *
     * @param maze готовый лабиринт, в котором нужно искать множества соседей
     * @param start начальная точка, для которой ищем множества соседей
     * @param end точка, которая должна входить в последнее множество соседей
     * @return список, в котором на нулевом месте множество только из точки start, на первом месте множество соседей
     * точки start, на втором и на каждом следующем месте &ndash; множество соседей всех точек из предыдущего множества.
     * На последнем месте расположено то множество, в котором содержится точка end.
     */
    private List<Set<Coordinate>> getIterationSets(Maze maze, Coordinate start, Coordinate end) {
        List<Set<Coordinate>> result = new ArrayList<>(maze.height() * maze.width());
        result.add(new HashSet<>(Set.of(start)));
        while (true) {
            var previousSet = result.getLast();
            if (previousSet.contains(end)) {
                break;
            }
            HashSet<Coordinate> toAdd = new HashSet<>();
            for (Coordinate c: previousSet) {
                toAdd.addAll(maze.getAdjacentCells(c));
            }
            if (toAdd.equals(previousSet)) {
                pathExistenceError(start, end);
            }
            result.add(toAdd);
        }
        return result;
    }


    /**
     * <p>Ищет путь в лабиринте между двумя заданными точками, используя итерационный алгоритм поиска пути в графе
     * (<a href="http://sitito.cs.msu.ru/index.php/SITITO/article/view/786/838">описание алгоритма</a>).</p>
     *
     * @param maze готовый лабиринт
     * @param start координаты начальной точки пути
     * @param end координаты конечной точки пути
     * @return массив координат точек пути, в порядке от end (нулевой элемент) до start (последний элемент)
     */
    public List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end) {
        pointsCorrectnessChecker(maze, start, end);
        ArrayList<Coordinate> result = new ArrayList<>();

        var startIterations = getIterationSets(maze, start, end);
        int currentstartIteration = startIterations.size() - 1;

        for (var set: getIterationSets(maze, end, start)) {
            var a = startIterations.get(currentstartIteration);
            a.retainAll(set); // Пересечение множеств
            --currentstartIteration;
            // Если есть несколько путей, то в пересечении может быть не одна точка, но добавляем одну любую
            result.add(List.of(a.iterator().next()).getFirst());
        }
        return result;
    }
}
