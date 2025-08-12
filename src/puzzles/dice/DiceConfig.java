package puzzles.dice;

import puzzles.clock.ClockConfig;
import puzzles.common.solver.Configuration;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class DiceConfig implements Configuration {
    private final String current;
    private final String target;
    private final FaceConf conf;

    public DiceConfig(String current,String target,FaceConf conf){
        this.current = current;
        this.target = target;
        this.conf = conf;
    }
    @Override
    public boolean isSolution() {
        return current.equals(target);
    }

    @Override
    public Collection<Configuration> getNeighbors() {
        List<Configuration> out = new ArrayList<>();
        for(String i: conf.getFace(this.current)){
            out.addLast(new DiceConfig(i,target,conf));
        }
        return out;
    }

    @Override
    public boolean equals(Object other) {
        boolean out = false;
        if(other instanceof DiceConfig){
            DiceConfig otherConfig = (DiceConfig) other;
            out = Objects.equals(this.current, otherConfig.current) &&
                    Objects.equals(this.target, otherConfig.target) &&
                    this.conf.equals(otherConfig.conf);
        }
        return out;
    }

    @Override
    public int hashCode() {
        return current.hashCode()*(target.hashCode())* conf.hashCode();
    }

    @Override
    public String toString() {
        return current;
    }
}
