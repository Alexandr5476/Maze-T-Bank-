package backend.academy;

import java.security.SecureRandom;
import lombok.experimental.UtilityClass;

@UtilityClass
public class Values {
    public static final int NUMBER_OF_WALLS_AT_THE_EDGES = 2;
    public static final int DISTANCE_BETWEEN_NODES = 2;

    public static final SecureRandom RANDOM = new SecureRandom();

    public static final String EMPTY_STRING = "";
    public static final String NUM_MARKER_SEPARATOR = "  ";
    public static final String TOP_LEFT_MARGIN = "     ";
    public static final String SPECIAL_MARGIN = "     \u202F"; // Символ с этим кодом это тонкий пробел
    public static final String BOTTOM_LEFT_MARGIN = TOP_LEFT_MARGIN + NUM_MARKER_SEPARATOR;
    public static final String NUM_FORMAT = " %3d";
    public static final String UP_MARKER = "▲▲";
    public static final String LOW_MARKER = "▼▼";
    public static final String LEFT_MARKER = "%3d ⯇";

    /**
     * Один квадратик стены лабиринта для рисования лабиринта в консоли.
     */
    public static final String WALL_MARKER = "██";

    /**
     * Один квадратик, обозначающий, что через него проходит путь в лабиринте.
     */
    public static final String PATH_MARKER = "\u2009\u2009•\u2009"; // Символ с этим кодом это другой тонкий пробел

    /**
     * Один пустой квадратик, чтобы рисовать проходы в лабиринте.
     */
    public static final String PASSAGE_MARKER = NUM_MARKER_SEPARATOR;

    public static final int MAX_MAZE_SIZE_INPUT = 10000;
    public static final int FOR_PRIM_CHOICE = 1;
    public static final int FOR_KRUSKAL_CHOICE = 2;
    public static final int MAX_FOR_MAZE_ALGORITHM_CHOICE = 3;

    public static final int FOR_BFS_CHOICE = 1;
    public static final int FOR_ITERATION_CHOICE = 2;
    public static final int MAX_FOR_PATH_ALGORITHM_CHOICE = 3;

    public static final String ILI_FOR_MAVEN = " или ";
    public static final String BEGINNING_OF_ERROR_MESSAGE = "Can't make passage";
    public static final String FOR_WALL_ERROR = "You can't %s your path at %s. This is a wall.";
    public static final String END_OF_ERROR_MESSAGE = ") is out of maze.";

    public static final String INPUT_MAZE_SIZE_ERROR = "Ошибка: введите положительное число, меньшее "
        + MAX_MAZE_SIZE_INPUT + "!";
    public static final String BEGINNING_OF_INPUT_ERROR = "Ошибка: введите число ";
    public static final String INPUT_MAZE_ALGORITHM_CHOICE_ERROR = BEGINNING_OF_INPUT_ERROR
        + Values.FOR_PRIM_CHOICE + Values.ILI_FOR_MAVEN + Values.FOR_KRUSKAL_CHOICE + "!";
    public static final String OUT_FOR_CHOICE = "Выберете:";
    public static final String INPUT_SOLVER_ALGORITHM_CHOICE_ERROR = BEGINNING_OF_INPUT_ERROR
        + Values.FOR_BFS_CHOICE + Values.ILI_FOR_MAVEN + Values.FOR_ITERATION_CHOICE + "!";

}
