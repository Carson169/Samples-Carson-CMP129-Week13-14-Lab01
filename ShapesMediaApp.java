//Carson Samples
//Lab Assignment 16
//12.2.26
//Course CMP-129-80231
import java.io.File;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.media.Media;
public class ShapesMediaApp extends Application
{
    //variables to determine if the glow is on or off
    private boolean glow = true;
    private boolean shadow = true;
    @Override
    public void start(Stage primaryStage)
    {
        //making tree display
        Rectangle snowGround = new Rectangle(0, 185, 320, 25);
        snowGround.setFill(Color.web("#DCEEF7"));
        Rectangle trunk = new Rectangle(146, 155, 28, 32);
        trunk.setFill(Color.web("#6D4C41"));
        Polygon topTriangle = new Polygon(160.0, 32.0, 125.0, 82.0, 195.0, 82.0);
        topTriangle.setFill(Color.web("#2E7D32"));
        Polygon middleTriangle = new Polygon(160.0, 62.0, 112.0, 118.0, 208.0, 118.0);
        middleTriangle.setFill(Color.web("#256B29"));
        Polygon bottomTriangle = new Polygon(160.0, 94.0, 98.0, 156.0, 222.0, 156.0);
        bottomTriangle.setFill(Color.web("#1B5E20"));
        Polygon star = new Polygon( 160.0, 12.0, 165.0, 23.0, 177.0, 24.0, 168.0, 32.0, 171.0, 44.0, 160.0, 37.0, 149.0, 44.0, 152.0, 32.0, 143.0, 24.0, 155.0, 23.0);
        star.setFill(Color.GOLD);
        star.setStroke(Color.GOLD);
        Circle ornament1 = new Circle(150, 74, 4.5, Color.RED);
        Circle ornament2 = new Circle(172, 76, 4.5, Color.BLUE);
        Circle ornament3 = new Circle(135, 108, 5.0, Color.ORANGE);
        Circle ornament4 = new Circle(162, 104, 4.5, Color.RED);
        Circle ornament5 = new Circle(188, 110, 5.0, Color.GOLD);
        Circle ornament6 = new Circle(120, 144, 5.5, Color.BLUE);
        Circle ornament7 = new Circle(152, 140, 5.0, Color.RED);
        Circle ornament8 = new Circle(180, 146, 5.0, Color.ORANGE);
        Circle ornament9 = new Circle(202, 148, 5.0, Color.GOLD);
        Circle BigBoy = new Circle(160, 126, 8);
        BigBoy.setFill(new RadialGradient(0, 0, 0.35, 0.35, 0.65, true, CycleMethod.NO_CYCLE, new Stop(0, Color.PINK),
            new Stop(1, Color.RED)));
        Pane drawing = new Pane(snowGround, trunk, bottomTriangle, middleTriangle, topTriangle, BigBoy, 
     ornament1, ornament2, ornament3, ornament4, ornament5, ornament6, ornament7, ornament8, ornament9, star);
        drawing.setPrefSize(320, 210);
        drawing.setMaxSize(320, 210);
        drawing.setStyle("-fx-background-color: #EAF5FA; -fx-border-color: #B0BEC5;");
        //creating glow and dropshadow effects and buttons
        Glow glowEffect = new Glow(0.8);
        DropShadow shadowEffect = new DropShadow(12, 3, 4, Color.rgb(0, 0, 0, 0.55));
        Button toggleGlowButton = new Button("Toggle Glow");
        Button toggleShadowButton = new Button("Toggle Shadow");
        //buttons to swap the value of the glow and shadow variables if you click them
        toggleGlowButton.setOnAction(event -> {
            glow = !glow;
            star.setEffect(glow ? glowEffect : null);
        });
        toggleShadowButton.setOnAction(event -> {
            shadow = !shadow;
            bottomTriangle.setEffect(shadow ? shadowEffect : null);
        });
        //making hbox for the effects
        HBox effectButtonsBox = new HBox(12, toggleGlowButton, toggleShadowButton);
        effectButtonsBox.setAlignment(Pos.CENTER);
        //creating sliderlabels
        Label sliderLabel = new Label("Ornament Size:");
        Slider sizeSlider = new Slider(4, 20, 8);
        sizeSlider.setShowTickMarks(true);
        sizeSlider.setShowTickLabels(true);
        sizeSlider.setPrefWidth(180);
        //making hbox for slider
        BigBoy.radiusProperty().bind(sizeSlider.valueProperty());
        HBox sliderBox = new HBox(10, sliderLabel, sizeSlider);
        sliderBox.setAlignment(Pos.CENTER);
        //making the music and play pause and stop buttons
        File mediaFile = new File("media/CHRISTMAS.mp3");
        Media media = new Media(mediaFile.toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(media);
        Button playButton = new Button("Play");
        Button pauseButton = new Button("Pause");
        Button stopButton = new Button("Stop");
        playButton.setOnAction(event -> mediaPlayer.play());
        pauseButton.setOnAction(event -> mediaPlayer.pause());
        stopButton.setOnAction(event -> mediaPlayer.stop());
        //putting it all in a hbox
        HBox mediaControlsBox = new HBox(12, playButton, pauseButton, stopButton);
        mediaControlsBox.setAlignment(Pos.CENTER);
        //putting all the hboxes and the tree into one vbox for a final display
        VBox FINAL = new VBox(14, drawing, effectButtonsBox, sliderBox, mediaControlsBox);
        FINAL.setAlignment(Pos.CENTER);
        //scene and stage display
        Scene scene = new Scene(FINAL, 460, 470, Color.web("#EAF5FA"));
        primaryStage.setTitle("Christmas Tree");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) 
    {
        launch(args);
    }
}