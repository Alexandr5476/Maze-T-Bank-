package backend.academy;

public class BaseGenerator {
    private BaseGenerator() {}

    static public Maze generate(int height, int width) {

        height += ((height - 1) % 2);
        width += ((width - 1) % 2);

        Maze maze = new Maze(height, width);
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width; ++j) {
                if (i % 2 == 0 || j % 2 == 0) {
                    maze.setType(i, j, Cell.Type.WALL);
                } else {
                    maze.setType(i, j, Cell.Type.PASSAGE);
                }
            }
        }
        return maze;
    }

}
