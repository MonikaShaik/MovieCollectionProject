package model;

import java.io.Serializable;
/**
 * A class representing a year when movie was released.
 * @author Anna Matviienko
 * @version 1.0
 */

public class Year implements Serializable
{
  private int year;
  /**
   * 1-argument constructor setting the year.
   * @param year the release year
   */
  public Year(int year)
  {
    this.year = year;
  }

  /**
   * Gets the release year.
   * @return the release year
   */
  public int getYear()
  {
    return year;
  }

  /**
   * Sets the release year.
   * @param year what the release year will be set to
   */
  public void setYear(int year)
  {
    this.year = year;
  }

  /**
   * Returns a string representation of the year.
   * @return a string representation of the year in the format: "Year: year"
   */
  public String toString()
  {
    return "Year: "+ year;
  }

  /**
   * Compares years of two movies.
   * @param obj the object to compare with
   * @return true if the given object is equal to this year
   */
  public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
    {
      return false;
    }
    Year other = (Year) obj;
    return year == other.year;
  }

  /**
   * Creates a new year object with year of previous object.
   * The new year object has a new year.
   *
   * @return the newly created year
   */
  public Year copy()
  {
    return new Year(year);
  }

}
