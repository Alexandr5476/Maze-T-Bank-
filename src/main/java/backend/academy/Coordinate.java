package backend.academy;

public record Coordinate(int row, int col) {

    /**
     * <p>Создаёт сдвинутую по столбцу координату</p>
     * @param i на сколько нужно сдвинуть координату
     * @return сдвинутую координату
     */
    Coordinate shiftRow(int i) {
        return new Coordinate(row + i, col);
    }

    /**
     * <p>Создаёт сдвинутую по строке координату</p>
     * @param i на сколько нужно сдвинуть координату
     * @return сдвинутую координату
     */
    Coordinate shiftCol(int i) {
        return new Coordinate(row, col + i);
    }
}
