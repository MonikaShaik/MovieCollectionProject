package model;

import java.util.ArrayList;
import java.io.Serializable;

/**
 * A class representing a list of genres.
 * @author Anna Matviienko
 * @version 1.0
 */
public class GenreList implements Serializable
{
  private ArrayList<Genre> genres;

  /**
   * 1-argument constructor initializing the GenreList.
   * @param genre the genre name
   */
  public GenreList(Genre genre)
  {
    genres = new ArrayList<>();
    genres.add(genre);
  }
  /**
   * No-argument constructor initializing empty GenreList.
   */
  public GenreList()
  {
    genres = new ArrayList<>();
  }

  /**
   * Checks if list of genres contains particular genre.
   * @param genre the genre name
   *
   * @return the boolean
   */
  public boolean contains(Genre genre)
  {
    return genres.contains(genre);
  }

  /**
   * Adds a genre to the list.
   * @param genre the genre to add to the list
   */
  public void addGenre(Genre genre)
  {
    genres.add(genre);
  }

  /**
   * Gets a copy of the list of genres.
   * A copy is returned so the list cannot be changed from outside the class.
   * @return a new list containing the genres
   */
  public ArrayList<Genre> getGenres()
  {
    return new ArrayList<>(genres);
  }


  /**
   * Returns a string representation of the list of genres.
   * @return a string representation of the genres in the format: "Genres: genres"
   */
  public String toString()
  {
    return "Genres: "+ genres;
  }

  /**
   * Compares two genre lists.
   * @param obj the object to compare with
   * @return true if the given object is equal to this list of genres
   */
  public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
    {
      return false;
    }
    GenreList other = (GenreList) obj;
    return genres.equals(other.genres);
  }
}
