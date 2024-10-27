package backend.academy;

import it.unimi.dsi.fastutil.Pair;
import java.security.SecureRandom;
import java.util.ArrayList;

public class KruskalGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    static public Maze generate (int height, int width) {
        Maze maze = BaseGenerator.generate(height, width);

        //new Renderer(maze);
        height += ((height - 1) % 2);
        width += ((width - 1) % 2);

        var edges = maze.getEdges();

        // массив индексов
        ArrayList<Integer> index = new ArrayList<>();
        for (int i = 0; i < edges.size(); i++) {
            index.add(i);
        }

        // перемешивание индексов
        for (int i = 0; i < edges.size(); i++) {
            int j = RANDOM.nextInt(edges.size());
            if (j != i) {
                int tmp = index.get(i);
                index.set(i, index.get(j));
                index.set(j, tmp);
            }
        }

        DisjointSet dsu = new DisjointSet(); // для слияния деревьев

        // добавляем каждую клеточку в dsu
        for (int i = 1; i < height; i += 2) {
            for (int j = 1; j < width; j += 2) {
                dsu.makeTree(new Coordinate(i, j));
            }
        }

        // куда будем сохранять клеточки, где нужно сделать проход
        ArrayList<Pair<Coordinate, Coordinate>> newEdges = new ArrayList<>();

        // проходим по массиву рёбер, используя массив индексов
        for (int i: index) {
            Coordinate a = edges.get(i).first(); // один конец ребра
            Coordinate b = edges.get(i).second(); // второй конец ребра
            if (dsu.union(a, b)) {  // если вершины из разных деревьев
                newEdges.add(edges.get(i)); // то добавляем это ребро в те, которые буду входить в лабиринт
            }
        }

        // делаем проходы
        for (var edge: newEdges) {
            maze.makePassage(edge.first(), edge.second());
        }

        return maze;

    }
}
