package puzzles.hoppers.model;

import java.io.*;
import java.util.Arrays;

import puzzles.common.Coordinates;

import static java.lang.Math.abs;


public class HoppersBoard {
    private char[][] gameBoard;

    /* A lot of the moves validation needed to be in two palaces so ... it;s in one place now */
    HoppersBoard(String filename) throws IOException {
        try (BufferedReader file = new BufferedReader(new FileReader(filename))){
            String[] line = file.readLine().split("\\s+");
            int y = Integer.parseInt(line[0]);
            int x = Integer.parseInt(line[1]);
            gameBoard = new char[y][x];
            for(int i=0;i<y;i+=1){
                line = file.readLine().split("\\s+");
                for(int u=0;u<x;u+=1){
                    gameBoard[i][u] = line[u].charAt(0);
                }
            }
        }
    }

    HoppersBoard(HoppersBoard other){
        int rows = other.getRows();
        int cols = other.getCols();
        this.gameBoard = new char[rows][cols];
        for(int y=0;y<gameBoard.length;y+=1){
            for(int x=0;x<gameBoard.length;x+=1){
                gameBoard[y][x] = other.getItem(new Coordinates(y,x));
            }
        }
    }

    public HoppersBoard(File file) throws IOException {
        try (BufferedReader filerd = new BufferedReader(new FileReader(file))) {
            String[] line = filerd.readLine().split("\\s+");
            int y = Integer.parseInt(line[0]);
            int x = Integer.parseInt(line[1]);
            gameBoard = new char[y][x];
            for (int i = 0; i < y; i += 1) {
                line = filerd.readLine().split("\\s+");
                for (int u = 0; u < x; u += 1) {
                    gameBoard[i][u] = line[u].charAt(0);
                }
            }
        }
    }

    public boolean move(Coordinates start,Coordinates end){
        // needs to be 2
        Coordinates mid = new Coordinates((start.row()+end.row())/2,(start.col()+end.col())/2);

        if( canMove(start,end) ){
            gameBoard[end.row()][end.col()] = gameBoard[start.row()][start.col()];
            gameBoard[mid.row()][mid.col()] = '.';
            gameBoard[start.row()][start.col()] = '.';
            return true;
        }
        return false;
    }

    public boolean canMove(Coordinates start,Coordinates end){
        Coordinates mid = new Coordinates((start.row()+end.row())/2,(start.col()+end.col())/2);

        boolean out = ((// EVEN checks for 8 possable spaces
                (start.row()%2==0)&&
                        (abs(start.col()-end.col())==4 && abs(start.row()-end.row())==0 ||
                                abs(start.col()-end.col())==0 && abs(start.row()-end.row())==4)


        ) || ( // ODD  but also the other checks for 4 possable spaces

                abs(start.col()-end.col())==2 || (abs(start.row()-end.row())==2)
        )) &&
                // start needs to be in the grid
                ( (0<=start.row() && start.row() < gameBoard.length)&&(0<=start.col() && start.col() < gameBoard[0].length) )&&
                // end needs to be in the gird
                ( (0<=end.row() && end.row() < gameBoard.length)&&(0<=end.col() && end.col() < gameBoard[0].length) )&&
                // start needs to be the right tile type
                (gameBoard[start.row()][start.col()] == 'G'||gameBoard[start.row()][start.col()] == 'R')&&
                // same with end
                (gameBoard[end.row()][end.col()] == '.')&&
                // check midpoint too
                (gameBoard[mid.row()][mid.col()] == 'G');
        return out;
    }

    public char getItem(Coordinates loc){
        if(
                ( (0<=loc.row() && loc.row() < gameBoard.length)&&(0<=loc.col() && loc.col() < gameBoard[0].length) )
        ) {
            return this.gameBoard[loc.row()][loc.col()];
        }
        return '\0';
    }

    /** version without coordinate dependence */
    public char getItem(int row,int col){
        if(
                ( (0<=row && row < gameBoard.length)&&(0<=col && col < gameBoard[0].length) )
        ) {
            return this.gameBoard[row][col];
        }
        return '\0';
    }

    public boolean isDone(){
        // O(n^2)
        // many a fucks are not given
        // fine i'll optimise it
        for(int y=0;y<gameBoard.length;y+=1){
            // skips over the dead cells
            for(int x=(y%2);x<gameBoard[y].length;x+=2){
                if(gameBoard[y][x] == 'G'){
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public int hashCode(){
        return Arrays.deepHashCode(gameBoard);
    }


    @Override
    public String toString(){
        StringBuilder out = new StringBuilder();
        out.append("   ");
        for(int x=0;x<this.gameBoard[0].length;x+=1){
            out.append(x).append(" ");
        }
        out.append(System.lineSeparator()).append("  ");
        for(int x=0;x<this.gameBoard[0].length;x+=1){
            out.append("--");
        }

        for(int y =0;y<this.gameBoard.length;y+=1){
            out.append(System.lineSeparator());
            out.append(y).append("| ");
            for(int x=0;x<this.gameBoard[y].length;x+=1){
                out.append(gameBoard[y][x]).append(' ');
            }
        }
        out.append(System.lineSeparator());
        return out.toString();
    }

    public int getCols() {
        return this.gameBoard[0].length;
    }
    public int getRows(){
        return this.gameBoard.length;
    }
}
