package puzzles.astro.solver;

import puzzles.astro.model.AstroConfig;
import puzzles.common.solver.Configuration;
import puzzles.common.solver.Solver;

import java.io.IOException;
import java.util.List;

/**
 * The main class to run the text configurations.
 * @author RIT CS
 */
public class Astro {
    /**
     * The main function to launch the program.
     * @param args the list of arguments.
     * @throws IOException the input/output exception.
     */
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Usage: java Astro filename");
        }
        else{
            String filename=args[0];
            System.out.println("File: data/astro/"+filename);
            AstroConfig astro=new AstroConfig(filename);
            System.out.println(astro.toString());
            Solver solver=new Solver(astro);
            List<Configuration> path=solver.BFS();
            System.out.println("Total configs: "+solver.getTotalConfigs());
            System.out.println("Unique configs: "+solver.getUniqueConfigs());
            for(int i=0;i<path.size();i++){
                System.out.println("Step: "+i);
                System.out.println(path.get(i).toString());
                System.out.println();
            }
        }
    }
}
