 package model;
/**
 * A class representing a collector in the movie collection.
 * It stores the collector's name and provides access to it.
 * @author Mariem
 * @version 1.0
 */
public class Collector {

  private String name;

  /**
   * Creates a new collector with the given name.
   * @param name the name of the collector
   */
  public Collector(String name) {
    this.name = name;
  }

  /**
   * Returns the collector's name.
   * @return the name of the collector
   */
  public String getName() {
    return name;
  }


  /**
   * Returns the collector's name as a string.
   * @return the collector's name
   */
  @Override
  public String toString() {
    return name;
  }
}