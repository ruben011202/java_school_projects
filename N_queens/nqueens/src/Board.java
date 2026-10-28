public class Board {
    int size;
    Square[][] square;
    

    public Board(int size) {
        this.size = size;
        this.square = new Square[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                square[i][j] = new Square();
            }
        }
    }
    public void placePiece(int row, int col, Piece piece) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("Invalid row or column");
        }
        if (!square[row][col].hasPiece) {
        square[row][col].setPiece(piece);
        } 
        setPieceThreats(piece); 

    }
    public Piece removePiece(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("Invalid row or column");
        }
        if (square[row][col].hasPiece) {
            removeThreats(square[row][col].piece);
            return square[row][col].removePiece();
        } else {
            throw new IllegalStateException("Square does not have a piece");
        }
    }
    private void setPieceThreats(Piece piece) {
        if (piece.row < 0 || piece.row >= size || piece.col < 0 || piece.col >= size) {
            throw new IllegalArgumentException("Invalid row or column");
        }
        String[] directions = piece.threateningDirection.split(",");
        for (String direction : directions){
            int row = piece.row;
            int col = piece.col;
            switch (direction) {
                case "VerticalN":
                    for (int i = 0; i < size; i++) {
                            square[i][col].setThreatened();
                    }
                    break;
                case "HorizontalN":
                    for (int j = 0; j < size; j++) {
                        square[row][j].setThreatened();
                    }
                    break;
                case "AllDiagonalN":
                    int r = row;
                    int c = col;
                    while (r >= 0 && c >= 0) {
                        square[r][c].setThreatened();
                        r--;
                        c--;
                    }
                    r = row;
                    c = col;
                    while (r < size && c < size) {
                        square[r][c].setThreatened();
                        r++;
                        c++;
                    }
                    r = row;
                    c = col;
                    while (r >= 0 && c < size) {
                        square[r][c].setThreatened();
                        r--;
                        c++;
                    }
                    r = row;
                    c = col;
                    while (r < size && c >= 0) {
                        square[r][c].setThreatened();
                        r++;
                        c--;
                    }
                    break;
                    case "PawnCapture":
                        if (piece instanceof Pawn) {
                            int d = ((Pawn) piece).getDirection();
                            int captureRow = piece.row + d;
                            if (captureRow >= 0 && captureRow < size) {
                                if (piece.col - 1 >= 0) {
                                    square[captureRow][piece.col - 1].setThreatened();
                                }
                                if (piece.col + 1 < size) {
                                    square[captureRow][piece.col + 1].setThreatened();
                                }
                            }
                        }
                        else {
                            throw new IllegalArgumentException("Piece is not a Pawn");
                        }
                    break;
                    case "KnightMove":
                        int[][] knightMoves = {
                            {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
                            {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
                        };
                        for (int[] move : knightMoves) {
                            int newRow = piece.row + move[0];
                            int newCol = piece.col + move[1];
                            if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size) {
                                square[newRow][newCol].setThreatened();
                            }
                        } 
                    break;
                    default:
                        break;  
            }
        }
    }
    private void removeThreats(Piece piece) {
        if (piece.row < 0 || piece.row >= size || piece.col < 0 || piece.col >= size) {
            throw new IllegalArgumentException("Invalid row or column");
        }
        String[] directions = piece.threateningDirection.split(",");
        for (String direction : directions){
            int row = piece.row;
            int col = piece.col;
            switch (direction) {
                case "VerticalN":
                    for (int i = 0; i < size; i++) {
                        square[i][col].removeThreat();
                    }
                    break;
                case "HorizontalN":
                    for (int j = 0; j < size; j++) {
                        square[row][j].removeThreat();
                    }
                    break;
                case "AllDiagonalN":
                    int r = row;
                    int c = col;
                    while (r >= 0 && c >= 0) {
                        square[r][c].removeThreat();
                        r--;
                        c--;
                    }
                    r = row;
                    c = col;
                    while (r < size && c < size) {
                        square[r][c].removeThreat();
                        r++;
                        c++;
                    }
                    r = row;
                    c = col;
                    while (r >= 0 && c < size) {
                        square[r][c].removeThreat();
                        r--;
                        c++;
                    }
                    r = row;
                    c = col;
                    while (r < size && c >= 0) {
                        square[r][c].removeThreat();
                        r++;
                        c--;
                    }
                    break;
                case "PawnCapture":
                    if (piece instanceof Pawn) {
                        int d = ((Pawn) piece).getDirection();
                        int captureRow = piece.row + d;
                        if (captureRow >= 0 && captureRow < size) {
                            if (piece.col - 1 >= 0) {
                                square[captureRow][piece.col - 1].removeThreat();
                            }
                            if (piece.col + 1 < size) {
                                square[captureRow][piece.col + 1].removeThreat();
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("Piece is not a Pawn");
                    }
                break;
                case "KnightMove":
                    int[][] knightMoves = {
                        {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
                        {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
                    };
                    for (int[] move : knightMoves) {
                        int newRow = piece.row + move[0];
                        int newCol = piece.col + move[1];
                        if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size) {
                            square[newRow][newCol].removeThreat();
                        }
                    }
                break;
            }
        }
    }
}
