package backend.academy.generator;

import backend.academy.maze.Maze;

public interface Generator {
    /**
     * <p>Этот метод должен генерировать лабиринт заданной высоты и ширины.</p>
     *
     * @param height высота пользовательская (то есть без учёта крайних стенок и чётности)
     * @param width ширина пользовательская (то есть без учёта крайних стенок и чётности)
     * @return готовый лабиринт
     */
    Maze generate(int height, int width);
}
