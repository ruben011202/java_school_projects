public class Queen extends Piece {
    public Queen(String name, int row, int col) {
        super(name, row, col);
        super.threateningDirection = "VerticalN,HorizontalN,AllDiagonalN";
    }
}
