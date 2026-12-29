package pwr.student.tp;

import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import pwr.student.tp.requests.CreateGameRequest;
import pwr.student.tp.requests.JoinGameRequest;
import pwr.student.tp.responses.Response;

public class GUIClient extends Application {
    private class FxClient extends Client {
		@Override
		protected void processResponse(Response response) {
            // TODO: connections with board updates etc.
            System.out.println(response.getText());
		}
    }

    private static FxClient c;
    // TODO: move to style-responsible class
    private static final Font MAIN_FONT = Font.font("Monospaced", 18);
    private static final double VERTICAL_SPACING = 10;
    private static final double HORIZONTAL_SPACING = 10;

    private static final String IP_ID = "ip";
    private static final String PORT_ID = "port";
    private static final String GAME_CODE_ID = "gameCode";

    private Scene mainScene;

    public static void main(String[] args) {
        launch(args);
    }

    // TODO: setupForm... to będą na bazie abstract factory method setupFormElement(Element e, String id) w osobnych klasach
    private void setupFormTextArea(TextArea ta, String id) {
        ta.setFont(MAIN_FONT);
        ta.setPrefRowCount(1);
        ta.setMinHeight(Region.USE_PREF_SIZE);
        ta.setMaxHeight(Region.USE_PREF_SIZE);
        ta.setId(id);
    }

    private void setupFormButton(Button btn, String id) {
        btn.setFont(MAIN_FONT);
        btn.setMinHeight(Region.USE_PREF_SIZE);
        btn.setMaxHeight(Region.USE_PREF_SIZE);
        btn.setPrefWidth(0);
        btn.setMinWidth(0);
        btn.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(btn, Priority.ALWAYS);
        btn.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.ENTER) {
                e.consume();
            }
        });
    }

    private VBox addLabel(String label, TextArea ta) {
        Text t = new Text(label);
        t.setFont(MAIN_FONT);
        return new VBox(VERTICAL_SPACING, t, ta);
    }

    private void connectAndPlay(boolean createNew) {
        if (!c.isConnected()/* TODO: || input ip and port changed*/) {
            if (c.isConnected()) {
                try {
					c.stopConnection();
				} catch (IOException e) {
				}
            }

            String ip = getElementText(IP_ID);
            if (ip == null) return;

            String port = getElementText(PORT_ID);
            if (port == null) return;

            if(!c.startConnection(ip, port)) {
                // TODO: display connection error
                System.out.println("Connection error");
                return;
            }

            System.out.println("Success");
        }

        String gameCode = getElementText(GAME_CODE_ID);
        if (gameCode == null) return;

        if (createNew) {
            c.sendMessage(new CreateGameRequest(gameCode));
        } else {
            c.sendMessage(new JoinGameRequest(gameCode));
        }
    }

    // TODO: move GUI factory methods to separate class
    // Pattern: factory method
    public Scene createConnectionForm() {
        TextArea ipTa = new TextArea("127.0.0.1");
        TextArea portTa = new TextArea("54321");
        TextArea gameCodeTa = new TextArea("1234");
        setupFormTextArea(ipTa, "ip");
        setupFormTextArea(portTa, "port");
        setupFormTextArea(gameCodeTa, "gameCode");

        Button createGameBtn = new Button("Create game");
        Button joinGameBtn = new Button("Join game");
        setupFormButton(createGameBtn, "createGameButton");
        setupFormButton(joinGameBtn, "joinGameButton");
        createGameBtn.setOnAction(e -> {
            connectAndPlay(true);
        });
        joinGameBtn.setOnAction(e -> {
            connectAndPlay(false);
        });

        HBox buttons = new HBox(HORIZONTAL_SPACING, createGameBtn, joinGameBtn);
        HBox.setHgrow(createGameBtn, Priority.ALWAYS);

        VBox form = new VBox(VERTICAL_SPACING, addLabel("ip", ipTa), addLabel("port", portTa), addLabel("code", gameCodeTa), buttons);
        return new Scene(form);
    }

    // TODO: move data extraction methods to separate class
    private String getElementText(String id) {
        if (mainScene == null) {
            return null;
        }
        TextArea found = (TextArea) mainScene.lookup("#" + id);
        if (found == null) {
            return null;
        }
        return found.getText();
    }

	@Override
	public void start(Stage stage) throws Exception {
        c = new FxClient();
        mainScene = createConnectionForm();
        stage.setScene(mainScene);
        stage.show();
	}
}
