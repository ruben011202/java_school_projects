public class Pawn extends Piece {
        int direction;
    public Pawn(String name, int row, int col, boolean direction) {
        super(name, row, col);
        super.threateningDirection = "PawnCapture";
        this.direction = direction ? 1 : -1;
        //1 for downwards, -1 for upwards
    }
    public int getDirection() {
        return this.direction;
    }
    
}
