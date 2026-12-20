import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/source.txt");
        if (!file.isFile()) {
            file = new File("ShapeProject/src/source.txt");
        }
        if (!file.isFile()) {
            file = new File("source.txt");
        }
        Shape shape = new Shape();

        try (Scanner sc = new Scanner(file)) {
            sc.useLocale(Locale.US);
            sc.useDelimiter("[,\\s]+");
            while (sc.hasNextDouble()) {
                double x = sc.nextDouble();
                if (!sc.hasNextDouble()) {
                    throw new IllegalArgumentException("Missing y coordinate");
                }
                double y = sc.nextDouble();
                Point point = new Point(x, y);
                shape.addPoint(point);
            }
            if (sc.hasNext()) {
                throw new IllegalArgumentException("Invalid coordinate");
            }
        }

        System.out.printf(Locale.US, "Perimeter: %.2f%n", shape.calculatePerimeter());
        System.out.printf(Locale.US, "Longest side: %.2f%n", shape.getLongestSide());
        System.out.printf(Locale.US, "Average side: %.2f%n", shape.getAverageSide());
    }
}
