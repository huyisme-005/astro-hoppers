package puzzles.astro.model;

import puzzles.common.Coordinates;
import puzzles.common.Direction;
import puzzles.common.solver.Configuration;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Stream;

/**
 * The class to represent the configuration for the astronaut.
 * @author RIT CS.
 * @author Huy Le.
 */
public class AstroConfig implements Configuration{
    /**The coordinates for the goal.*/
    private static Coordinates goalcord;

    /**The location of the previous move.*/
    private Coordinates prev_move;

    /**The matrix of the robots.*/
    private final robot [][] matrix;

    /**The astronaut.*/
    private final robot astronaut;
    /**The set of robots.*/
private Set<robot>robot_set=new HashSet<>();

    /**
     * The constructor of the AstroConfig.
     * @param filename the name of the file.
     * @throws IOException the input/output exception.
     */
    public AstroConfig(String filename) throws IOException {
        try(BufferedReader in = new BufferedReader(new FileReader(filename))){
            Stream<String> lines=in.lines();
            String [] arrline = lines.toArray(String[]::new);
            int row=Integer.parseInt(String.valueOf(arrline[0].charAt(0)));
            int col=Integer.parseInt(String.valueOf(arrline[0].charAt(2)));
            this.matrix=new robot[row][col];
            goalcord=new Coordinates(arrline[1].substring(2));
            this.matrix[goalcord.row()][goalcord.col()]=
                    new robot('*',goalcord);
            this.astronaut=new robot(arrline[2].charAt(0),
                    new Coordinates(arrline[2].substring(2)));
            this.matrix[this.astronaut.robot_coord().row()]
                    [this.astronaut.robot_coord().col()]
                    =this.astronaut;
            this.robot_set.add(this.astronaut);
            int robot_num=Integer.parseInt(arrline[3]);
            for(int i=0;i< robot_num;i++){
                String tmp=arrline[i+4];
                robot next_robot=new robot(tmp.charAt(0),
                        new Coordinates(tmp.substring(2)));
                this.robot_set.add(next_robot);
                this.matrix[next_robot.robot_coord().row()]
                        [next_robot.robot_coord().col()]
                        =next_robot;
            }
            for(int i=0;i<this.matrix.length;i++){
                for(int j=0;j<this.matrix[0].length;j++){
                    if(this.matrix[i][j]==null){
                        this.matrix[i][j]=new robot('.',new Coordinates(i,j));
                        if(this.matrix[i][j]==null){
                            System.out.println("NULL!!!!!!!!!!");
                        }
                    }
                }
            }
        }
    }

    /**
     * Get the location of the previous move.
     * @return previous move location.
     */
    public Coordinates getPrev_move(){
        return this.prev_move;
    }

    /**
     * Get the coordinates of the goal.
     * @return the goal coordinates.
     */
    public static Coordinates getGoalcord(){
        return goalcord;
    }

    /**
     * The copy constructor for astro config to move the robot.
     * @param other the other AstroConfig.
     * @param chosen the chosen robot.
     * @param dir the direction to move.
     */
    public AstroConfig(AstroConfig other, robot chosen, Direction dir) {
            this.matrix=new robot [other.matrix.length][other.matrix[0].length];
            for(int i=0;i<this.matrix.length;i++){
                for(int j=0;j<this.matrix[0].length;j++){
                    if(other.matrix[i][j] != null && other.matrix[i][j].equals(chosen)){

                        this.matrix[i][j]=new robot('.',new Coordinates(i,j));
                        continue;
                    }
                    this.matrix[i][j]=other.matrix[i][j];
                }
            }
            Coordinates tmp=chosen.robot_coord();
            while(isValid_helper(this.matrix,tmp,dir)){
                tmp=nearby(tmp,dir);
            }
            robot tmp_robot=new robot(chosen.val(),tmp);
            this.matrix[tmp.row()][tmp.col()]=tmp_robot;
            this.astronaut=other.astronaut.equals(chosen)?tmp_robot:other.astronaut;
            this.robot_set=new HashSet<>(other.robot_set);
            this.robot_set.remove(chosen);
            this.robot_set.add(tmp_robot);
            this.prev_move=tmp;
    }

    /**
     * Check if the move is valid.
     * @param matrix the matrix of robots.
     * @param robot_coord the coordinates of the robot.
     * @param dir the direction to move the robot.
     * @return check if the robot can be moved in such direction.
     */
    public boolean isValidMove(robot[][]matrix, Coordinates robot_coord, Direction dir){
        Coordinates tmp=robot_coord;
        while(isValid_helper(this.matrix,tmp,dir)){
            tmp=nearby(tmp,dir);
        }
//        System.out.println(dir+"printing direction");
        if(switch(dir){
            case Direction.NORTH ->
                    tmp.row()==0;
            case Direction.SOUTH->
                    tmp.row()==this.matrix.length-1;
            case Direction.EAST->
                    tmp.col()==this.matrix[0].length-1;
            case Direction.WEST->
                    tmp.col()==0;
            default -> false;
        }){
            return false;}

        return isValid_helper(matrix,robot_coord,dir);
    }

    /**
     * To help with the isValid function.
     * @param matrix the robot matrix.
     * @param coord the robot's coordinate.
     * @param dir the given direction.
     * @return if the robot in the given location can be moved in such direction.
     */
    public static boolean isValid_helper(robot[][]matrix,
                                         Coordinates coord,
                                         Direction dir) {
        try {
            if (!coord.equals(goalcord) && !(matrix[coord.row()][coord.col()]
                    .val() == 'A')) {
                return switch (dir) {
                    case Direction.EAST -> (matrix[coord.row()][coord.col() + 1].val() == '.')
                            || (matrix[coord.row()][coord.col() + 1].val() == '*'
                            && matrix[coord.row()][coord.col() + 2].val() == '.');
                    case Direction.WEST -> (matrix[coord.row()][coord.col() - 1].val() == '.')
                            || (matrix[coord.row()][coord.col() - 1].val() == '*'
                            && matrix[coord.row()][coord.col() - 2].val() == '.');
                    case Direction.NORTH -> (matrix[coord.row() - 1][coord.col()].val() == '.')
                            || (matrix[coord.row() - 1][coord.col()].val() == '*'
                            && matrix[coord.row() - 2][coord.col()].val() == '.');
                    case Direction.SOUTH -> matrix[coord.row() + 1][coord.col()].val() == '.'
                            || (matrix[coord.row() + 1][coord.col()].val() == '*'
                            && matrix[coord.row() + 2][coord.col()].val() == '.');
                    default -> false;
                };
            } else if (!coord.equals(goalcord) && matrix[coord.row()][coord.col()]
                    .val() == 'A') {
                return switch (dir) {
                    case Direction.EAST -> matrix[coord.row()][coord.col() + 1].val() == '.'
                            || matrix[coord.row()][coord.col() + 1].val() == '*';
                    case Direction.WEST -> matrix[coord.row()][coord.col() - 1].val() == '.'
                            || matrix[coord.row()][coord.col() - 1].val() == '*';
                    case Direction.NORTH -> matrix[coord.row() - 1][coord.col()].val() == '.'
                            || matrix[coord.row() - 1][coord.col()].val() == '*';
                    case Direction.SOUTH -> matrix[coord.row() + 1][coord.col()].val() == '.'
                            || matrix[coord.row() + 1][coord.col()].val() == '*';
                    default -> false;
                };
            }
        } catch (IndexOutOfBoundsException idx) {
            return false;
        }
        return false;
    }

    /**
     * Get the nearby location of the robot in the given direction.
     * @param coord the given location.
     * @param dir the direction.
     * @return the nearby location of the robot in the given direction.
     */
    public static Coordinates nearby(Coordinates coord,Direction dir){
        return switch(dir){
            case Direction.NORTH ->
                new Coordinates(coord.row()-1,coord.col());
            case Direction.SOUTH->
                new Coordinates(coord.row()+1,coord.col());
            case Direction.EAST->
                new Coordinates(coord.row(),coord.col()+1);
            case Direction.WEST->
                new Coordinates(coord.row(),coord.col()-1);
            default -> throw new RuntimeException("No such directions.");
        };
    }

    /**
     * Get the robot at the given coordinates.
     * @param coord the coordinates.
     * @return the robot at the given coordinates.
     */
    public robot getContent(Coordinates coord){
        return this.matrix[coord.row()][coord.col()];
    }

    /**
     * Check if the astronaut is in the goal's position.
     * @return if the astronaut is in the goal position.
     */
    @Override
    public boolean isSolution() {
        return this.astronaut.robot_coord().equals(goalcord);
    }

    /**
     * Return the number of rows.
     * @return the number of rows.
     */
    public int getRow(){
        return this.matrix.length;
    }

    /**
     * Return the number of columns.
     * @return the number of columns.
     */
    public int getCol(){
        return this.matrix[0].length;
    }

    /**
     * Return the neighboring robots in 4 directions.
     * @return the set of neighbors.
     */
    @Override
    public Collection<Configuration> getNeighbors() {
        List<Configuration>neighbors=new ArrayList<>();
        for(Direction direction:Direction.values()){
            for(robot astro:this.robot_set) {
                if (isValidMove(this.matrix,astro.robot_coord(), direction)) {
                    try {
                        neighbors.add(new AstroConfig(this, astro, direction));
                    } catch (Exception e) {
                        e.printStackTrace();
                    };
                }
                else {
                    continue;
                }
            }
        }
        return neighbors;
    }

    /**
     * Get the matrix of robots.
     * @return the matrix.
     */
    public robot [][] getMatrix(){return this.matrix;}


    /**
     * Check if the astroconfig equals other astroconfig.
     * @param other the other object.
     * @return if the current astroconfig's matrix equals other astronaut's matrix.
     */
    @Override
    public boolean equals(Object other) {
        if(other instanceof AstroConfig otherastro){
            return Arrays.deepEquals(this.matrix,otherastro.getMatrix());
        }
        return false;
    }

    /**
     * Get the hash code of the astroconfig.
     * @return the matrix's hash code.
     */
    @Override
    public int hashCode() {
        return Arrays.deepHashCode(getMatrix());
    }

    /**
     * Get the string representation of the astro config.
     * @return the string representation of the matrix of robots.
     */
    @Override
    public String toString() {
        StringBuffer res=new StringBuffer();
        for(int i=0;i<this.matrix.length;i++){
            for(int j=0;j<this.matrix[0].length;j++){
                robot cell=this.matrix[i][j];
                if(cell != null){
                    res.append(cell.val());
                }
                else if(goalcord.row()==i
                && goalcord.col()==j){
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
