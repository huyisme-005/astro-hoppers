package puzzles.astro.model;

import puzzles.common.Coordinates;
import puzzles.common.Direction;
import puzzles.common.Observer;
import puzzles.common.solver.Configuration;
import puzzles.common.solver.Solver;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class AstroModel {
    /** the collection of observers of this model */
    private final List<Observer<AstroModel, String>> observers = new LinkedList<>();

    /** the current configuration */
    private AstroConfig currentConfig;

    /**The name of the file.*/
    private String filename;
/**The robot/astronaut to move.*/
    private robot chosen=null;

    /**
     * The view calls this to add itself as an observer.
     *
     * @param observer the view
     */
    public void addObserver(Observer<AstroModel, String> observer) {
        this.observers.add(observer);
    }

    /**
     * Get the robot/astronaut at the given coordinates.
     * @param coord the coordinates.
     * @return the robot/astronaut at the given coordinates.
     */
    public robot getContent(Coordinates coord){
        return this.currentConfig.getContent(coord);
    }

    /**
     * Get the number of rows of the configuration.
     * @return the number of rows.
     */
    public int getRowNumber(){
        return this.currentConfig.getRow();
    }

    /**
     * Get the number of columns of the configuration.
     * @return the number of columns.
     */
    public int getColNumber(){
        return this.currentConfig.getCol();
    }

    /**
     * Get the current configuration.
     * @return currentConfig.
     */
    public AstroConfig getCurrentConfig(){
        return this.currentConfig;
    }

    /**
     * Get the goal coordinates.
     * @return goalCoord.
     */
    public Coordinates goalcoord(){
        return AstroConfig.getGoalcord();
    }


    /**
     * Load the file name into the model.
     * @param filename the name of the file.
     * @throws IOException the input/output exception.
     */
    public void load(String filename) throws IOException {
        try {
            this.currentConfig = new AstroConfig(filename);
            if(!this.filename.equals(filename)) {
                notifyObservers("Loaded: "+filename);
            }
            System.out.print(toString());
            this.filename = filename;
        }
        catch(IOException ioe){
            notifyObservers("File not found!");
        }
    }


    /**
     * Get the hint for the next move.
     * @throws IOException - the input/output exception.
     */
    public void hint() throws IOException {
        Solver solver=new Solver(this.currentConfig);
        List<Configuration>path=solver.BFS();
        if(path.isEmpty()){
            notifyObservers("No solution!");
            return;
        }
        else if(path.size()==1){
            notifyObservers("Puzzle is solved already!");
            return;
        }
        if(!(path.get(1) instanceof AstroConfig astro))
        {
            throw new RuntimeException("Invalid type!");
        }
        this.currentConfig=astro;
        notifyObservers("Next step!");
    }

    /**
     * Make the next move in the given direction.
     * @param dir the direction.
     * @throws Exception - the exception.
     */
    public void make_a_move(Direction dir) throws Exception {
        if(this.chosen.val()=='.'||this.chosen.val()=='*'){
            notifyObservers("No piece at "+this.chosen.robot_coord().toString());
            return;
        }
        try{
            this.currentConfig=new AstroConfig(this.currentConfig,this.chosen,dir);
            notifyObservers(
                            "Moved from "+this.chosen.robot_coord().toString()+" to "+
                                    this.currentConfig.getPrev_move().toString());
        }
        catch (Exception e) {
            System.out.println(e);
            notifyObservers(
                            "Can't move piece at "+this.
                                    chosen.robot_coord().
                                    toString()+" "+dir.
                                    toString());
        }
        this.chosen=null;
    }

    /**
     * Select the given robot.
     * @param chosen the robot to choose.
     * @throws IOException the input/output exception.
     */
    public void select(robot chosen) throws IOException {
        this.chosen=chosen;
        if(chosen.val()=='.'){
            notifyObservers("No piece at "+ chosen.robot_coord().toString());
            notifyObservers("No piece selected");
        }
        else{
            notifyObservers("Selected " + chosen.
                    robot_coord().
                    toString());
        }
    }

    /**
     * The function to quit the game.
     */
    public void quit(){
        System.exit(0);
    }

    /**
     * The function to reset the game.
     * @throws IOException - the input/output exception.
     */
    public void reset() throws IOException {

            load(this.filename);
            notifyObservers("Puzzle reset!");
    }
    /**
     * The model's state has changed (the counter), so inform the view via
     * the update method
     */
    private void notifyObservers(String msg) throws IOException {
        for (var observer : observers) {
            observer.update(this, msg);
        }
    }

    /**
     * The constructor of the astronaut model.
     * @param filename the filename.
     * @throws IOException the input/output exception.
     */
    public AstroModel(String filename) throws IOException {
        try {this.filename=filename;
            this.currentConfig = new AstroConfig(filename);
            notifyObservers("Loaded: "+this.filename);
        } catch(IOException ioe){
            ioe.printStackTrace();
        }
    }

    /**
     * The string representation of the astronaut model.
     * @return the string.
     */
    @Override
    public String toString(){
        StringBuffer res=new StringBuffer();
        res.append("   ");
        for(int i=0;i<this.currentConfig.getMatrix()[0].length;i++){
            res.append(i).append(" ");
        }
        res.append("\n");
        res.append("  ");
        res.append("--".repeat(this.currentConfig.getMatrix()[0].length));
        res.append("\n");
        for(int i=0;i<this.currentConfig.getMatrix().length;i++){
            res.append(i).append("| ");
            for(int j=0;j<this.currentConfig.getMatrix()[0].length;j++){
                robot cell=this.currentConfig.getMatrix()[i][j];
                if(cell != null){
                    res.append(cell.val());
                }
                else if(AstroConfig.getGoalcord().row()==i
                        && AstroConfig.getGoalcord().col()==j){
                    res.append("*");
                }
                else{res.append(".");}
                res.append(" ");
            }
            res.append("\n");
        }
        return res.toString();
    }
}
