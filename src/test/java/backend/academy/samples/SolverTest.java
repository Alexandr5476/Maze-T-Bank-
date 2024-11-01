package backend.academy.samples;

import backend.academy.BfsSolver;
import backend.academy.Coordinate;
import backend.academy.IterationSolver;
import backend.academy.Maze;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;



public class SolverTest {
    public final static int[] testMaze = {1, 4, 1, 6, 1, 8, 1, 10, 1, 14, 2, 1, 2, 11, 2, 13, 2, 15, 2, 17, 3, 2, 3, 4, 3, 6,
        3, 8, 3, 12, 3, 16, 4, 3, 4, 7, 4, 9, 4, 13, 4, 17, 5, 2, 5, 4, 5, 10, 5, 14, 6, 3, 6, 9, 6, 11, 6, 13, 6, 15,
        7, 4, 7, 16, 8, 1, 8, 5, 8, 7, 8, 11, 8, 13, 8, 15, 8, 17, 9, 2, 9, 4, 9, 6, 9, 10, 9, 12};

    public final static Maze maze = new Maze(9, 17);

    @BeforeAll static void beforeAll() {
        for (int i = 0; i < SolverTest.testMaze.length - 1; i += 2) {
            SolverTest.maze.setPassage(SolverTest.testMaze[i], SolverTest.testMaze[i + 1]);
        }
    }

    @Test
    void SolverTest1() { // Какой-то путь
         ArrayList<Coordinate> pathFromR7C1ToR1C3 = Coordinate.of(7, 1, 8, 1, 9, 1, 9, 2, 9, 3, 9, 4, 9, 5, 8,
             5, 7, 5, 7, 4, 7, 3, 6, 3, 5, 3, 4, 3, 3, 3, 3, 4, 3, 5, 3, 6, 3, 7, 3, 8, 3, 9, 4, 9, 5, 9, 5, 10, 5, 11,
             6, 11, 7, 11, 8, 11, 9, 11, 9, 12, 9, 13, 8, 13, 7, 13, 6, 13, 5, 13, 4, 13, 3, 13, 3, 12, 3, 11, 2, 11, 1,
             11, 1, 10, 1, 9, 1, 8, 1, 7, 1, 6, 1, 5, 1, 4, 1, 3);
        var bfsPath = BfsSolver.solve(maze, new Coordinate(7, 1), new Coordinate(1, 3));
        var iterationPath = IterationSolver.solve(maze, new Coordinate(7, 1), new Coordinate(1, 3));
        assertEquals(pathFromR7C1ToR1C3, bfsPath.reversed());
        assertEquals(pathFromR7C1ToR1C3, iterationPath.reversed());
    }

    @Test
    void SolverTest2() { // Путь из одной точки
        ArrayList<Coordinate> pathFromR7C16ToR7C16 = Coordinate.of(7, 16);
        var bfsPath = BfsSolver.solve(maze, new Coordinate(7, 16), new Coordinate(7, 16));
        var iterationPath = IterationSolver.solve(maze, new Coordinate(7, 16), new Coordinate(7, 16));
        assertEquals(pathFromR7C16ToR7C16, bfsPath);
        assertEquals(pathFromR7C16ToR7C16, iterationPath);
    }

    @Test
    void SolverTest3() { // Уголок
        ArrayList<Coordinate> pathFromR5C14ToR6C15 = Coordinate.of(5, 14, 5, 15, 6, 15);
        var bfsPath = BfsSolver.solve(maze, new Coordinate(5, 14), new Coordinate(6, 15));
        var iterationPath = IterationSolver.solve(maze, new Coordinate(5, 14), new Coordinate(6, 15));
        assertEquals(pathFromR5C14ToR6C15, bfsPath.reversed());
        assertEquals(pathFromR5C14ToR6C15, iterationPath.reversed());
    }

    @Test
    void SolverTest4() { // Горизонтальный путь
        ArrayList<Coordinate> pathFromR1C13ToR1C15 = Coordinate.of(1, 13, 1, 14, 1, 15);
        var bfsPath = BfsSolver.solve(maze, new Coordinate(1, 13), new Coordinate(1, 15));
        var iterationPath = IterationSolver.solve(maze, new Coordinate(1, 13), new Coordinate(1, 15));
        assertEquals(pathFromR1C13ToR1C15, bfsPath.reversed());
        assertEquals(pathFromR1C13ToR1C15, iterationPath.reversed());
    }

    @Test
    void SolverTest5() { // Вертикальный путь
        ArrayList<Coordinate> pathFromR1C17ToR5C17 = Coordinate.of(1, 17, 2, 17, 3, 17, 4, 17, 5, 17);
        var bfsPath = BfsSolver.solve(maze, new Coordinate(1, 17), new Coordinate(5, 17));
        var iterationPath = IterationSolver.solve(maze, new Coordinate(1, 17), new Coordinate(5, 17));
        assertEquals(pathFromR1C17ToR5C17, bfsPath.reversed());
        assertEquals(pathFromR1C17ToR5C17, iterationPath.reversed());
    }

    @Test
    void SolverTest6() { // Путь как перевёрнутая буква 'п'
        ArrayList<Coordinate> pathFromR7C5ToR7C7 = Coordinate.of(7, 5, 8, 5, 9, 5, 9, 6, 9, 7, 8, 7, 7, 7);
        var bfsPath = BfsSolver.solve(maze, new Coordinate(7, 5), new Coordinate(7, 7));
        var iterationPath = IterationSolver.solve(maze, new Coordinate(7, 5), new Coordinate(7, 7));
        assertEquals(pathFromR7C5ToR7C7, bfsPath.reversed());
        assertEquals(pathFromR7C5ToR7C7, iterationPath.reversed());
    }









}
