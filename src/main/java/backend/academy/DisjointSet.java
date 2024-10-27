package backend.academy;

import java.util.HashMap;
import java.util.Map;

public class DisjointSet {
    final private Map<Coordinate, Coordinate> parent = new HashMap<>();
    final private Map<Coordinate, Integer> rank = new HashMap<>();

    public void makeTree(Coordinate coordinate) {
        parent.put(coordinate, coordinate);
        rank.put(coordinate, 0);
    }

    private Coordinate rootFind(Coordinate coordinate) {
        Coordinate c = parent.get(coordinate);
        if (coordinate.equals(c)) {
            return c;
        }
        parent.put(coordinate, rootFind(c));
        return rootFind(c);
    }

    public boolean union(Coordinate a, Coordinate b)
    {
        Coordinate aRoot = rootFind(a);
        Coordinate bRoot = rootFind(b);

        if (aRoot.equals(bRoot)) {
            return false;
        }

        if (rank.get(aRoot) > rank.get(bRoot)) {
            parent.put(bRoot, aRoot);
        }
        else if (rank.get(aRoot) < rank.get(bRoot)) {
            parent.put(aRoot, bRoot);
        }
        else {
            parent.put(aRoot, bRoot);
            rank.put(bRoot, rank.get(bRoot) + 1);
        }
        return true;


    }

}
