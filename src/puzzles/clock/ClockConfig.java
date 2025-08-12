package puzzles.clock;

import puzzles.common.solver.Configuration;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ClockConfig implements Configuration {

    private final int hour;
    private final int max;
    private final int sol;

    /** constructor */
    ClockConfig(int max,int hour,int sol){
        this.max = max;
        this.hour = hour;
        this.sol = sol;
    }
    @Override
    public boolean isSolution() {
        return this.hour == this.sol;
    }

    @Override
    public Collection<Configuration> getNeighbors() {
        List<Configuration> out = new ArrayList<>();

        out.addFirst(new ClockConfig(max,(hour+1)%max,sol));
        if(hour-1==0){
            out.addLast(new ClockConfig(max,max, sol));
        }else {
            out.addLast(new ClockConfig(max,(hour - 1), sol));
        }
        return out;
    }

    @Override
    public boolean equals(Object other) {
        boolean out = false;
        if(other instanceof ClockConfig){
            ClockConfig clockConfig = (ClockConfig) other;
            out = this.hour == clockConfig.hour &&
                    this.max == clockConfig.max &&
                    this.sol == clockConfig.sol;
        }
        return out;
    }

    @Override
    public int hashCode() {
        return this.hour^this.max^this.sol;
    }

    @Override
    public String toString() {
        return ""+hour;
    }
}
