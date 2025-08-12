package puzzles.hoppers.model;

import puzzles.common.solver.Configuration;
import puzzles.common.Coordinates;
import puzzles.common.solver.Solver;

import java.io.*;
import java.util.Arrays;
import java.util.List;
import java.util.Collection;
import java.util.LinkedList;

// TODO: implement your HoppersConfig for the common solver



public class HoppersConfig implements Configuration{
    private HoppersBoard gameBoard;
    // constructor
    public HoppersConfig(String filename) throws IOException{
        gameBoard = new HoppersBoard(filename);
    }
    public HoppersConfig(File file) throws IOException {
        gameBoard = new HoppersBoard(file);
    }

    HoppersConfig(HoppersBoard gameBoard){
        this.gameBoard = new HoppersBoard(gameBoard);
    }


    @Override
    public boolean isSolution() {
        return gameBoard.isDone();
    }

    @Override
    public Collection<Configuration> getNeighbors() {
        List<Configuration> out = new LinkedList<>();

        // gen neighbors
        int x=0; //y%2
        int y=0;
        final int maxX = gameBoard.getCols();
        final int maxY = gameBoard.getRows();

        while (y<=maxY){
            Coordinates current = new Coordinates(y,x);
            if(gameBoard.getItem(current) == 'G' || gameBoard.getItem(current) == 'R' ) {
                //just try every move
                if(y%2==0) { // even
                    if (gameBoard.canMove(current, new Coordinates(y - 4, x))) {
                        HoppersBoard newBoard = new HoppersBoard(this.gameBoard);
                        newBoard.move(current, new Coordinates(y - 4, x));
                        out.add(new HoppersConfig(newBoard));
                    }
                    if (gameBoard.canMove(current, new Coordinates(y + 4, x))) {
                        HoppersBoard newBoard = new HoppersBoard(this.gameBoard);
                        newBoard.move(current, new Coordinates(y + 4, x));
                        out.add(new HoppersConfig(newBoard));
                    }
                    if (gameBoard.canMove(current, new Coordinates(y, x-4))) {
                        HoppersBoard newBoard = new HoppersBoard(this.gameBoard);
                        newBoard.move(current, new Coordinates(y, x-4));
                        out.add(new HoppersConfig(newBoard));
                    }
                    if (gameBoard.canMove(current, new Coordinates(y, x+4))) {
                        HoppersBoard newBoard = new HoppersBoard(this.gameBoard);
                        newBoard.move(current, new Coordinates(y, x+4));
                        out.add(new HoppersConfig(newBoard));
                    }
                }
                // diagonals
                if (gameBoard.canMove(current, new Coordinates(y - 2, x-2))) {
                    HoppersBoard newBoard = new HoppersBoard(this.gameBoard);
                    newBoard.move(current, new Coordinates(y - 2, x-2));
                    out.add(new HoppersConfig(newBoard));
                }
                if (gameBoard.canMove(current, new Coordinates(y +2, x-2))) {
                    HoppersBoard newBoard = new HoppersBoard(this.gameBoard);
                    newBoard.move(current, new Coordinates(y + 2, x-2));
                    out.add(new HoppersConfig(newBoard));
                }
                if (gameBoard.canMove(current, new Coordinates(y+2, x+2))) {
                    HoppersBoard newBoard = new HoppersBoard(this.gameBoard);
                    newBoard.move(current, new Coordinates(y+2, x+2));
                    out.add(new HoppersConfig(newBoard));
                }
                if (gameBoard.canMove(current, new Coordinates(y-2, x+2))) {
                    HoppersBoard newBoard = new HoppersBoard(this.gameBoard);
                    newBoard.move(current, new Coordinates(y-2, x+2));
                    out.add(new HoppersConfig(newBoard));
                }
            }

            // wrap
            x+=2;
            if (x >= maxX) {
                y += 1;
                x = (y%2);
            }

        }
        return out;
    }
    
    @Override
    public boolean equals(Object other) {
        boolean out =false;
        if(other instanceof HoppersConfig){
            HoppersConfig otherHopper = (HoppersConfig) other;
            out = otherHopper.gameBoard == this.gameBoard;
        }
        return out;
    }
    
    @Override
    public int hashCode() { return gameBoard.hashCode(); }

    @Override
    public String toString() {
        return gameBoard.toString();
    }

    public boolean move(Coordinates start,Coordinates end){
        return gameBoard.move(start,end);
    }



    /**
     * board state to gui
     * needed for updates
     *      might be able to dp it better w/ some form of move this here ... but
     *      i don't care
     */
    public HoppersBoard getBoard() {
        return gameBoard;
    }
}
