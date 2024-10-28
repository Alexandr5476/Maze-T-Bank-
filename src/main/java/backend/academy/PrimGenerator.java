package backend.academy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.experimental.UtilityClass;
import static backend.academy.Values.RANDOM;

@UtilityClass
public final class PrimGenerator {

    /**
     * <p>Генерирует лабиринт, используя алгоритм Прима.</p>
     * @param height высота пользовательская (то есть без учёта крайних стенок и чётности)
     * @param width ширина пользовательская (то есть без учёта крайних стенок и чётности)
     * @return готовый лабиринт
     */
    public static Maze generate(int height, int width) {
        Maze maze = new Maze(height, width);

        // Начальная точка --- случайная, с нечётными координатами
        Coordinate start = new Coordinate(RANDOM.nextInt(height / 2) * 2 + 1,
                                           RANDOM.nextInt(width / 2) * 2 + 1);

        Set<Coordinate> internal = new HashSet<>(maze.height() * maze.width());
        internal.add(start);

        List<Coordinate> border = maze.getNeighbours(start);

        Coordinate current;
        ArrayList<Coordinate> forChoice = new ArrayList<>();
        while (!border.isEmpty()) {
            // Выбор граничного узла
            current = border.get(RANDOM.nextInt(border.size()));

            // Массив для выбора с каким из внутренних узлов соединить выбранный граничный узел
            forChoice.clear();
            for (Coordinate c: maze.getNeighbours(current)) {
                if (internal.contains(c)) {
                    forChoice.add(c);
                }
            }
            // Соединение со случайной соседней внутренней вершиной
            maze.makePassage(forChoice.get(RANDOM.nextInt(forChoice.size())), current);

            border.remove(current);
            internal.add(current);

            // Добавление новых граничных вершин
            for (Coordinate c: maze.getNeighbours(current)) {
                if (!border.contains(c) && !internal.contains(c)) {
                    border.add(c);
                }
            }
        }
        return maze;
    }
}
