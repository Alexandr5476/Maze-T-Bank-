package backend.academy.samples;

import backend.academy.maze.Coordinate;
import backend.academy.maze.Maze;
import backend.academy.maze.Renderer;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import java.util.StringJoiner;

import static backend.academy.Values.BOTTOM_LEFT_MARGIN;
import static backend.academy.Values.LOW_MARKER;
import static backend.academy.Values.NUM_FORMAT;
import static backend.academy.Values.UP_MARKER;
import static backend.academy.Values.PATH_MARKER;
import static backend.academy.Values.WALL_MARKER;
import static backend.academy.Values.PASSAGE_MARKER;
import static backend.academy.Values.SPECIAL_MARGIN;
import static backend.academy.Values.TOP_LEFT_MARGIN;
import static backend.academy.Values.NUM_MARKER_SEPARATOR;
import static backend.academy.Values.LEFT_MARKER;

public class RenderTest {
    private static final String mazeString = new StringJoiner(System.lineSeparator())
        .add(TOP_LEFT_MARGIN + String.format(NUM_FORMAT, 1) + String.format(NUM_FORMAT, 3) + String.format(NUM_FORMAT, 5) + String.format(NUM_FORMAT, 7) + String.format(NUM_FORMAT, 9) + String.format(NUM_FORMAT, 11))
        .add(TOP_LEFT_MARGIN + (NUM_MARKER_SEPARATOR + UP_MARKER).repeat(6))
        .add(SPECIAL_MARGIN + WALL_MARKER.repeat(13))
        .add(String.format(LEFT_MARKER, 1) + WALL_MARKER + PASSAGE_MARKER + WALL_MARKER + PASSAGE_MARKER.repeat(9) + WALL_MARKER)
        .add(String.format(LEFT_MARKER, 2) + WALL_MARKER + PASSAGE_MARKER + WALL_MARKER.repeat(5) + PASSAGE_MARKER + WALL_MARKER + PASSAGE_MARKER + WALL_MARKER.repeat(3))
        .add(String.format(LEFT_MARKER, 3) + WALL_MARKER + PASSAGE_MARKER.repeat(7) + WALL_MARKER + PASSAGE_MARKER.repeat(3) + WALL_MARKER)
        .add(String.format(LEFT_MARKER, 4) + WALL_MARKER + PASSAGE_MARKER + WALL_MARKER.repeat(7) + PASSAGE_MARKER + WALL_MARKER + PASSAGE_MARKER + WALL_MARKER)
        .add(String.format(LEFT_MARKER, 5) + WALL_MARKER + PASSAGE_MARKER.repeat(3) + WALL_MARKER + PASSAGE_MARKER.repeat(5) + WALL_MARKER + PASSAGE_MARKER + WALL_MARKER)
        .add(SPECIAL_MARGIN + WALL_MARKER.repeat(13))
        .add(BOTTOM_LEFT_MARGIN + (NUM_MARKER_SEPARATOR + LOW_MARKER).repeat(5))
        .add(BOTTOM_LEFT_MARGIN + String.format(NUM_FORMAT, 2) + String.format(NUM_FORMAT, 4) + String.format(NUM_FORMAT, 6) + String.format(NUM_FORMAT, 8) + String.format(NUM_FORMAT, 10)).toString();

    private static final String pathString = new StringJoiner(System.lineSeparator())
        .add(TOP_LEFT_MARGIN + String.format(NUM_FORMAT, 1) + String.format(NUM_FORMAT, 3) + String.format(NUM_FORMAT, 5) + String.format(NUM_FORMAT, 7) + String.format(NUM_FORMAT, 9) + String.format(NUM_FORMAT, 11))
        .add(TOP_LEFT_MARGIN + (NUM_MARKER_SEPARATOR + UP_MARKER).repeat(6))
        .add(SPECIAL_MARGIN + WALL_MARKER.repeat(13))
        .add(String.format(LEFT_MARKER, 1) + WALL_MARKER + PATH_MARKER + WALL_MARKER + PASSAGE_MARKER.repeat(4) + PATH_MARKER.repeat(3) + PASSAGE_MARKER.repeat(2)+ WALL_MARKER)
        .add(String.format(LEFT_MARKER, 2) + WALL_MARKER + PATH_MARKER + WALL_MARKER.repeat(5) + PATH_MARKER + WALL_MARKER + PATH_MARKER + WALL_MARKER.repeat(3))
        .add(String.format(LEFT_MARKER, 3) + WALL_MARKER + PATH_MARKER.repeat(7) + WALL_MARKER + PATH_MARKER.repeat(3) + WALL_MARKER)
        .add(String.format(LEFT_MARKER, 4) + WALL_MARKER + PASSAGE_MARKER + WALL_MARKER.repeat(7) + PASSAGE_MARKER + WALL_MARKER + PATH_MARKER + WALL_MARKER)
        .add(String.format(LEFT_MARKER, 5) + WALL_MARKER + PASSAGE_MARKER.repeat(3) + WALL_MARKER + PASSAGE_MARKER.repeat(5) + WALL_MARKER + PATH_MARKER + WALL_MARKER)
        .add(SPECIAL_MARGIN + WALL_MARKER.repeat(13))
        .add(BOTTOM_LEFT_MARGIN + (NUM_MARKER_SEPARATOR + LOW_MARKER).repeat(5))
        .add(BOTTOM_LEFT_MARGIN + String.format(NUM_FORMAT, 2) + String.format(NUM_FORMAT, 4) + String.format(NUM_FORMAT, 6) + String.format(NUM_FORMAT, 8) + String.format(NUM_FORMAT, 10)).toString();

    private static final int[] testMaze = {1, 4, 1, 6, 1, 8, 1, 10, 2, 1, 2, 7, 2, 9, 3, 2, 3, 4, 3, 6, 3, 10, 4, 1, 4,
        9, 4, 11, 5, 2, 5, 6, 5, 8};
    private static final int[] testPath = {1, 1, 2, 1, 3, 1, 3, 2, 3, 3, 3, 4, 3, 5, 3, 6, 3, 7, 2, 7, 1, 7, 1, 8, 1, 9,
        2, 9, 3, 9, 3, 10, 3, 11, 4, 11, 5, 11};
    private static final List<Coordinate> path = Coordinate.of(testPath);
    private static final Maze maze = new Maze(5, 11);

    @BeforeAll
    static void beforeAll() {
        for (int i = 0; i < testMaze.length - 1; i += 2) {
            maze.setPassage(testMaze[i], testMaze[i + 1]);
        }
    }


    @Test
    void mazeTest() {
        assertEquals(mazeString, Renderer.getString(maze));
    }


    @Test
    void pathTest() {
        assertEquals(pathString, Renderer.getString(maze, path));
    }
}
