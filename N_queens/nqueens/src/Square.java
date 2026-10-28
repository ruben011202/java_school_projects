public class Square {
    boolean isThreathened;
    boolean hasPiece;
    Piece piece;
    int threats;
    Square() {
        this.isThreathened = false;
        this.hasPiece = false;
        this.piece = null;
        this.threats = 0;
    }
    public void setPiece(Piece piece) {
        if (!this.hasPiece) {
            this.piece = piece;
            this.hasPiece = true;
        }
        else {
            throw new IllegalStateException("Square already has a piece");
        }
    }
    public Piece removePiece() {
        if (this.hasPiece) {
            this.piece = null;
            this.hasPiece = false;
            return this.piece;
        }
        else {
            throw new IllegalStateException("Square does not have a piece");
        }
    }
    public void setThreatened() {
        this.threats++;
        if (this.threats > 0) {
            this.isThreathened = true;
        }
    }
    public void removeThreat() {
        if (this.threats > 0) {
            this.threats--;
        }
        if (this.threats == 0) {
            this.isThreathened = false;
        }
    }
}
