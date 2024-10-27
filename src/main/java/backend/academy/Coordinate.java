package backend.academy;

public record Coordinate(int row, int col) {

    Coordinate shiftRow(int i) {
        return new Coordinate(row + i, col);
    }

    Coordinate shiftCol(int i) {
        return new Coordinate(row, col + i);
    }
}
