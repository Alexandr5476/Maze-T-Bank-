package backend.academy.samples;

import backend.academy.maze.Cell;
import backend.academy.maze.Coordinate;
import backend.academy.maze.Maze;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static backend.academy.Values.DISTANCE_BETWEEN_NODES;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class MakePassageTest {
    private static Maze maze;

    @BeforeAll
    static void beforeAll() {
         maze = new Maze(5, 5);
    }


    @Test
    void test1() { // Если всё правильно и на самом деле нужно сделать проход
        Coordinate toTest = new Coordinate(1, 2);
        assertEquals(Cell.WALL, maze.getType(toTest));
        maze.makePassage(new Coordinate(1, 1), new Coordinate(1, 3));
        assertEquals(Cell.PASSAGE, maze.getType(toTest));
    }


    @Test
    void test2() { // Если слишком большое расстояние
        Coordinate first = new Coordinate(1, 1);
        Coordinate second = new Coordinate(1, 5);
        var exception = assertThrowsExactly(IllegalArgumentException.class, () -> maze.makePassage(first, second));
        assertEquals("Can't make passage because distance from " + first + " to " + second + " not " + DISTANCE_BETWEEN_NODES,
            exception.getMessage());

        Coordinate first1 = new Coordinate(1, 1);
        Coordinate second1 = new Coordinate(5, 1);
        exception = assertThrowsExactly(IllegalArgumentException.class, () -> maze.makePassage(first1, second1));
        assertEquals("Can't make passage because distance from " + first + " to " + second1 + " not " + DISTANCE_BETWEEN_NODES,
            exception.getMessage());
    }


    @Test
    void test3() { // Если bp разных столбцов и строчек
        Coordinate first = new Coordinate(1, 1);
        Coordinate second = new Coordinate(3, 5);
        var exception = assertThrowsExactly(IllegalArgumentException.class, () -> maze.makePassage(first, second));
        assertEquals("Can't make passage between " + first + " and " + second + " because they are in different columns and in different rows.",
            exception.getMessage());
    }


    @Test
    void test4() { // Если уже есть проход
        Coordinate first = new Coordinate(1, 1);
        Coordinate toTest = new Coordinate(1, 2);
        Coordinate second = new Coordinate(1, 3);
        maze.setPassage(toTest);
        assertEquals(Cell.PASSAGE, maze.getType(toTest));
        var exception = assertThrowsExactly(IllegalArgumentException.class, () -> maze.makePassage(first, second));
        assertEquals("Can't make passage because " + toTest + " is already passage.",
            exception.getMessage());
    }
}
