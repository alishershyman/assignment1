package models;

import java.util.ArrayList;
import java.util.List;

public class Shape {

    private List<Point> points = new ArrayList<>();


    public void addPoint(Point point) {
        points.add(point);
    }


    public double calculatePerimeter() {
        double result = 0;
        int i = 0;
        while(i < points.size()) {
            Point current = points.get(i);
            Point next_point = points.get((i + 1) % points.size());
            result += current.distance(next_point);
            i += 1;
        }
        return result;
    }


    public double getAverageSide() {
        double result = calculatePerimeter() / points.size();
        return result;
    }


    public double getLongestSide() {
        double longest_side = 0;
        int i = 0;
        while(i < points.size()) {
            Point current = points.get(i);
            Point next_point = points.get((i + 1) % points.size());
            double side = current.distance(next_point);
            if (longest_side < side) {
                longest_side = side;
            }
            i += 1;
        }
        return longest_side;
    }
}
