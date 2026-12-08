/** A rectangle with mutable width and height. */
public class Rectangle {
  private double width;
  private double height;

  /** Creates a rectangle with the given dimensions. */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /** Returns the area of this rectangle. */
  public double area() {
    return width * height;
  }

  /**
   * Scales this rectangle's width and height by a factor.
   *
   * @param factor the amount to multiply the width and height by
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Returns whether this rectangle has a larger area than the given rectangle.
   *
   * @param other rectangle to compare against
   * @return whether this rectangle is larger
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
