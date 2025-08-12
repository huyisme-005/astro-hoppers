package puzzles.dice;

import puzzles.common.solver.Configuration;
import puzzles.common.solver.Solver;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Dice {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java Dice start end die1 die2...");
        } else {
            Map<String,FaceConf> faceConfMap = new HashMap<>();

            String initalString= args[0];
            String endString= args[1];

            FaceConf current;
            List<DiceConfig> confList= new ArrayList<>();

            for(int i=2;i<args.length;i+=1){
                if(faceConfMap.containsKey(args[i])){
                    current = faceConfMap.get(args[i]);
                    faceConfMap.put(args[i],current);
                }else{
                    current = new FaceConf(args[i]);
                }

                System.out.print("Die #"+(i-2)+": "+current);

                DiceConfig temp = new DiceConfig(initalString.substring(i-2,i-1),endString.substring(i-2,i-1),current);
                confList.addLast(temp);
            }
            System.out.println("Start : "+initalString+", End: "+endString);

            // now solve
            int total = 0;
            int unique = 0;
            List<List<Configuration>> pathList = new ArrayList<>();

            // does the solveing
            for(int i=0;i<confList.size();i+=1){
                Solver solver = new Solver(confList.get(i));
                pathList.addLast(solver.BFS());
                total += solver.getTotalConfigs();
                unique += solver.getUniqueConfigs();
            }

            System.out.println("Total configs: "+total);
            System.out.println("Unique configs: "+unique);

            // output
            int count = 0;
            StringBuilder temp = new StringBuilder(initalString);
            for(int i=0;i<pathList.size();i+=1){
                // slice off first config
                // because it's a duplicate of the last one ... not technicly right but it works
                for(int x = 1;x<pathList.get(i).size();x+=1){
                    if(count == 0){
                        x=0; //first one NEEDS the initial config
                    }
                    //TRUST IN ME I HAVE BEEN GIVEN SIGNS FROM THE GODS THEM SELFS.
                    temp.setCharAt(i,pathList.get(i).get(x).toString().charAt(0));
                    System.out.println("Step " + count + ": " + temp);
                    count +=1;
                }
            }

        }
    }
}