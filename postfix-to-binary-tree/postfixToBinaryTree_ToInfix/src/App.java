import java.io.File;
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        File file = new File("in.dat");
        Scanner scanner = new Scanner(file);
        Scanner keyboard = new Scanner(System.in);
        String postfixExpression;
        Stack<BinaryTree<String>> operands = new Stack<>();
        String[] tokens;
        String token;
        int i;
        BinaryTree<String> left;
        BinaryTree<String> right;
        while (scanner.hasNext()) {
            postfixExpression = scanner.nextLine();
            System.out.println(postfixExpression);
            tokens = postfixExpression.split(" ");
            token = "";
            i=0;
            while(i < tokens.length && !tokens[i].equals("$")){
                token = tokens[i];
                if (!isOperator(token)) {
                    operands.push(new BinaryTree<>(token));
                } 
                else {
                    right = operands.pop();
                    if(tokens[i].equals("!")){
                        left = new BinaryTree<>("");
                    } else{
                        
                        left = operands.pop();
                    }
                    operands.push(new BinaryTree<>(tokens[i], left, right));
                }
                i++;
            }
            System.out.println("Infix expression: " + stringIt(operands.peek()));
            System.out.println("Binary Tree:\n" );
            printTree(operands.pop());
            System.out.println("Enter to continue...");
            System.out.println();
            keyboard.nextLine();
        }
    scanner.close();
    keyboard.close();

    }
    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/") ||
                token.equals("%") || token.equals("^") || token.equals("!") || token.equals("&&") ||
                token.equals("||") || token.equals("==") || token.equals("!=") || token.equals("<") ||
                token.equals("<=") || token.equals(">") || token.equals(">=");
    }
    private static String stringIt (BinaryTree<String> root) {

        if (root == null) {
            return "tree is empty";
        }

        else if (root.isLeaf()) {
            return root.getValue();
        }
        else{

            String leftString = stringIt(root.getLeft());
            String rightString = stringIt(root.getRight());
                
                Operator rootOperator = new Operator(root.getValue());
                if(isOperator(root.getLeft().getValue())){
                    Operator leftOperator = new Operator(root.getLeft().getValue());
                    if (rootOperator.getPrecedence() > leftOperator.getPrecedence()){
                        leftString = "(" + leftString + ")";
                    }
                    else if (rootOperator.getPrecedence() == leftOperator.getPrecedence() && !rootOperator.isLeft()){
                        leftString = "(" + leftString + ")";
                    }
                }
                if (isOperator(root.getRight().getValue())){
                    Operator rightOperator = new Operator(root.getRight().getValue());
                    if (rootOperator.getPrecedence() > rightOperator.getPrecedence()){
                        rightString = "(" + rightString + ")";
                    }
                    else if (rootOperator.getPrecedence() == rightOperator.getPrecedence() && !rootOperator.isLeft()){
                        rightString = "(" + rightString + ")";
                    }
                }

            return leftString + " " + root.getValue() + " " + rightString;
        }

        
    }
    private static void printTree(BinaryTree<String> root) {
    if (root == null) return;

    int height = root.getHeight();
    int rows = height + 1;
    int cols = (1 << (height + 1)) - 1; // 2^(height + 1) - 1

    String[][] array = new String[rows][cols];
    fillArray(root, 0, 0, cols - 1, array);
    printArray(array);
}

private static void fillArray(BinaryTree<String> node, int row, int leftCol, int rightCol, String[][] array) {
    if (node == null || leftCol > rightCol) return;

    int mid = leftCol + (rightCol - leftCol) / 2;
    array[row][mid] = node.getValue();

    fillArray(node.getLeft(), row + 1, leftCol, mid - 1, array);
    fillArray(node.getRight(), row + 1, mid + 1, rightCol, array);
}

public static void printArray(String[][] st) {
    int rows = st.length;
    int cols = st[0].length;
    String spacing =" ";

    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (st[i][j] == null) {
                System.out.print(spacing);
            } else {
                System.out.print(st[i][j]);
            }
        }
        System.out.println("\n"); // Double spacing between tree levels
    }
}
}//ATTENTION 
//MODIFY THE PARAMETER SPACING IN THE LAST VISIBLE METHOD AS DESIRED FOR BETTER VISIBILITY
//SINCE USUALLY THE CONSOLE DOES NOT HAVE ENOUGH HORIZONTAL SPACE TO PRINT IT PROPERLY
