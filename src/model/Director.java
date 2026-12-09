package model;

import java.io.Serializable;
/**
 * A class representing a movie director by name.
 * @author Diya Gnanasambandam
 * @version 1.0
 */
public class Director implements Serializable
{
  private String director;

  /**
   * No-argument constructor setting the director's name to "unknown".
   */
  public Director()
  {
    director = "unknown";

  }

  /**
   * One-argument constructor setting the director's name.
   * @param director the director's name
   */
  public Director(String director)
  {
    this.director = director;
  }

  /**
   * Gets the director's name.
   * @return the director's name
   */
  public String getDirector()
  {
    return director;
  }

  /**
   * Sets the director's name.
   * @param director the director's new name
   */
  public void setDirector(String director)
  {
    this.director = director;
  }

  /**
   * Returns a string representation of the director.
   * @return a string in the format "Director: name"
   */
  public String toString()
  {
    return "Director: " + director;
  }

  /**
   * Compares this director with the given object by name.
   * @param obj the object to compare with
   * @return true if the given object has the same class and director name
   */
  public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
    {
      return false;
    }

    Director other = (Director) obj;
    return director.equals(other.director);

  }
}