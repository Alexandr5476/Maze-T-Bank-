package backend.academy.generator;

import backend.academy.maze.Coordinate;
import backend.academy.maze.Maze;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import static backend.academy.Values.RANDOM;

public final class PrimGenerator implements Generator {

    // Выбирает случайную нечётную координату для начальной точки
    private Coordinate randomOddCoordinate(int height, int width) {
        return new Coordinate(
            RANDOM.nextInt(height / 2) * 2 + 1,
            RANDOM.nextInt(width / 2) * 2 + 1);
    }


    // Находит соседние клетки, которые уже добавлены во внутреннее множество
    private List<Coordinate> findInternalNeighbours(Maze maze, Coordinate current, Set<Coordinate> internal) {
        ArrayList<Coordinate> internalNeighbours = new ArrayList<>();
        for (Coordinate neighbour: maze.getNeighbours(current)) {
            if (internal.contains(neighbour)) {
                internalNeighbours.add(neighbour);
            }
        }
        return internalNeighbours;
    }


    // Добавляет новые граничные клетки
    private static void addNewBorderNeighbours(
        Maze maze, Coordinate current,
        List<Coordinate> border, Set<Coordinate> internal) {
        for (Coordinate neighbour : maze.getNeighbours(current)) {
            if (!border.contains(neighbour) && !internal.contains(neighbour)) {
                border.add(neighbour);
            }
        }
    }


    /**
     * <p>Генерирует лабиринт, используя алгоритм Прима.</p>
     * @param height высота пользовательская (то есть без учёта крайних стенок и чётности)
     * @param width ширина пользовательская (то есть без учёта крайних стенок и чётности)
     * @return готовый лабиринт
     */
    public Maze generate(int height, int width) {
        Maze maze = new Maze(height, width);

        // Начальная точка --- случайная, с нечётными координатами
        Coordinate start = randomOddCoordinate(height, width);

        Set<Coordinate> internal = new HashSet<>(maze.height() * maze.width());
        internal.add(start);

        List<Coordinate> border = maze.getNeighbours(start);

        Coordinate current;
        while (!border.isEmpty()) {
            // Выбор граничного узла
            current = border.get(RANDOM.nextInt(border.size()));

            // Соединение со случайной соседней внутренней вершиной
            var internalNeighbours = findInternalNeighbours(maze, current, internal);
            maze.makePassage(internalNeighbours.get(RANDOM.nextInt(internalNeighbours.size())), current);

            border.remove(current);
            internal.add(current);

            // Добавление новых граничных вершин
            addNewBorderNeighbours(maze, current, border, internal);
        }
        return maze;
    }
}
