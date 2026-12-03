package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Collector;
import model.FilmboxModelManager;

import java.io.IOException;

/**
 * Starts the FILMBOX JavaFX application. The layout comes from MainView.fxml.
 * @version 1.0
 */
public class FilmboxGUI extends Application
{
  public void start(Stage window) throws IOException
  {
    window.setTitle("FILMBOX - Movie Collection");

    FilmboxModelManager modelManager = new FilmboxModelManager(new Collector("Collector"));
    // TODO: load the saved collection here (the manager has save() but no load() yet).

    FXMLLoader loader = new FXMLLoader();
    loader.setLocation(getClass().getResource("MainView.fxml"));
    Scene scene = new Scene(loader.load());
    scene.getStylesheets().add(getClass().getResource("FilmboxGUI.css").toExternalForm());

    MainController controller = loader.getController();
    modelManager.load();
    controller.setModel(modelManager);

    window.setScene(scene);
    window.setResizable(false);
    window.show();
  }
}
