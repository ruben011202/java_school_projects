public class App {
    public static void main(String[] args) throws Exception {
        int n;
        System.out.println("Enter the size of the chessboard: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        n = scanner.nextInt();
        scanner.close();
        Board board = new Board(n);
        Stack<Piece> pieces = new Stack<>();
        Piece piece;
        int [] position = new int[2];
        int row = 0;
        int col = 0;
        int count = 0;
        boolean backtracking = false;
            
            while (true) {
                //setting the right next safe position for the next queen
                if (backtracking) {
                    piece = pieces.pop();
                    board.removePiece(piece.row, piece.col);
                    position = nextSafePosition(board, pieces, piece.col);
                } else {
                    position = nextSafePosition(board, pieces);
                }
                    //found position, stop backtracking if was.
                if (position == null) {
                    if (pieces.isEmpty()) {
                        System.out.println("No more solutions found.");
                        //break;
                    }
                    backtracking = true;
                }
                else {
                    row = position[0];
                    col = position[1];
                    piece = new Queen("Q"+(pieces.size()+1), row, col);
                    board.placePiece(row, col, piece);
                    pieces.push(piece);
                    backtracking = false;
                }
                //System.out.println("Current board state:");
                //printBoard(board);
                //if we have placed all the queens, we print the board and continue to backtrack to find more solutions
                if (pieces.size() == n) {
                    count++;
                    System.out.println("solution16 number: " + count);
                    printBoard(board);
                    backtracking = true;
                }
            }

    }
    public static void printBoard(Board board) {
        for (int i = 0; i < board.size; i++) {
            for (int j = 0; j < board.size; j++) {
                if (board.square[i][j].hasPiece) {
                    System.out.print("Q ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
        }
    }
    public static int[] nextSafePosition(Board board, Stack<Piece> pieces) {
        return nextSafePosition(board, pieces, -1);
    }
    public static int[] nextSafePosition (Board board, Stack<Piece> pieces, int col) {
        int row = pieces.size();
        for (int x = col + 1; x < board.size; x++) {
            if (!board.square[row][x].isThreathened) {
                return new int[]{row, x};
            }
        }
        return null;
    }

}
