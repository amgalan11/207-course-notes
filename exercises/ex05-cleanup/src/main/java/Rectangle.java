/**
 * A {@code Rectangle} object representing a rectangle shape with a width and height that can be
 * scaled and compared by area.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a new {@code Rectangle} object.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of this {@code Rectangle} object.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by a factor of {@code factor}.
   *
   * @param factor a multiplier
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether the area of this rectangle is larger than {@code other}'s area.
   *
   * @param other another {@code Rectangle} object to compare
   * @return whether this rectangle's area is larger than {@code other}'s area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
