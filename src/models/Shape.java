package models;

import java.util.ArrayList;

public class Shape {
    private final ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        int n = points.size();
        if (n < 2) return 0;

        double perimeter = 0;
        for (int i = 0; i < n; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % n);
            perimeter += current.distance(next);
        }
        return perimeter;
    }

    public double getLongestSide() {
        int n = points.size();
        if (n < 2) return 0;

        double longest = 0;
        for (int i = 0; i < n; i++) {
            double side = points.get(i).distance(points.get((i + 1) % n));
            if (side > longest) longest = side;
        }
        return longest;
    }

    public double getAverageSide() {
        if (points.size() < 2) return 0;
        return calculatePerimeter() / points.size();
    }
}
