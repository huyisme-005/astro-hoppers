package puzzles.hoppers.gui;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import puzzles.common.Coordinates;
import puzzles.common.Observer;
import javafx.stage.FileChooser;
import puzzles.hoppers.model.HoppersModel;

import javafx.application.Application;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class HoppersGUI extends Application implements Observer<HoppersModel, String> {
    /** The resources directory is located directly underneath the gui package */
    private final static String RESOURCES_DIR = "resources/";

    // for demonstration purposes
    private Image redFrog = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"red_frog.png"));
    private Image greenFrog = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"green_frog.png"));
    private Image water = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"water.png"));
    private Image lilyPad = new Image(getClass().getResourceAsStream(RESOURCES_DIR+"lily_pad.png"));


    /** The size of all icons, in square dimension */
    private final static int ICON_SIZE = 75;

    private GridPane boardGrid;
    private HoppersModel model;
    private Label status;
    private FileChooser fileChooser;
    private BorderPane borderPane;


    public void init() throws IOException {
        String filename = getParameters().getRaw().get(0);
        model = new HoppersModel(filename);
        model.addObserver(this::update);
    }

    @Override
    public void start(Stage stage) throws Exception {
        fileChooser = new FileChooser();
        //boarderPane
        borderPane = new BorderPane();
        ///STATUS
        status = new Label();
        BorderPane statusPane = new BorderPane(status);
        borderPane.setTop(statusPane);

        /*button.setGraphic(new ImageView(redFrog));
        button.setMinSize(ICON_SIZE, ICON_SIZE);
        button.setMaxSize(ICON_SIZE, ICON_SIZE);*/

        ///GRID
        updateGrid(model);
        borderPane.setCenter(boardGrid);
        ///CMD BUTTONS
        HBox bottonHolder = new HBox();
        borderPane.setBottom(bottonHolder);
        ///3 buttons
        /// .............................
        /// Load
        Button loadButton = new Button("Load");
        loadButton.setOnAction((event)->{
            File file = fileChooser.showOpenDialog(stage);
            if (file != null) {
                model.loadFile(file);
            }
        });
        // Reset
        Button resetButton = new Button("Reset");
        resetButton.setOnAction((event)->{
            model.reset();
        });
        // Hint
        Button hintButton = new Button("Hint");
        hintButton.setOnAction((event)->{
            model.hint();
        });

        bottonHolder.getChildren().add(loadButton);
        bottonHolder.getChildren().add(resetButton);
        bottonHolder.getChildren().add(hintButton);



        Scene scene = new Scene(borderPane);
        stage.setScene(scene);
        stage.setTitle("HoppersGUI");
        stage.show();
    }

    private void updateGrid(HoppersModel model){
        //board
        // ... this can change it might get fuckey
        // so ummm regen the board when a file is changed ???
        // you must be kidding me
        boardGrid = new GridPane();
        int rows = model.boardRows();
        int cols = model.boardCols();

        for(int row=0;row<rows;row+=1){
            for(int col=0;col<cols;col+=1){
                Button tile = new Button();
                tile.setMinSize(ICON_SIZE,ICON_SIZE);
                tile.setMaxSize(ICON_SIZE,ICON_SIZE);
                char c = model.getTile(row,col);
                switch (c){
                    case 'R' ->{
                        tile.setGraphic(new ImageView(redFrog));
                    }
                    case 'G' ->{
                        tile.setGraphic(new ImageView(greenFrog));
                    }
                    case '.' ->{
                        tile.setGraphic(new ImageView(lilyPad));
                    }
                    default -> {
                        tile.setGraphic(new ImageView(water));
                    }
                }
                int finalRow = row;
                int finalCol = col;
                tile.setOnAction((event)->{
                    model.select(new Coordinates(finalRow, finalCol));
                });
                boardGrid.add(tile,col,row);
            }
        }
        borderPane.setCenter(boardGrid);
    }

    @Override
    public void update(HoppersModel hoppersModel, String msg) {
        // now do
        // this.boardGrid
        status.setText(msg);
        updateGrid(hoppersModel);


    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java HoppersPTUI filename");
        } else {
            Application.launch(args);
        }
    }
}
