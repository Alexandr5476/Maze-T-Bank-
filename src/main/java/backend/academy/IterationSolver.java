package backend.academy;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.experimental.UtilityClass;

@UtilityClass
public class IterationSolver {

    /**
     * <p>Находит все множества соседей точки start, расположенных на расстоянии одной точки от неё, двух точек,
     * трёх и т.д., пока не встретится множество соседей, содержащее точку end. Соседи &ndash; это точки, в которые
     * можно передвинуться из текущей точки (за один шаг).
     *
     * @param maze готовый лабиринт, в котором нужно искать множества соседей
     * @param start начальная точка, для которой ищем множества соседей
     * @param end точка, которая должна входить в последнее множество соседей
     * @return список, в котором на нулевом месте множество только из точки start, на первом месте множество соседей
     * точки start, на втором и на каждом следующем месте &ndash; множество соседей всех точек из предыдущего множества.
     * На последнем месте расположено то множество, в котором содержится точка end.
     */
    private static List<Set<Coordinate>> getIterationSets(Maze maze, Coordinate start, Coordinate end) {
        List<Set<Coordinate>> result = new ArrayList<>(maze.height() * maze.width());
        result.add(new HashSet<>(Set.of(start)));
        while (true) {
            var forMaven = result.getLast();
            if (forMaven.contains(end)) {
                break;
            }
            HashSet<Coordinate> toAdd = new HashSet<>();
            for (Coordinate c: forMaven) {
                toAdd.addAll(maze.getAdjacentCells(c));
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
    public static List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end) {
        ArrayList<Coordinate> result = new ArrayList<>();

        var startIterations = getIterationSets(maze, start, end);
        int currentstartIteration = startIterations.size() - 1;

        for (var set: getIterationSets(maze, end, start)) {
            var a = startIterations.get(currentstartIteration);
            a.retainAll(set); // Пересечение множеств
            if (a.size() != 1) {
                throw new AssertionError(a.size());
            }
            --currentstartIteration;
            result.addAll(a);
        }
        return result;
    }

}
