public abstract class Piece {
    String name;
    String threateningDirection;
    int row;
    int col;
    

    public Piece(String name, int row, int col) {
        this.name = name;
        this.threateningDirection = "";
        this.row = row;
        this.col = col;
    }
    public void relocatePiece(int newRow, int newCol) {
        this.row = newRow;
        this.col = newCol;
    }
}
