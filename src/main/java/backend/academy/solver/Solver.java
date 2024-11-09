package backend.academy.solver;

import backend.academy.Values;
import backend.academy.maze.Cell;
import backend.academy.maze.Coordinate;
import backend.academy.maze.Maze;
import java.util.List;

public interface Solver {
    default void pointsCorrectnessChecker(Maze maze, Coordinate start, Coordinate end) {
        if (start.row() >= maze.height() || start.col() >= maze.width() || start.row() < 0 || start.col() < 0) {
            throw new IllegalArgumentException("Beginning of path (" + start + Values.END_OF_ERROR_MESSAGE);
        }
        if (end.row() >= maze.height() || end.col() >= maze.width() || end.row() < 0 || end.col() < 0) {
            throw new IllegalArgumentException("End of path (" + end + Values.END_OF_ERROR_MESSAGE);
        }
        if (maze.getType(start) == Cell.WALL) {
            throw new IllegalArgumentException(String.format(Values.FOR_WALL_ERROR, "start", start));
        }
        if (maze.getType(end) == Cell.WALL) {
            throw new IllegalArgumentException(String.format(Values.FOR_WALL_ERROR, "finish", end));
        }
    }


    default void pathExistenceError(Coordinate start, Coordinate end) {
        throw new IllegalArgumentException(
            "In this maze there is no path from " + start + " to " + end);
    }


    List<Coordinate> solve(Maze maze, Coordinate start, Coordinate end);
}
