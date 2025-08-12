package puzzles.hoppers.model;

import puzzles.common.Observer;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import puzzles.common.Coordinates;
import puzzles.common.solver.Solver;
import puzzles.common.solver.Configuration;

public class HoppersModel {
    /** the collection of observers of this model */
    private final List<Observer<HoppersModel, String>> observers = new LinkedList<>();

    /** the current configuration */
    private HoppersConfig currentConfig;
    private HoppersConfig backupConfig;

    private Coordinates selection;
    /**
     * The view calls this to add itself as an observer.
     *
     * @param observer the view
     */
    public void addObserver(Observer<HoppersModel, String> observer) {

        this.observers.add(observer);
    }

    /**
     * The model's state has changed (the counter), so inform the view via
     * the update method
     */
    private void notifyObservers(String msg) {
        for (var observer : observers) {
            try{
                observer.update(this, msg);
            }catch (IOException e){
                e.printStackTrace();;
            }
        }
    }

    public HoppersModel(String filename) throws IOException {
        // make initial model
        currentConfig = new HoppersConfig(filename);
    }

    /**
     * load a file
     * resets everything
     */
    public void loadFile(String filename){
        try {
            currentConfig = new HoppersConfig(filename);
        }catch (IOException e){
            currentConfig = null;
            notifyObservers("Failed to load: "+filename);

        }
        notifyObservers("Loaded: "+filename);
        backupConfig = new HoppersConfig(currentConfig.getBoard());
    }

    public void loadFile(File file){
        try {
            currentConfig = new HoppersConfig(file);
            notifyObservers("Loaded: "+file.getName());
        }catch (IOException e){
            currentConfig = null;
            notifyObservers("Failed to load file");

        }

    }

    /**
     * getter for the game board
     * @return the game board
     */
    public HoppersBoard getBoard(){
        return currentConfig.getBoard();
    }

    @Override
    public String toString(){
        return currentConfig.toString();
    }

    /** select to allow move */
    public void select(Coordinates tile) {
        if (selection == null) {
            if(currentConfig.getBoard().getItem(tile) == 'G' || currentConfig.getBoard().getItem(tile) == 'R'){
                selection = tile;
                notifyObservers("Selected "+tile);
            }else{
                notifyObservers("No frog at "+tile);
            }
        } else {
            this.move(selection, tile);
            selection = null;
        }
    }

    public void reset(){
        currentConfig = new HoppersConfig(backupConfig.getBoard());
        notifyObservers("Reloaded");
    }

    /**
     *  step to the next move
     */
    public void hint(){
        Solver solver = new Solver(currentConfig);
        List<Configuration> hoppersConfigList = solver.BFS();
        if(hoppersConfigList.size()<2){// allways has it's self
            notifyObservers("NO POSSIBLE MOVES");
        }else {
            this.currentConfig = (HoppersConfig) hoppersConfigList.get(1);//get second
            notifyObservers("Next step!");
        }
    }


    /** internal move function */
    private void move(Coordinates start,Coordinates end) {
        if(currentConfig.move(start,end)){
            if(currentConfig.isSolution()){
                notifyObservers("You Win");
            }
            notifyObservers("Jumped from "+start+" to "+end);
        }else{
            notifyObservers("Can't jump from "+start+" to "+end);

        }

    }

    /** get board */
    public int boardCols(){
        return this.currentConfig.getBoard().getCols();
    }
    /** get board */
    public int boardRows(){
        return this.currentConfig.getBoard().getRows();
    }
    /** get a tile */
    public char getTile(int row,int col){
        return this.currentConfig.getBoard().getItem(row,col);
    }

}
