package view;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.util.StringConverter;
import model.Director;
import model.FilmboxModelManager;
import model.Genre;
import model.GenreList;
import model.Movie;
import model.Status;
import model.Year;

import java.util.ArrayList;

/**
 * Controller for the FILMBOX window (MainView.fxml).
 * The window has one tab per use case: All Movies (view and remove), Add,
 * Edit, Search and Filter. All buttons and menu items share one handler,
 * handleAction, and a tab listener refreshes a tab when it is selected.
 * The controller does not store any movies itself, it uses the
 * FilmboxModelManager for all changes to the collection.
 * @version 1.0
 */
public class MainController
{
  private static final String[] STATUS_VALUES = {"Not Watched", "Want To Watch", "Watched"};
  private static final String ALL = "All";

  private FilmboxModelManager model;

  private ArrayList<String> addGenres = new ArrayList<String>();
  private ArrayList<String> editGenres = new ArrayList<String>();

  // Menu
  @FXML private MenuItem exitMenuItem;
  @FXML private MenuItem aboutMenuItem;

  // Tabs
  @FXML private TabPane tabPane;
  @FXML private Tab allMoviesTab;
  @FXML private Tab addTab;
  @FXML private Tab editTab;
  @FXML private Tab searchTab;
  @FXML private Tab filterTab;

  // All movies / remove
  @FXML private Label countLabel;
  @FXML private TableView<Movie> movieTable;
  @FXML private TableColumn<Movie, String> titleColumn;
  @FXML private TableColumn<Movie, String> yearColumn;
  @FXML private TableColumn<Movie, String> genreColumn;
  @FXML private TableColumn<Movie, String> directorColumn;
  @FXML private TableColumn<Movie, String> statusColumn;
  @FXML private Button removeButton;

  // Add
  @FXML private TextField addTitleField;
  @FXML private TextField addYearField;
  @FXML private ComboBox<String> addGenreBox;
  @FXML private Button addGenreButton;
  @FXML private Label addGenreLabel;
  @FXML private TextField addDirectorField;
  @FXML private ComboBox<String> addStatusBox;
  @FXML private Button addButton;
  @FXML private Label addMessageLabel;

  // Edit
  @FXML private ComboBox<Movie> editMovieBox;
  @FXML private TextField editTitleField;
  @FXML private TextField editYearField;
  @FXML private ComboBox<String> editGenreBox;
  @FXML private Button editGenreButton;
  @FXML private Label editGenreLabel;
  @FXML private TextField editDirectorField;
  @FXML private ComboBox<String> editStatusBox;
  @FXML private Button editSaveButton;
  @FXML private Label editMessageLabel;

  // Search
  @FXML private TextField searchField;
  @FXML private Button searchButton;
  @FXML private Label searchMessageLabel;
  @FXML private TextArea searchArea;

  // Filter
  @FXML private ComboBox<String> genreFilterBox;
  @FXML private TextField yearFilterField;
  @FXML private ComboBox<String> statusFilterBox;
  @FXML private Button filterButton;
  @FXML private Button clearButton;
  @FXML private Label filterMessageLabel;
  @FXML private TextArea filterArea;

  /**
   * Called by FXMLLoader after the @FXML fields have been filled in.
   * Sets up the table columns, fills the status boxes and adds the tab
   * listener. The model is not available yet, it is given later in setModel.
   */
  public void initialize()
  {
    titleColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitle()));
    yearColumn.setCellValueFactory(c -> new SimpleStringProperty("" + c.getValue().getReleaseYear()));
    genreColumn.setCellValueFactory(c -> new SimpleStringProperty(genreNames(c.getValue())));
    directorColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDirector().getDirector()));
    statusColumn.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStatus().getStatus()));

    addStatusBox.getItems().addAll(STATUS_VALUES);
    addStatusBox.getSelectionModel().select(0);
    editStatusBox.getItems().addAll(STATUS_VALUES);
    editStatusBox.getSelectionModel().select(0);

    statusFilterBox.getItems().add(ALL);
    statusFilterBox.getItems().addAll(STATUS_VALUES);
    statusFilterBox.getSelectionModel().select(0);

    editMovieBox.setConverter(new MovieConverter());

    tabPane.getSelectionModel().selectedItemProperty().addListener(new MyTabListener());
  }

  /**
   * Gives the controller the model and fills the selected tab.
   * @param model the model manager used for all changes to the collection
   */
  public void setModel(FilmboxModelManager model)
  {
    this.model = model;
    refreshTab(tabPane.getSelectionModel().getSelectedItem());
  }

  // ---------- One handler for everything ----------

  /**
   * Handles all button and menu item events. The source of the event
   * decides which use case or action is carried out. Nothing except
   * the Exit and About menu items is handled before the model is set.
   * @param e the event
   */
  public void handleAction(ActionEvent e)
  {
    Object source = e.getSource();

    if (source == exitMenuItem)
    {
      Alert alert = new Alert(AlertType.CONFIRMATION,
          "Do you really want to exit the program?", ButtonType.YES, ButtonType.NO);
      alert.setTitle("Exit");
      alert.setHeaderText(null);
      alert.showAndWait();
      if (alert.getResult() == ButtonType.YES)
      {
        System.exit(0);
      }
    }
    else if (source == aboutMenuItem)
    {
      showInfo("About", "FILMBOX - a program for managing a personal movie collection.");
    }
    else if (model == null)
    {
      return;
    }
    else if (source == removeButton)
    {
      removeSelectedMovie();
    }
    else if (source == addGenreButton)
    {
      addGenreTo(addGenres, addGenreBox, addGenreLabel);
    }
    else if (source == addButton)
    {
      addMovie();
    }
    else if (source == editMovieBox)
    {
      fillEditFields(editMovieBox.getSelectionModel().getSelectedItem());
    }
    else if (source == editGenreButton)
    {
      addGenreTo(editGenres, editGenreBox, editGenreLabel);
    }
    else if (source == editSaveButton)
    {
      saveEditedMovie();
    }
    else if (source == searchButton)
    {
      searchMovies();
    }
    else if (source == filterButton)
    {
      filterMovies();
    }
    else if (source == clearButton)
    {
      yearFilterField.clear();
      genreFilterBox.getSelectionModel().select(0);
      statusFilterBox.getSelectionModel().select(0);
      filterMessageLabel.setText("");
      filterArea.clear();
    }
  }

  // ---------- Use cases ----------

  /**
   * Use case Add a movie. Checks the title and release year, checks that
   * the movie is not already in the collection, then adds the movie, saves
   * the collection and clears the form. An error or duplicate message is
   * shown in the Add tab instead if the movie cannot be added.
   */
  private void addMovie()
  {
    String title = addTitleField.getText().trim();
    int year = parseYear(addYearField.getText());

    if (title.isEmpty() || year == -1)                          // ALT1
    {
      addMessageLabel.setText("Title and a valid release year are required.");
      return;
    }

    Movie movie = buildMovie(title, year, addGenres, addDirectorField.getText(),
        addStatusBox.getValue());

    if (isDuplicate(movie, null))                               // ALT2
    {
      addMessageLabel.setText("This movie is already in the collection.");
      return;
    }

    registerGenres(movie);
    model.addMovie(movie);
    model.save();

    addTitleField.clear();
    addYearField.clear();
    addDirectorField.clear();
    addGenres.clear();
    addGenreLabel.setText("(none)");
    addStatusBox.getSelectionModel().select(0);
    addMessageLabel.setText("\"" + title + "\" was added.");
    updateGenreBoxes();
  }

  /**
   * Use case Edit movie data. Builds a new movie from the fields in the Edit
   * tab and replaces the selected movie with it. The title and release year
   * are checked, and the edited movie must not duplicate another movie.
   * The collection is saved after the change.
   */
  private void saveEditedMovie()
  {
    Movie selected = editMovieBox.getSelectionModel().getSelectedItem();
    if (selected == null)
    {
      editMessageLabel.setText("Select a movie to edit.");
      return;
    }

    String title = editTitleField.getText().trim();
    int year = parseYear(editYearField.getText());

    if (title.isEmpty() || year == -1)                          // ALT2
    {
      editMessageLabel.setText("Title and a valid release year are required.");
      return;
    }

    Movie edited = buildMovie(title, year, editGenres, editDirectorField.getText(),
        editStatusBox.getValue());

    if (isDuplicate(edited, selected))
    {
      editMessageLabel.setText("Another movie with this title and year already exists.");
      return;
    }

    registerGenres(edited);
    model.editMovie(selected, edited);
    model.save();
    editMessageLabel.setText("Changes saved.");
    updateEditBox();
    updateGenreBoxes();
  }

  /**
   * Use case Remove a movie. Removes the movie selected in the table after
   * the collector has confirmed with Yes. If the collector answers No,
   * nothing is changed. The collection is saved after the removal.
   */
  private void removeSelectedMovie()
  {
    Movie selected = movieTable.getSelectionModel().getSelectedItem();
    if (selected == null)
    {
      showInfo("Remove", "Select a movie to remove.");
      return;
    }

    Alert alert = new Alert(AlertType.CONFIRMATION,
        "Remove \"" + selected.getTitle() + "\" from the collection?",
        ButtonType.YES, ButtonType.NO);
    alert.setTitle("Remove movie");
    alert.setHeaderText(null);
    alert.showAndWait();

    if (alert.getResult() == ButtonType.YES)
    {
      model.removeMovie(selected);
      model.save();
      updateMovieTable();
    }
  }

  /**
   * Use case Search movies. Searches the titles in the collection for the
   * text in the search field. At least 2 characters are required.
   * The result is shown in the search area.
   */
  private void searchMovies()
  {
    String text = searchField.getText().trim();

    if (text.length() < 2)                                      // ALT1
    {
      searchMessageLabel.setText("At least 2 characters required");
      searchArea.clear();
      return;
    }

    searchMessageLabel.setText("");
    showResult(model.searchByTitle(text), searchArea, searchMessageLabel);
  }

  /**
   * Use case Filter movies. Shows the movies that match all the chosen
   * filters (genre, status and release year). A filter that is left empty
   * is not used. The result is shown in the filter area.
   */
  private void filterMovies()
  {
    ArrayList<Movie> result = model.getAllMovies();
    filterMessageLabel.setText("");

    String genre = genreFilterBox.getValue();
    if (genre != null && !genre.equals(ALL))
    {
      result.retainAll(model.filterByGenre(new Genre(genre)));
    }

    String status = statusFilterBox.getValue();
    if (status != null && !status.equals(ALL))
    {
      result.retainAll(model.filterByStatus(new Status(status)));
    }

    String yearText = yearFilterField.getText().trim();
    if (!yearText.isEmpty())
    {
      int year = parseYear(yearText);
      if (year == -1)
      {
        filterMessageLabel.setText("Enter a valid year, or leave it empty.");
        filterArea.clear();
        return;
      }
      result.retainAll(model.filterByYear(year));
    }

    showResult(result, filterArea, filterMessageLabel);
  }

  // ---------- Updating the tabs ----------

  /**
   * Updates the content of a tab so it shows the current collection.
   * Nothing happens if the model has not been set or no tab is given.
   * @param tab the tab to update
   */
  private void refreshTab(Tab tab)
  {
    if (model == null || tab == null)
    {
      return;
    }
    if (tab == allMoviesTab)
    {
      updateMovieTable();
    }
    else if (tab == editTab)
    {
      updateEditBox();
      updateGenreBoxes();
    }
    else if (tab == addTab || tab == filterTab)
    {
      updateGenreBoxes();
    }
  }

  /**
   * Fills the table in the All Movies tab with all movies in the collection
   * and updates the movie count.
   */
  private void updateMovieTable()
  {
    ArrayList<Movie> movies = model.getAllMovies();
    movieTable.setItems(FXCollections.observableArrayList(movies));
    countLabel.setText(movies.size() + " movies in the collection");
  }

  /**
   * Fills the movie box in the Edit tab with all movies in the collection.
   * The movie that was selected before is selected again if it still exists,
   * otherwise the first movie is selected.
   */
  private void updateEditBox()
  {
    int currentIndex = editMovieBox.getSelectionModel().getSelectedIndex();
    ArrayList<Movie> movies = model.getAllMovies();

    editMovieBox.getItems().clear();
    editMovieBox.getItems().addAll(movies);

    if (movies.isEmpty())
    {
      return;
    }
    if (currentIndex == -1 || currentIndex >= movies.size())
    {
      editMovieBox.getSelectionModel().select(0);
    }
    else
    {
      editMovieBox.getSelectionModel().select(currentIndex);
    }
  }

  /**
   * Fills the genre boxes in the Add, Edit and Filter tabs with the genres
   * known to the model. The genre chosen in the filter box is kept if it
   * still exists, otherwise All is selected.
   */
  private void updateGenreBoxes()
  {
    ArrayList<String> names = new ArrayList<String>();
    for (int i = 0; i < model.getAllGenres().size(); i++)
    {
      Genre g = model.getAllGenres().get(i);
      names.add(g.getGenreName());
    }

    addGenreBox.getItems().setAll(names);
    editGenreBox.getItems().setAll(names);

    String current = genreFilterBox.getValue();
    genreFilterBox.getItems().clear();
    genreFilterBox.getItems().add(ALL);
    genreFilterBox.getItems().addAll(names);
    genreFilterBox.setValue(current != null && genreFilterBox.getItems().contains(current) ? current : ALL);
  }

  /**
   * Fills the fields in the Edit tab with the information of a movie.
   * The fields are left unchanged if no movie is given.
   * @param movie the movie selected for editing
   */
  private void fillEditFields(Movie movie)
  {
    editGenres.clear();
    editMessageLabel.setText("");
    if (movie == null)
    {
      return;
    }

    editTitleField.setText(movie.getTitle());
    editYearField.setText("" + movie.getReleaseYear());
    editDirectorField.setText(movie.getDirector().getDirector());
    editStatusBox.setValue(movie.getStatus().getStatus());

    ArrayList<Genre> list = movie.getGenres().getGenres();
    for (int i = 0; i < list.size(); i++)
    {
      editGenres.add(list.get(i).getGenreName());
    }
    editGenreLabel.setText(editGenres.isEmpty() ? "(none)" : String.join(", ", editGenres));
  }

  // ---------- Helpers ----------

  /**
   * Adds the genre typed in a genre box to a list of chosen genres and shows
   * the list in a label. Empty text and genres already in the list are ignored.
   * The text in the box is cleared afterwards.
   * @param list the list of chosen genre names to add to
   * @param box the genre box the genre is typed or chosen in
   * @param label the label showing the chosen genres
   */
  private void addGenreTo(ArrayList<String> list, ComboBox<String> box, Label label)
  {
    String name = box.getEditor().getText().trim();
    if (!name.isEmpty() && !list.contains(name))
    {
      list.add(name);
      label.setText(String.join(", ", list));
    }
    box.getEditor().clear();
  }

  /**
   * Creates a movie from the information entered in the window.
   * The director is only set if one was entered.
   * @param title the title of the movie
   * @param year the release year of the movie
   * @param genres the names of the movie's genres
   * @param director the name of the director, may be empty
   * @param status the watch status of the movie
   * @return the new movie
   */
  private Movie buildMovie(String title, int year, ArrayList<String> genres, String director, String status)
  {
    Movie movie = new Movie(new Year(year), title);
    for (int i = 0; i < genres.size(); i++)
    {
      String name = genres.get(i);
      movie.addGenre(new Genre(name));
    }
    if (!director.trim().isEmpty())
    {
      movie.setDirector(new Director(director.trim()));
    }
    movie.setStatus(new Status(status));
    return movie;
  }

  /**
   * Converts text to a release year.
   * @param text the text to convert
   * @return the year if the text is a whole number from 1888 to 2100, otherwise -1
   */
  private int parseYear(String text)
  {
    try
    {
      int year = Integer.parseInt(text.trim());
      if (year >= 1888 && year <= 2100)
      {
        return year;
      }
    }
    catch (NumberFormatException ex)
    {
      return -1;
    }
    return -1;
  }

  /**
   * Checks whether another movie in the collection has the same title
   * (ignoring upper and lower case) and the same release year.
   * @param candidate the movie to check
   * @param ignore a movie in the collection that is not compared, for example
   * the movie being edited, or null to compare with all movies
   * @return true if a duplicate exists, otherwise false
   */
  private boolean isDuplicate(Movie candidate, Movie ignore)
  {
    ArrayList<Movie> movies = model.getAllMovies();

    for (int i = 0; i < movies.size(); i++)
    {
      Movie m = movies.get(i);

      if (m != ignore
          && m.getTitle().equalsIgnoreCase(candidate.getTitle())
          && m.getReleaseYear() == candidate.getReleaseYear())
      {
        return true;
      }
    }
    return false;
  }

  /**
   * Adds the genres of a movie to the model's list of available genres.
   * @param movie the movie whose genres are added
   */
  private void registerGenres(Movie movie)
  {
    ArrayList<Genre> genres = movie.getGenres().getGenres();

    for (int i = 0; i < genres.size(); i++)
    {
      Genre g = genres.get(i);
      model.addGenre(g.getGenreName());
    }
  }

  /**
   * Shows a list of movies in a text area, one movie per line, and a message
   * with the number of movies. If the list is empty, the area is cleared and
   * a no-results message is shown.
   * @param movies the movies to show
   * @param area the text area to show the movies in
   * @param message the label to show the message in
   */
  private void showResult(ArrayList<Movie> movies, TextArea area, Label message)
  {
    if (movies.isEmpty())                                       // ALT2 / ALT5
    {
      area.clear();
      message.setText("No matching movies were found.");
      return;
    }

    String text = "";
    for (int i = 0; i < movies.size(); i++)
    {
      Movie m = movies.get(i);
      text += formatMovie(m) + "\n";
    }
    area.setText(text);
    message.setText(movies.size() + " movies found.");
  }

  /**
   * Creates a one-line description of a movie.
   * @param movie the movie to describe
   * @return a string with the title, release year, genres, director and status
   */
  private String formatMovie(Movie movie)
  {
    return movie.getTitle() + " (" + movie.getReleaseYear() + ") - "
        + genreNames(movie) + " - " + movie.getDirector().getDirector()
        + " - " + movie.getStatus().getStatus();
  }

  /**
   * Creates a text with the names of a movie's genres.
   * @param movie the movie whose genres are listed
   * @return the genre names separated by commas, or an empty string if
   * the movie has no genres
   */
  private String genreNames(Movie movie)
  {
    String result = "";
    ArrayList<Genre> genres = movie.getGenres().getGenres();

    for (int i = 0; i < genres.size(); i++)
    {
      Genre g = genres.get(i);
      result += (result.isEmpty() ? "" : ", ") + g.getGenreName();
    }
    return result;
  }

  /**
   * Shows an information message in a dialog and waits until it is closed.
   * @param title the title of the dialog
   * @param text the message to show
   */
  private void showInfo(String title, String text)
  {
    Alert alert = new Alert(AlertType.INFORMATION);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(text);
    alert.showAndWait();
  }

  // ---------- Inner classes (same idea as MyTabListener in the Student example) ----------

  /**
   * A listener that updates a tab when it is selected, so the tab always
   * shows the current collection.
   */
  private class MyTabListener implements ChangeListener<Tab>
  {
    /**
     * Called when another tab is selected.
     * @param tab the observed value
     * @param oldTab the tab that was selected before
     * @param newTab the tab that is selected now
     */
    public void changed(ObservableValue<? extends Tab> tab, Tab oldTab, Tab newTab)
    {
      refreshTab(newTab);
    }
  }

  /**
   * Converts a movie to the text shown in the movie box in the Edit tab.
   */
  private class MovieConverter extends StringConverter<Movie>
  {
    /**
     * Gets the text shown for a movie.
     * @param movie the movie to convert
     * @return a one-line description of the movie, or an empty string if no movie is given
     */
    public String toString(Movie movie)
    {
      return movie == null ? "" : formatMovie(movie);
    }

    /**
     * Not used, because the movie box cannot be edited by typing.
     * @param text the text to convert
     * @return always null
     */
    public Movie fromString(String text)
    {
      return null;
    }
  }
}
