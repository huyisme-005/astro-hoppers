package puzzles.astro.gui;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import puzzles.astro.model.AstroModel;
import puzzles.astro.model.robot;
import puzzles.common.Coordinates;
import puzzles.common.Direction;
import puzzles.common.Observer;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Objects;

import static javafx.geometry.Pos.CENTER;

public class AstroGUI extends Application implements Observer<AstroModel, String> {
    /** The resources directory is located directly underneath the gui package */
    private final static String RESOURCES_DIR = "resources/";

    // for demonstration purposes
    /**The image of the blue robot.*/
    private final Image bluerobot =  new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "robot-blue.png")));
   /**The image of the green robot.*/
    private final Image greenrobot = new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "robot-green.png")));

   /**The light blue robot image.*/
    private final Image lightrobot = new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "robot-lightblue.png")));

   /** The image of orange robot.*/
    private final Image orangerobot = new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "robot-orange.png")));

  /**The image of pink robot.*/
    private final Image pinkrobot = new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "robot-pink.png")));

   /**The image of purple robot.*/
    private final Image purplerobot = new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "robot-purple.png")));

    /**The image of white robot..*/
    private final Image whiterobot = new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "robot-white.png")));

   /**The image of yellow robot.*/
    private final Image yellowrobot = new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "robot-yellow.png")));

  /**The image of the astronaut.*/
    private final Image astro = new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "astro.png")));

    /** The image of the earth.*/
    private final Image earth = new Image(Objects.requireNonNull(getClass().getResourceAsStream(RESOURCES_DIR + "earth.png")));
   /**The map mapping the letters to the images.*/
    private final Map<Character,Image>image_map=Map.of(
            'A',astro,
            'B',bluerobot,
            'C',greenrobot,
            'D',lightrobot,
            'E',orangerobot,
            'F',pinkrobot,
            'G',purplerobot,
            'H',whiterobot,
            'I',yellowrobot
            ,'*', earth
    );

    /**The background image of the game.*/
    private final BackgroundImage backgroundImage = new BackgroundImage( new Image( getClass().getResource("resources/space.png").toExternalForm()), BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
    /**The background of the game.*/
    private final Background background = new Background(backgroundImage);

    /**The main window of the game.*/
    private BorderPane bp;
    /**The board of the game.*/
    private GridPane gp;

    /**The model of the astronaut.*/
    private AstroModel astroModel;

    /** The status bar.*/
    private final Label stat=new Label();

    /** The size of all icons, in square dimension */
    private final static int ICON_SIZE = 75;

    /**The filechooser.*/
    private final FileChooser fileChooser=new FileChooser();
    /**The stage of the game.*/
    private Stage stage;

    /**
     * The function to initialize the astro model and necessary data for the game.
     * @throws IOException -Input/output exception.
     */
    public void init() throws IOException {
        try {
            String filename = getParameters().getRaw().getFirst();
            this.astroModel = new AstroModel(filename);
            this.astroModel.addObserver(this);
            this.stat.setAlignment(CENTER);
            this.fileChooser.setTitle("Open Resource File");
            this.fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Text Files"
                    ,"*.txt")
            );
            this.fileChooser.setInitialDirectory(
                    new File(Paths.get(".").toAbsolutePath()
                            .normalize().toString())
            );
        } catch(IOException ioe){
          ioe.printStackTrace();
        }
    }

    /**
     * The function to start the game.
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     * Applications may create other stages, if needed, but they will not be
     * primary stages.
     * @throws Exception - the game's exception.
     */
    @Override
    public void start(Stage stage) throws Exception {
        this.stage=stage;
        Button north=new Button("N");
        north.setOnAction(event->{
            try {
                this.astroModel.make_a_move(Direction.NORTH);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Button south=new Button("S");
        south.setOnAction(event->{
            try {
                this.astroModel.make_a_move(Direction.SOUTH);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Button east=new Button("E");
        east.setOnAction(event->{
            try {
                this.astroModel.make_a_move(Direction.EAST);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        Button west=new Button("W");
        west.setOnAction(event->{
            try {
                this.astroModel.make_a_move(Direction.WEST);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        GridPane buttons=new GridPane();
        Button load=new Button("Load");
        load.setOnAction(event->{
            File file=fileChooser.showOpenDialog(stage);
            if(file!=null){
                try {
                    this.astroModel.load(file.getPath());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Button reset=new Button("Reset");
        reset.setOnAction(event -> {
            try {
                this.astroModel.reset();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        Button hint=new Button("Hint");
        hint.setOnAction(event -> {
            try {
                this.astroModel.hint();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        HBox bot_buttons=new HBox(load,reset,hint);
        buttons.add(north,1,0);
        buttons.add(south,1,2);
        buttons.add(west,0,1);
        buttons.add(east,2,1);
        this.stat.setAlignment(CENTER);
        this.bp=new BorderPane();
        this.bp.setTop(this.stat);
        this.bp.setBottom(bot_buttons);
        this.bp.setRight(buttons);
        createGridPane(this.astroModel);
        this.bp.setCenter(this.gp);
        Scene scene=new Scene(this.bp);
        scene.addEventFilter(KeyEvent.KEY_PRESSED,keyEvent->{
            switch(keyEvent.getCode()){
                case KeyCode.LEFT,KeyCode.A-> {
                    try {
                        astroModel.make_a_move(Direction.WEST);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                case KeyCode.RIGHT,KeyCode.D-> {
                    try {
                        astroModel.make_a_move(Direction.EAST);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                case KeyCode.UP,KeyCode.W-> {
                    try {
                        astroModel.make_a_move(Direction.NORTH);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                case KeyCode.DOWN,KeyCode.S-> {
                    try {
                        astroModel.make_a_move(Direction.SOUTH);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                case KeyCode.SPACE ->  {
                    try {
                        astroModel.reset();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
        this.stage.setScene(scene);
        this.stage.setTitle("AstroGUI");
        this.stage.show();
        update(astroModel,"");
    }

    /**
     * The function to update the game.
     * @param astroModel the object that wishes to inform this object
     *                about something that has happened.
     * @param msg optional data the server model can send to the observer
     *
     * @throws IOException the input/output exception.
     */

    @Override
    public void update(AstroModel astroModel, String msg) throws IOException {
              if(this.gp.getRowCount()!=astroModel.getRowNumber()){
                  createGridPane(astroModel);
              }
              for(int i=0;i<this.astroModel.getRowNumber();i++){
                  for(int j=0;j<this.astroModel.getColNumber();j++){
                      Coordinates coord=new Coordinates(i,j);
                      robot tmp=this.astroModel.getContent(coord);
                      Button button=(Button)gp.getChildren().get(i*this.astroModel
                              .getRowNumber()+j);
                      //robots, then earth, then blank
                      if(tmp!=null){
                          Image image=tmp.val()=='A'?this.astro:image_map.get(tmp.val());
                          button.setGraphic(new ImageView(image));
                      }
                      else if(this.astroModel.goalcoord().equals(coord)){
                          button.setGraphic(new ImageView(earth));
                      }
                      else{button.setGraphic(null);}
                  }
              }
              this.stat.setText(msg);
              this.stage.sizeToScene();
    }

    /**
     * The function to create the gridpane for the game.
     * @param model the model of the astronaut.
     */
    public void createGridPane(AstroModel model){
        this.gp=new GridPane();
        for(int i=0;i<model.getRowNumber();i++){
            for(int j=0;j<model.getColNumber();j++){
                Coordinates coord=new Coordinates(i,j);
                Button tile=new Button();
                tile.setMinSize(ICON_SIZE,ICON_SIZE);
                tile.setMaxSize(ICON_SIZE,ICON_SIZE);
                tile.setOnAction(event->{
                    try {
                        model.select(model.getContent(coord));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
                tile.setBackground(background);
                gp.add(tile,i,j);
            }
        }
        this.bp.setCenter(gp);
    }

    /**
     * The main function to launch the game.
     * @param args - the list of string arguments.
     */
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java AstroGUI filename");
        } else {
                Application.launch(args);
        }
    }
}
