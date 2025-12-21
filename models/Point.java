package models;

public class Point {
    private double x;
    private double y;


    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }



    public double distance(Point dest) {
        double x_dist = dest.getX() - x;
        double y_dist = dest.getY() - y;
        return Math.sqrt((x_dist * x_dist) + (y_dist * y_dist));
    }


    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}
