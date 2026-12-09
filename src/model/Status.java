package model;

import java.io.Serializable;
/**
 * A class representing a status of movie with three possible options: Watched, NotWatched, WantToWatch.
 * @author Anna Matviienko
 * @version 1.0
 */
public class Status implements Serializable
{
  private String status;

  /**
   * zero-argument constructor setting the default status as NotWatched.
   */
  public Status()
  {
    status = "Not Watched";
  }

  /**
   * 1-argument constructor setting the status.
   * @param status the status of the movie
   */
  public Status(String status)
  {
    this.status = status;
  }

  /**
   * Gets the status.
   * @return the status
   */
  public String getStatus()
  {
    return status;
  }

  /**
   * Sets the status.
   * @param status what the status will be set to
   */
  public void setStatus(String status)
  {
    this.status = status;
  }

  /**
   * Returns a string representation of the status.
   * @return a string representation of the status in the format: "Status: status"
   */
  public String toString()
  {
    return "Status: "+ status;
  }

  /**
   * Compares status of two movies.
   * @param obj the object to compare with
   * @return true if the given object is equal to this status
   */
  public boolean equals(Object obj)
  {
    if (obj == null || obj.getClass() != getClass())
    {
      return false;
    }
    Status other = (Status) obj;
    return status.equals(other.status);
  }
}
