package model;

import java.io.Serializable;
/**
 * A class representing a genre of the movie.
 * @author Anna Matviienko
 * @version 1.0
 */
public class Genre implements Serializable
{
  private String genreName;

  /**
   * 1-argument constructor setting the genre name.
   * @param genreName the genre name
   */
  public Genre(String genreName)
  {
    this.genreName = genreName;
  }

  /**
   * Gets the genre name.
   * @return the genre name
   */
  public String getGenreName()
  {
    return genreName;
  }

  /**
   * Sets the genre name.
   * @param genreName what the genre name will be set to
   */
  public void setGenreName(String genreName)
  {
    this.genreName = genreName;
  }

  /**
   * Returns a string representation of the genre.
   * @return a string representation of the genre in the format: "Genre: genre"
   */
  public String toString()
  {
    return "Genre: "+ genreName;
  }

  /**
   * Compares genre names of two genres.
   * @param obj the object to compare with
   * @return true if the given object is equal to this genre
   */
  public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
    {
      return false;
    }
    Genre other = (Genre) obj;
    return genreName.equals(other.genreName);
  }
}
