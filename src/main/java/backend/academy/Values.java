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
    public static final String BOTTOM_LEFT_MARGIN = TOP_LEFT_MARGIN + NUM_MARKER_SEPARATOR;
    public static final String NUM_FORMAT = " %3d";
    public static final String UP_MARKER = "▲▲";
    public static final String LOW_MARKER = "▼▼";
    public static final String LEFT_MARKER = "%3d ⯇";
    public static final String SPECIAL_MARGIN = "     \u202F"; // Символ с этим кодом это тонкий пробел
    public static final String PATH_MARKER = "\u2009\u2009•\u2009"; // Символ с этим кодом это другой тонкий пробел
    public static final String WALL_MARKER = "██";
    public static final String PASSAGE_MARKER = NUM_MARKER_SEPARATOR;

    public static final int MAX_MAZE_SIZE_INPUT = 10000;
    public static final int FOR_PRIM_CHOICE = 1;
    public static final int FOR_KRUSKAL_CHOICE = 2;
    public static final int MAX_FOR_MAZE_ALGORITHM_CHOICE = 3;

    public static final int FOR_BFS_CHOICE = 1;
    public static final int FOR_ITERATION_CHOICE = 2;
    public static final int MAX_FOR_PATH_ALGORITHM_CHOICE = 3;

    public static final String ILI_FOR_MAVEN = " или ";

}
