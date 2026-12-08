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
 * One tab per use case: All Movies (view and remove), Add, Edit, Search and Filter.
 * All buttons and menu items share one handler, handleAction.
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
   * @param model the model manager
   */
  public void setModel(FilmboxModelManager model)
  {
    this.model = model;
    refreshTab(tabPane.getSelectionModel().getSelectedItem());
  }

  // ---------- One handler for everything ----------

  /**
   * Handles all button and menu item events.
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

  private void updateMovieTable()
  {
    ArrayList<Movie> movies = model.getAllMovies();
    movieTable.setItems(FXCollections.observableArrayList(movies));
    countLabel.setText(movies.size() + " movies in the collection");
  }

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

  /** Returns the year, or -1 if the text is not a valid year. */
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

  /** Same title (ignoring case) and year as another movie, ignoring the one being edited. */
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

  private void registerGenres(Movie movie)
  {
    ArrayList<Genre> genres = movie.getGenres().getGenres();

    for (int i = 0; i < genres.size(); i++)
    {
      Genre g = genres.get(i);
      model.addGenre(g.getGenreName());
    }
  }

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

  private String formatMovie(Movie movie)
  {
    return movie.getTitle() + " (" + movie.getReleaseYear() + ") - "
        + genreNames(movie) + " - " + movie.getDirector().getDirector()
        + " - " + movie.getStatus().getStatus();
  }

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

  private void showInfo(String title, String text)
  {
    Alert alert = new Alert(AlertType.INFORMATION);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(text);
    alert.showAndWait();
  }

  // ---------- Inner classes (same idea as MyTabListener in the Student example) ----------

  private class MyTabListener implements ChangeListener<Tab>
  {
    public void changed(ObservableValue<? extends Tab> tab, Tab oldTab, Tab newTab)
    {
      refreshTab(newTab);
    }
  }

  private class MovieConverter extends StringConverter<Movie>
  {
    public String toString(Movie movie)
    {
      return movie == null ? "" : formatMovie(movie);
    }

    public Movie fromString(String text)
    {
      return null;
    }
  }
}

