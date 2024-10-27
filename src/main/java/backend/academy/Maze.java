package backend.academy;

import it.unimi.dsi.fastutil.Pair;
import lombok.Getter;
import java.util.ArrayList;

public final class Maze {
    @Getter private final int height;
    @Getter private final int width;
    private final Cell[][] grid;

    Maze(int height, int width) {
        this.height = height;
        this.width = width;
        grid = new Cell[height][width];
    }

    Cell.Type getType(int row, int col) {
        return grid[row][col].type();
    }

    Cell.Type getType(Coordinate coordinate) {
        return getType(coordinate.row(), coordinate.col());
    }

    void setType(int row, int col, Cell.Type type) {
        grid[row][col] = new Cell(row, col, type);
    }

    void setType(Coordinate coordinate, Cell.Type type) {
        setType(coordinate.row(), coordinate.col(), type);
    }

    public ArrayList<Coordinate> getNeighbours(Coordinate cur) {
        ArrayList<Coordinate> result = new ArrayList<>();
        if (cur.row() + 2 < height - 1) {
            result.add(cur.shiftRow(2));
        }
        if (cur.row() - 2 > 0) {
            result.add(cur.shiftRow(-2));
        }
        if (cur.col() + 2 < width - 1) {
            result.add(cur.shiftCol(2));
        }
        if (cur.col() - 2 > 0) {
            result.add(cur.shiftCol(-2));
        }
        return result;
    }

    public void makePassage(Coordinate i, Coordinate j) {
        if (i.col() == j.col()) {
            if (Math.abs(i.row() - j.row()) != 2) {
                throw new AssertionError();
            }
            var n = j.shiftRow((i.row() - j.row()) / 2);
            if (getType(n) != Cell.Type.WALL) {
                throw new AssertionError();
            }
            setType(n, Cell.Type.PASSAGE);
        } else if (i.row() == j.row()) {
            if (Math.abs(i.col() - j.col()) != 2) {
                throw new AssertionError();
            }
            var n = j.shiftCol((i.col() - j.col()) / 2);
            if (getType(n) != Cell.Type.WALL) {
                throw new AssertionError();
            }
            setType(n, Cell.Type.PASSAGE);
        } else {
            throw new AssertionError();
        }
    }

    public ArrayList<Pair<Coordinate, Coordinate>> getEdges() {
        ArrayList<Pair<Coordinate, Coordinate>> result = new ArrayList<>();
        for (int i = 1; i < height; i += 2) {
            for (int j = 1; j < width; j += 2) {
                if (j + 2 < width - 1) {
                    result.add(Pair.of(new Coordinate(i, j), new Coordinate(i, j + 2)));
                }
                if (i + 2 < height - 1) {
                    result.add(Pair.of(new Coordinate(i, j), new Coordinate(i + 2, j)));
                }
            }
        }
        return result;
    }
}
