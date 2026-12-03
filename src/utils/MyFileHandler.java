package utils;

import java.io.*;
import java.util.ArrayList;
import model.Movie;

/**
 * A class responsible for saving and loading movie data.
 * @author Mariem
 * @version 1.0
 */
public class MyFileHandler {
  private static final String FILE_NAME = "movies.dat";
  /**
   * Saves the given list of movies to a binary file.
   * @param list the list of movies to save
   */
  public void saveMovies(ArrayList<Movie> list) {
    try {
      ObjectOutputStream output =
          new ObjectOutputStream(
              new FileOutputStream(FILE_NAME));

      output.writeObject(list);
      output.close();

    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  /**
   * Loads the movie list from the binary file.
   * @return an ArrayList containing the loaded movies,
   * or an empty list if loading fails
   */
  public ArrayList<Movie> loadMovies() {
    try {
      ObjectInputStream input =
          new ObjectInputStream(
              new FileInputStream(FILE_NAME));

      ArrayList<Movie> list =
          (ArrayList<Movie>) input.readObject();

      input.close();

      return list;

    } catch (IOException | ClassNotFoundException e) {
      e.printStackTrace();
      return new ArrayList<Movie>();
    }
  }
}

