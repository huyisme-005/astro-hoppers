package puzzles.clock;

import puzzles.common.solver.Configuration;
import puzzles.common.solver.Solver;

import java.util.List;

public class Clock {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java Clock hours start end");
        } else {
            Solver solver = new Solver(new ClockConfig(Integer.parseInt(args[0]),Integer.parseInt(args[1]),Integer.parseInt(args[2])));
            List<Configuration> path = solver.BFS();
            System.out.println("Total configs: "+solver.getTotalConfigs());
            System.out.println("Unique configs: "+solver.getUniqueConfigs());
            if(path.size() != 0) {
                for (int i = 0; i < path.size(); i += 1) {
                    System.out.println("Step " + i + ": " + path.get(i));
                }
            }else{
                System.out.println("NO SOLUTION");
            }
        }
    }
}
