package puzzles.astro.model;

import puzzles.common.Coordinates;


/**
 * The record to present the individual robot.
 * @author Huy Le
 */

/**
 * The record for the robot.
 * @param val the name of the robot.
 * @param robot_coord the coordinates of the robot.
 */
public record robot(char val,Coordinates robot_coord) {

    /**
     * Check if this robot equals other robot.
     * @param other   the reference object with which to compare.
     * @return if this robot's value equals other's value.
     */
    @Override
    public boolean equals(Object other){
        if(other instanceof robot other_robot){
            return val == other_robot.val;
        }
        return false;
    }

    /**
     * Get the hash code of the robot.
     * @return the name of the robot.
     */
    @Override
    public int hashCode(){
        return val;
    }

    /**
     * The string representation of the robot.
     * @return the string.
     */
    @Override
    public String toString(){
        return String.valueOf(this.val);
    }

}
