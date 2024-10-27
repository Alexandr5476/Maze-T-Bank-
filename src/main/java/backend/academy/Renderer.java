package backend.academy;

import java.util.List;
import java.util.StringJoiner;

public class Renderer {

    public String num (String plane, Maze maze) {
        StringJoiner strNumUpper = new StringJoiner("");
        StringJoiner strMarkerUpper = new StringJoiner("  ");
        StringJoiner strNumLower = new StringJoiner("");
        StringJoiner strMarkerLower = new StringJoiner("  ");
        strMarkerUpper.add("     ");
        strNumUpper.add("     ");
        strMarkerLower.add("       ");
        strNumLower.add("       ");
        for (int i = 1; i < maze.width() - 1; ++ i) {
            if (i % 2 != 0) {
                strNumUpper.add(String.format(" %3d", i));
                strMarkerUpper.add("▲▲");
            } else {
                strNumLower.add(String.format(" %3d", i));
                strMarkerLower.add("▼▼");
            }
        }
        StringJoiner newPlane = new StringJoiner(System.lineSeparator());
        newPlane
            .add(strNumUpper.toString())
            .add(strMarkerUpper.toString())
            .add(plane)
            .add(strMarkerLower.toString())
            .add(strNumLower.toString());
        System.out.println(newPlane);
        return newPlane.toString();

    }

    public String render(Maze maze, List<Coordinate> path) {
        StringJoiner str = new StringJoiner("");
        StringJoiner col = new StringJoiner(System.lineSeparator());
        str.add("     ");

        str = new StringJoiner("");
        for (int i = 0; i < maze.height(); ++ i) {
            if (i != 0 && i != maze.height() - 1) {
                str.add(String.format("%3d ➜", i));
            } else {
                str.add("     ");
            }
            for (int j = 0; j < maze.width(); ++j) {
                if (path.contains(new Coordinate(i, j))) {
                    str.add("\u2009\u2009•\u2009");
                } else if (maze.getType(i, j) == Cell.Type.WALL) {
                    str.add("██");
                } else if (maze.getType(i, j) == Cell.Type.PASSAGE) {
                    str.add("  ");
                } else {
                    throw new AssertionError();
                }
            }
            col.add(str.toString());
            str = new StringJoiner("");
        }

        num(col.toString(), maze);
        return col.toString();
    }


    public String render(Maze maze) {
        return render(maze, List.of());


    }
}
