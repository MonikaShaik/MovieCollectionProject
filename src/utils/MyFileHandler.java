package utils;

import java.io.*;
import java.util.ArrayList;
import model.Movie;
import model.Genre;

/**
 * A class responsible for saving and loading movie data.
 * @author Mariem
 * @version 1.0
 */
public class MyFileHandler {
  private static final String FILE_NAME = "movies.dat";
  private static final String WEB_FOLDER = "website/data/";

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

  /**
   * Writes movies.json and genres.json for the website.
   * @param list the movies to write
   */
  public void exportJson(ArrayList<Movie> list)
  {
    try
    {
      new File(WEB_FOLDER).mkdirs();
      PrintWriter out = new PrintWriter(WEB_FOLDER + "movies.json", "UTF-8");
      ArrayList<String> allGenres = new ArrayList<String>();

      out.println("[");
      for (int i = 0; i < list.size(); i++)
      {
        Movie m = list.get(i);
        ArrayList<Genre> genres = m.getGenres().getGenres();
        String genreText = "";

        for (int j = 0; j < genres.size(); j++)
        {
          String name = genres.get(j).getGenreName();
          if (j > 0)
          {
            genreText += ", ";
          }
          genreText += "\"" + escape(name) + "\"";
          if (!allGenres.contains(name))
          {
            allGenres.add(name);
          }
        }

        String line = "  {\"id\": " + (i + 1)
            + ", \"title\": \"" + escape(m.getTitle()) + "\""
            + ", \"year\": " + m.getReleaseYear()
            + ", \"director\": \"" + escape(m.getDirector().getDirector()) + "\""
            + ", \"genres\": [" + genreText + "]"
            + ", \"status\": \"" + escape(m.getStatus().getStatus()) + "\"}";

        if (i < list.size() - 1)
        {
          line += ",";
        }
        out.println(line);
      }
      out.println("]");
      out.close();

      PrintWriter genreOut = new PrintWriter(WEB_FOLDER + "genres.json", "UTF-8");
      genreOut.println("[");
      for (int i = 0; i < allGenres.size(); i++)
      {
        String line = "  \"" + escape(allGenres.get(i)) + "\"";
        if (i < allGenres.size() - 1)
        {
          line += ",";
        }
        genreOut.println(line);
      }
      genreOut.println("]");
      genreOut.close();
    }
    catch (IOException e)
    {
      e.printStackTrace();
    }
  }

  /**
   * Makes text safe to put between quotes in JSON.
   * @param text the text to make safe
   * @return the text with backslashes and quotes escaped
   */
  private String escape(String text)
  {
    return text.replace("\\", "\\\\").replace("\"", "\\\"");
  }
}


