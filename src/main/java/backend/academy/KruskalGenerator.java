package backend.academy;

import java.util.ArrayList;
import lombok.experimental.UtilityClass;
import static backend.academy.Values.RANDOM;

@UtilityClass
public final class KruskalGenerator {
    /**
     * <p>Генерирует лабиринт, используя алгоритм Краскала.</p>
     * @param height высота пользовательская (то есть без учёта крайних стенок и чётности)
     * @param width ширина пользовательская (то есть без учёта крайних стенок и чётности)
     * @return готовый лабиринт
     */
    public static Maze generate(int height, int width) {
        Maze maze = new Maze(height, width);

        var edges = maze.getEdges(); // Получение всех возможных рёбер

        // Массив индексов для прохода по массиву рёбер
        ArrayList<Integer> index = new ArrayList<>();
        for (int i = 0; i < edges.size(); i++) {
            index.add(i);
        }

        // Перемешивание индексов в случайном порядке
        for (int i = 0; i < edges.size(); i++) {
            int j = RANDOM.nextInt(edges.size());
            if (j != i) {
                int tmp = index.get(i);
                index.set(i, index.get(j));
                index.set(j, tmp);
            }
        }

        DisjointSet dsu = new DisjointSet(); // Для слияния деревьев

        // Добавляем каждую клеточку в dsu
        for (int i = 1; i < maze.height(); i += 2) {
            for (int j = 1; j < maze.width(); j += 2) {
                dsu.makeTree(new Coordinate(i, j));
            }
        }

        // Проходим по массиву рёбер, используя массив индексов
        for (int i: index) {
            Coordinate a = edges.get(i).first(); // Один конец ребра
            Coordinate b = edges.get(i).second(); // Другой конец ребра
            if (dsu.union(a, b)) {  // Если вершины из разных деревьев
                maze.makePassage(a, b); // То делаем проход (проводим между ними ребро)
            }
        }
        return maze;
    }
}
