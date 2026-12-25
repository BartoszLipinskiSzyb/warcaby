package pwr.student.tp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class GUIClient extends Application {
    private static Client c;

    public static void main(String[] args) {
        c = new Client();
        launch(args);
    }

	@Override
	public void start(Stage stage) throws Exception {
        stage.setScene(new Scene(new StackPane(new Text("Hello, World!")), 300, 300));
        stage.show();
	}
}
