/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML.java to edit this template
 */
package eleutheriapapazogloujavafx210105;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.shape.*;

public class EleutheriaPapazoglouJavaFX extends Application {
    private static final String[] WORDS = {"hangman", "Bicycle", "Whistle", "Elephant", "Mountain", "Kitchen",
    "Journey", "Captain", "Diamond", "Lantern", "Airport", "Potion", "Bicycle", "Popcorn", "Puppet", "Lizard",
    "Library", "Village", "Backpack", "Rainbow", "Dolphin", "Coconut", "Sandwich", "Theater", "Compass", "Pencil",
    "Keyboard", "Balloon", "Sausage", "Snowman", "Sunrise", "Mushroom", "Bathtub", "Giraffe", "Cupcake", 
    "Painting", "Camera", "Octopus", "Unicorn", "Treasure", "Elephant", "Chameleon", "Firework", "Dragonfly",
    "Iceberg", "Violin", "Telescope", "Parrot", "Hammock", "Seashell", "Scissors", "Coconut",
    "Snowflake", "Mosquito", "Kite", "Sandwich", "Tornado", "Hotdog", "Pyramid", "Sailboat", 
    "Umbrella", "Waterfall", "Sunflower", "Tadpole", "Backpack", "Caterpillar", "Cupcake", 
    "Lighthouse", "Magnet", "Paintbrush", "Dragon", "Jellyfish", "Saxophone", "Volleyball", "Pineapple",
    "Telescope", "Donut", "Cactus", "Helicopter", "Pretzel", "Kangaroo", "Bubble", "Puzzle", 
    "Robot", "Marshmallow", "Popcorn", "Feather", "Yogurt", "Seashell", "Violin", "Zebra", 
    "Koala", "Raccoon", "Guitar", "Owl", "Watermelon", "Cherry", "Banana", "Crocodile", "Waffle", "Giraffe", 
    "computer"};
    private static final int MAX_ATTEMPTS = 6;

    private String wordToGuess;
    private StringBuilder currentGuess;
    private IntegerProperty remainingAttempts;

    private Label wordLabel;
    private TextField guessInput;
    private Button guessButton;
    private Label attemptsLabel;
    private Stage primaryStage;
    private Scene hangmanScene;
    private StackPane hangman;

    /*public static void main(String[] args) {
        launch(args);
    }*/

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Hangman Game");
        homepage();
    }
// this function gets you to the homepage where you can start the game
    private void homepage(){
        // Create a StackPane as the root node
        StackPane root = new StackPane();
               

        // Create a Text object for the title
        Text title = new Text("The Hangman Game");
        title.setFont(Font.font("Tempus Sans ITC", 27));
        title.setFill(Color.BLACK);
        title.setTranslateY(-90);

        // Create a Button with the "Let's Start" text
        Button startButton = new Button("Press to play");
        startButton.setStyle("-fx-background-color: #3d223b; -fx-text-fill: white; -fx-font-size: 18px;");
        startButton.setTranslateY(50);
        
        // the  second scene starts here
        startButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                startHangmanGame();
            }
        });

        VBox vbox = new VBox(startButton);
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(20);

        // Add the title and button to the root pane
        root.getChildren().addAll(title, startButton);

        // Create a Scene with the root pane
        Scene scene = new Scene(root, 330, 290);
        scene.getRoot().setStyle("-fx-background-color: #0c5075;");

        // Set the scene and show the stage
        primaryStage.setTitle("Hangman Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void startHangmanGame() {
        
        wordToGuess = getRandomWord();
        currentGuess = new StringBuilder(wordToGuess.length());
        for (int i = 0; i < wordToGuess.length(); i++) {
            if (i == 0 || i == wordToGuess.length() - 1) {
            currentGuess.append(wordToGuess.charAt(i));
            } else {
            currentGuess.append('_');
            }
        }
        remainingAttempts = new SimpleIntegerProperty(MAX_ATTEMPTS);
        
        Label titleLabel = new Label("Hangman Game");
        titleLabel.setFont(Font.font(20));

        wordLabel = new Label(currentGuess.toString());
        wordLabel.setFont(Font.font(18));

        attemptsLabel = new Label();
        attemptsLabel.setFont(Font.font(16));
        attemptsLabel.textProperty().bind(Bindings.concat("Remaining Attempts: ", remainingAttempts.asString()));

         
        guessInput = new TextField();
        guessButton = new Button("Guess the letter");
        guessButton.setOnAction(e -> processGuess());
        
        HBox inputBox = new HBox(guessInput, guessButton);
        inputBox.setSpacing(15);
        
        VBox infoBox = new VBox(titleLabel, wordLabel, attemptsLabel);
        infoBox.setSpacing(35);
        
        hangman = new StackPane(drawHangman());
        hangman.setAlignment(Pos.CENTER);
        
        HBox hangmanBox = new HBox(infoBox, hangman);
        HBox.setHgrow(hangman, Priority.ALWAYS);

        VBox mainBox = new VBox(hangmanBox, inputBox);
        mainBox.setSpacing(35);
        mainBox.setPadding(new Insets(35));

        Scene scene = new Scene(mainBox);
        
        // Here set the background color of the scene to light blue using CSS
        scene.getRoot().setStyle("-fx-background-color: #97d7f7;");
       
        // here set the button color using CSS
        guessButton.setStyle("-fx-background-color: #c29bc2;");

        primaryStage.setTitle("Hangman Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void processGuess() {
        String guess = guessInput.getText().toLowerCase();

        if (guess.length() != 1) {
            showAlert("Invalid guess! Please enter a single letter.");
            return;
        }

        char guessedLetter = guess.charAt(0);

        boolean letterFound = false;
        //prints "_" on all the letters except the first and last letter and makes them visible 
        for (int i = 0; i < wordToGuess.length(); i++) {
            if (wordToGuess.charAt(i) == guessedLetter) {
                currentGuess.setCharAt(i, guessedLetter);
                letterFound = true;
            }
        }

        if (!letterFound) {
            remainingAttempts.set(remainingAttempts.get() - 1);
        }

        wordLabel.setText(currentGuess.toString());
        guessInput.clear();
        
        hangman.getChildren().clear();
        hangman.getChildren().add(drawHangman());

        if (remainingAttempts.get() == 0) {
            showAlert("You lost! The word was: " + wordToGuess );
            homepage();
        } else if (currentGuess.toString().equals(wordToGuess)) {
            showAlert("Congratulations! You won the game! restart?");
            homepage();
        }
    }

    private void restartGame() {
        wordToGuess = getRandomWord();
        currentGuess = new StringBuilder(wordToGuess.length());
        for (int i = 0; i < wordToGuess.length(); i++) {
        if (i == 0 || i == wordToGuess.length() - 1) {
            currentGuess.append(wordToGuess.charAt(i));
            } else {
                currentGuess.append('_');
            }
        }
        remainingAttempts.set(MAX_ATTEMPTS);

        wordLabel.setText(currentGuess.toString());
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("The Hangman Game");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private String getRandomWord() {
        return WORDS[(int) (Math.random() * WORDS.length)];
    }
    //here is the Hangman
    private Shape drawHangman() {
        Line hangerLineV = new Line(0, 100, 0, 0);
        Line hangerLineH = new Line(0, 0, 50, 0);
        Shape hanger = Shape.union(hangerLineV, hangerLineH);
        Line noose = new Line(50, 0, 50, 10);
        Shape hangerWitnNoose = Shape.union(hanger, noose);
        
        Shape hangman = hangerWitnNoose;
        
        if (remainingAttempts.get() < 6) {
            Circle head = new Circle(50, 20, 10);
            hangman = Shape.union(head, hangman);
        }
        
        if (remainingAttempts.get() < 5) {
            Line body = new Line(50, 20, 50, 70);
            hangman = Shape.union(body, hangman);
        }
        
        if (remainingAttempts.get() < 4) {
            Line leftArm = new Line(50, 35, 30, 50);
            hangman = Shape.union(leftArm, hangman);
        }
        
        if (remainingAttempts.get() < 3) {
            Line rightArm = new Line(50, 35, 70, 50);
            hangman = Shape.union(rightArm, hangman);
        }
        
        if (remainingAttempts.get() < 2) {
            Line leftLeg = new Line(50, 70, 30, 90);
            hangman = Shape.union(leftLeg, hangman);
        }
        
        if (remainingAttempts.get() < 1) {
            Line rightLeg = new Line(50, 70, 70, 90);
            hangman = Shape.union(rightLeg, hangman);
        }

        return hangman;
    }

    public static void main(String[] args) {
        launch(args);
    }

  
}