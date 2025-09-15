
public class Board {
    //Attributes
    int[][] board;
    BoardFrame frame;
    
    // constructor
    public Board(){
        int[][] board1 = new int[6][7];
        this.board = board1;
    }
    
    
   
    // Methods
    public void setBoardFrame(BoardFrame frame){
        this.frame = frame;
    }
    
    // prints board
    public void printBoard(){
        System.out.println("*******");
        for(int i = 0; i < 6; i++){
            for(int j = 0; j < 7; j++){
                System.out.print(board[i][j]);
            }
        System.out.println();
        }
        System.out.println("*******");
    }
    
    
    // adds to board
    public void addToBoard(int column, int number){
        for(int i = 5; i >= 0 ; i-- ){
            if(board[i][column] == 0){
               board[i][column] = number;
               break;
            }
            else {
                continue;
            }
        }
        
    }
    
    public boolean checkWin() {
        int rows = board.length;
        int cols = board[0].length;

        // Horizontal check
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j <= cols - 4; j++) {
                int val = board[i][j];
                if (val != 0 && val == board[i][j+1] && val == board[i][j+2] && val == board[i][j+3])
                    return true;
            }
        }

        // Vertical check
        for (int i = 0; i <= rows - 4; i++) {
            for (int j = 0; j < cols; j++) {
                int val = board[i][j];
                if (val != 0 && val == board[i+1][j] && val == board[i+2][j] && val == board[i+3][j])
                    return true;
            }
        }

        // Diagonal check (↘)
        for (int i = 0; i <= rows - 4; i++) {
            for (int j = 0; j <= cols - 4; j++) {
                int val = board[i][j];
                if (val != 0 && val == board[i+1][j+1] && val == board[i+2][j+2] && val == board[i+3][j+3])
                    return true;
            }
        }

        // Diagonal check (↙)
        for (int i = 3; i < rows; i++) {
            for (int j = 0; j <= cols - 4; j++) {
                int val = board[i][j];
                if (val != 0 && val == board[i-1][j+1] && val == board[i-2][j+2] && val == board[i-3][j+3])
                    return true;
            }
        }

        return false;
    }
    
    
    
    
    
}
