package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

public class MainController {

    @FXML
    private TextFlow exception;

    @FXML
    private Button start;

    @FXML
    private Button back_to_start;

    @FXML
    private Button start_game;

    @FXML
    private Label nicknameLabel;

    @FXML
    private TextField nicknameField;

    @FXML
    private void start_method() {
        start.setVisible(false);
        nicknameLabel.setVisible(true);
        nicknameField.setVisible(true);
        nicknameField.requestFocus();
        back_to_start.setVisible(true);
        start_game.setVisible(true);
        back_to_start.setVisible(true);
        start_game.setVisible(true);
    }

    @FXML
    private void back_to_start_method(){
        start.setVisible(true);
        nicknameLabel.setVisible(false);
        nicknameField.setVisible(false);
        back_to_start.setVisible(false);
        start_game.setVisible(false);
        nicknameField.clear();
        exception.getChildren().clear();
    }

    private void appendColoredText(String text, Color color) {
        Text coloredText = new Text(text);
        coloredText.setFill(color);
        exception.getChildren().add(coloredText);
    }

    @FXML
    private void start_game_method() {
        exception.getChildren().clear();
        try {
            if (nicknameField.getText() == null || nicknameField.getText().isBlank()) {
                throw new NoTextValuesExcpetion("You must insert a nickname before starting");
            }
        }
        catch (NoTextValuesExcpetion ex) {
            appendColoredText(ex.getMessage(), Color.RED);
        }
    }


}
