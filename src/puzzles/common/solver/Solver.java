package puzzles.common.solver;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;

public class Solver {

    private final Configuration conf;
    private int totalConfigs = 0;
    private int uniqueConfigs = 0;


    /**
     * pass the inital config to the Solver
     * @param conf
     */
    public Solver(Configuration conf){
        this.conf = conf;
    }

    /** main brain of the solver
     * solves things
     * @return
     */
    public List<Configuration> BFS(){
        totalConfigs = 0;
        uniqueConfigs = 0;
        Map<Configuration,Configuration> confMap = new HashMap<Configuration,Configuration>();
        Queue<Configuration> confQueue = new LinkedList<>();
        //initial conf
        confQueue.add(this.conf);
        confMap.put(this.conf,null);

        Configuration current = null;

        //
        while(!confQueue.isEmpty()){
            current = confQueue.remove();
            if(current.isSolution()){
                // did not generate any configs because the check step is right here
                // :)
                break;
            }
            for(Configuration next : current.getNeighbors()){
                totalConfigs += 1;
                if(!confMap.containsKey(next)){
                    confMap.put(next,current);
                    confQueue.add(next);
                    uniqueConfigs +=1;
                }
            }
        }

        //path maker
        List<Configuration> path = new LinkedList<>();

        while(current != null){
            path.addFirst(current);
            current = confMap.get(current);
        }
        return path;
    }

    /**
     * returns total configs generated
     * if no configs have been generated returns 0
     * @return
     */
    public int getTotalConfigs(){
        return totalConfigs;
    }

    /**
     * total unqque configs generated
     * 0 if no confgs
     * @return
     */
    public int getUniqueConfigs(){
        return uniqueConfigs;
    }

    /** Hash code */
    public int hashCode(){
        return this.conf.hashCode();
    }

}
