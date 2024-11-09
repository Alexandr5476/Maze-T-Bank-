package backend.academy.maze;

import it.unimi.dsi.fastutil.Pair;
import java.util.ArrayList;
import lombok.Getter;
import static backend.academy.Values.BEGINNING_OF_ERROR_MESSAGE;
import static backend.academy.Values.DISTANCE_BETWEEN_NODES;
import static backend.academy.Values.NUMBER_OF_WALLS_AT_THE_EDGES;

public final class Maze {
    @Getter private final int height;
    @Getter private final int width;
    private final Cell[][] grid;

    /**
     * <p>Инициализирует лабиринт, делая сетку из стен (ставит стены во всех возможных местах). То есть ширина и
     * высота могут быть только нечётной длины.</p>
     * <p>В параметрах нужно передать фактическую высоту и ширину лабиринта, то есть не считая размер крайних стенок и
     * чётность, &ndash; при присваивании значений в поля height и width к ним прибавиться 1,
     * если передано чётное значение, и прибавится 2, то есть две крайние стены. </p>
     *
     * @param userHeight высота пользовательская (то есть без учёта крайних стенок и чётности)
     * @param userWidth ширина пользовательская (то есть без учёта крайних стенок и чётности)
     */
    public Maze(int userHeight, int userWidth) {
        height = userHeight + ((userHeight - 1) % 2) + NUMBER_OF_WALLS_AT_THE_EDGES;
        width = userWidth + ((userWidth - 1) % 2) + NUMBER_OF_WALLS_AT_THE_EDGES;
        grid = new Cell[height][width];
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width; ++j) {
                if (i % 2 == 0 || j % 2 == 0) {
                    grid[i][j] = Cell.WALL;
                } else {
                    grid[i][j] = Cell.PASSAGE;
                }
            }
        }
    }


    /**
     * <p>Позволяет узнать тип клетки лабиринта, находящейся на определённых строке и столбце.</p>
     *
     * @param row номер строки
     * @param col номер столбца
     * @return тип клетки (из {@link Cell})
     */
    public Cell getType(int row, int col) {
        return grid[row][col];
    }

    public Cell getType(Coordinate coordinate) {
        return getType(coordinate.row(), coordinate.col());
    }


    /**
     * <p>Устанавливает тип клетки лабиринта на определённых строке и столбце в PASSAGE (из {@link Cell})</p>
     *
     * @param row номер строки
     * @param col номер столбца
     */
    public void setPassage(int row, int col) {
        grid[row][col] = Cell.PASSAGE;
    }

    public  void setPassage(Coordinate coordinate) {
        setPassage(coordinate.row(), coordinate.col());
    }


    /**
     * <p>Находит соседние клетки (расположенные через одну от заданной), находящиеся внутри лабиринта.
     * Клетки границы не считаются.</p>
     *
     * @param current координаты клетки, для которой нужно найти соседей
     * @return массив соседних клеток
     */
    public ArrayList<Coordinate> getNeighbours(Coordinate current) {
        ArrayList<Coordinate> result = new ArrayList<>();
        if (current.row() + DISTANCE_BETWEEN_NODES < height - 1) {
            result.add(current.shiftRow(DISTANCE_BETWEEN_NODES));
        }
        if (current.row() - DISTANCE_BETWEEN_NODES > 0) {
            result.add(current.shiftRow(-DISTANCE_BETWEEN_NODES));
        }
        if (current.col() + DISTANCE_BETWEEN_NODES < width - 1) {
            result.add(current.shiftCol(DISTANCE_BETWEEN_NODES));
        }
        if (current.col() - DISTANCE_BETWEEN_NODES > 0) {
            result.add(current.shiftCol(-DISTANCE_BETWEEN_NODES));
        }
        return result;
    }


    /**
     *  <p>Делает проход между двумя соседними клетками. Если клетки находятся не через одну или между ними уже есть
     *  проход, то бросится исключение.</p>
     *
     * @param i координата одной клетки
     * @param j координата другой клетки, между которыми нужно сделать проход
     */
    public void makePassage(Coordinate i, Coordinate j) {
        Coordinate toMakePassage;
        String exceptionDistanceMessage = BEGINNING_OF_ERROR_MESSAGE + " because distance from " + i + " to " + j
            + " not " + DISTANCE_BETWEEN_NODES;
        if (i.col() == j.col()) {
            if (Math.abs(i.row() - j.row()) != DISTANCE_BETWEEN_NODES) {
                throw new IllegalArgumentException(exceptionDistanceMessage);
            }
            toMakePassage = j.shiftRow((i.row() - j.row()) / DISTANCE_BETWEEN_NODES);
        } else if (i.row() == j.row()) {
            if (Math.abs(i.col() - j.col()) != DISTANCE_BETWEEN_NODES) {
                throw new IllegalArgumentException(exceptionDistanceMessage);
            }
            toMakePassage = j.shiftCol((i.col() - j.col()) / DISTANCE_BETWEEN_NODES);
        } else {
            throw new IllegalArgumentException(BEGINNING_OF_ERROR_MESSAGE + " between " + i + " and " + j
            + " because they are in different columns and in different rows.");
        }
        if (getType(toMakePassage) != Cell.WALL) {
            throw new IllegalArgumentException(BEGINNING_OF_ERROR_MESSAGE + " because " + toMakePassage
                + " is already passage.");
        }
        setPassage(toMakePassage);
    }


    /**
     * <p>Если считать, что в сетке, которая создаётся при инициализации лабиринта (в {@link Maze}), пустые клетки это
     * вершины графа, и их можно соединять рёбрами между собой, создавая проходы от одной клетке к другой, то этот
     * метод позволяет получить список всех возможных рёбер в сетке. Ребро задаётся как пара координат &ndash; концов
     * ребра.</p>
     *
     * @return массив рёбер
     */
    public ArrayList<Pair<Coordinate, Coordinate>> getEdges() {
        ArrayList<Pair<Coordinate, Coordinate>> result = new ArrayList<>();
        for (int i = 1; i < height; i += DISTANCE_BETWEEN_NODES) {
            for (int j = 1; j < width; j += DISTANCE_BETWEEN_NODES) {
                if (j + DISTANCE_BETWEEN_NODES < width - 1) {
                    result.add(Pair.of(new Coordinate(i, j), new Coordinate(i, j + DISTANCE_BETWEEN_NODES)));
                }
                if (i + DISTANCE_BETWEEN_NODES < height - 1) {
                    result.add(Pair.of(new Coordinate(i, j), new Coordinate(i + DISTANCE_BETWEEN_NODES, j)));
                }
            }
        }
        return result;
    }


    /**
     * <p>Ищет клетки смежные с заданной клеткой, которые не является стеной. То есть такие клетки, в которые можно
     * передвинуться из текущей клетки.</p>
     *
     * @param current координаты заданной клетки
     * @return массив смежных свободных клеток
     */
    public ArrayList<Coordinate> getAdjacentCells(Coordinate current) {
        ArrayList<Coordinate> result = new ArrayList<>();
        if (current.row() + 1 < height() && getType(current.shiftRow(1)) == Cell.PASSAGE) {
            result.add(current.shiftRow(1));
        }
        if (current.row() - 1 > 0 && getType(current.shiftRow(-1)) == Cell.PASSAGE) {
            result.add(current.shiftRow(-1));
        }
        if (current.col() + 1 < width() && getType(current.shiftCol(1)) == Cell.PASSAGE) {
            result.add(current.shiftCol(1));
        }
        if (current.col() - 1 > 0 && getType(current.shiftCol(-1)) == Cell.PASSAGE) {
            result.add(current.shiftCol(-1));
        }
        return result;
    }
}
