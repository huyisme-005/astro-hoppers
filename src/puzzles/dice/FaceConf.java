package puzzles.dice;

import java.io.*;
import java.util.*;

public class FaceConf {
    private final Map<String, List<String>> faceMap = new HashMap<>();
    private final String filename;
    private int faces;
    public FaceConf(String faceNum) {
        filename = "die-"+faceNum+".txt";
        try(BufferedReader in = new BufferedReader(new FileReader(filename))){
            faces = Integer.parseInt(in.readLine());
            String[] lines = in.readLine().split("\\s+");
            for(String face : lines){
                String[] line = in.readLine().split("\\s+");
                List<String> tempList = new ArrayList<>();
                for(int i=1;i< line.length;i+=1){
                    tempList.addLast(line[i]);
                }
                faceMap.put(face,tempList);
            }

        }catch (IOException e){
            faces = 0;
            System.err.println(e.getMessage());
        }

    }

    public List<String> getFace(String face){
        return faceMap.get(face);
    }

    @Override
    public boolean equals(Object other) {
    boolean out = false;
    if(other instanceof FaceConf){
        FaceConf otherConf = (FaceConf) other;
        out = this.filename.equals(otherConf.filename)&&
                this.faces == otherConf.faces;
    }
    return out;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.filename)*(faces+1);
    }

    @Override
    public String toString(){
        StringBuilder out = new StringBuilder();
        out.append("File: ").append(filename).append(", Faces: ").append(faces).append(System.lineSeparator());
        for(String i : faceMap.keySet()){
            out.append(i).append("=").append(faceMap.get(i).toString()).append(System.lineSeparator());
        }
        return out.toString();
    }
}
