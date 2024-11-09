package backend.academy.generator;

import backend.academy.maze.Coordinate;
import java.util.HashMap;
import java.util.Map;


final class DisjointSet {
    /* В parent: ключ --- некоторая вершина, значение --- её предок (это не обязательно родитель,
     * для более быстрого поиска корня дерева, в котором содержится эта вершина).
     * Родителем корня считаем его самого.
     */
    private final Map<Coordinate, Coordinate> parent = new HashMap<>();

    // В rank: ключ --- некоторая вершина, значение --- высота её поддерева.
    private final Map<Coordinate, Integer> rank = new HashMap<>();

    /**
     * <p>Создаёт дерево с одним узлом</p>
     * @param coordinate узел для дерева
     */
    public void makeTree(Coordinate coordinate) {
        parent.put(coordinate, coordinate);
        rank.put(coordinate, 0);
    }


    /**
     * <p>Рекурсивно ищет корень дерева, содержащего заданную вершину.</p>
     *
     * @param coordinate вершина, для которой нужно найти корень её дерева
     * @return корень дерева
     */
    private Coordinate rootFind(Coordinate coordinate) {
        Coordinate c = parent.get(coordinate);
        if (coordinate.equals(c)) {
            return c;
        }
        parent.put(coordinate, rootFind(c)); // Эвристика сжатия пути
        return rootFind(c);
    }


    /**
     * <p>Слияние двух деревьев в одно. Заданы вершины из этих деревьев. Сначала выполняется поиск корней этих деревьев.
     * Потом деревья объединяются, если вершины были из разных деревьев.</p>
     *
     * @param a одна вершина
     * @param b другая вершина
     * @return true, если вершины были из разных деревьев и их получилось объединить,
     * false, если вершины были из одного дерева, и объединять не нужно
     */
    public boolean union(Coordinate a, Coordinate b) {
        Coordinate aRoot = rootFind(a);
        Coordinate bRoot = rootFind(b);

        if (aRoot.equals(bRoot)) {
            return false;
        }

        // Эвристика уменьшения высоты дерева
        if (rank.get(aRoot) > rank.get(bRoot)) {
            parent.put(bRoot, aRoot);
        } else if (rank.get(aRoot) < rank.get(bRoot)) {
            parent.put(aRoot, bRoot);
        } else {
            parent.put(aRoot, bRoot);
            rank.put(bRoot, rank.get(bRoot) + 1);
        }
        return true;
    }
}
