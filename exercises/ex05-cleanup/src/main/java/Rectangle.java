public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width,double height){
        this.width=width;
        this.height=height;
    }

    public double area(){
        return width * height;
    }

    /**
     * Scales the rectangle's width and height by a factor
     * @param factor the amount to multiply the height and width by
     */
    public void scale(double factor) {
      width *= factor;
      height *= factor;
    }

    /**
     *  Returns whether this rectangle has a larger area than the given rectangle
     * @param other rectangle to compare against
     * @return true if this rectangle is larger than the given rectangle
     */

    public boolean isLargerThan(Rectangle other){

        return area() > other.area();
    }
}
