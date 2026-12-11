public class ShapeTools {
    public double totalArea(Polygon[] shapes) {
        double total = 0.0;
        for (Polygon shape : shapes) {
            total += shape.getArea();
        }
        return total;
    }

    public Polygon largest(Polygon[] shapes) {
        Polygon maxShape = shapes[0];
        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i].getArea() > maxShape.getArea()) {
                maxShape = shapes[i];
            }
        }
        return maxShape;
    }

    public String describeAll(Polygon[] shapes) {
        String result = "";
        for (Polygon shape : shapes) {
            result += shape.toString() + "\n";
        }
        return result;
    }

    public void scaleAll(Scalable[] items, double factor) {
        for (Scalable item : items) {
            item.scale(factor);
        }
    }

    public void scaleScalableShapes(Polygon[] shapes, double factor) {
        for (Polygon shape : shapes) {
            if (shape instanceof Scalable) {
                ((Scalable) shape).scale(factor);
            }
        }
    }

    public int countLargerThan(Polygon[] shapes, double area) {
        int count = 0;
        for (Polygon shape : shapes) {
            if (shape.getArea() > area) {
                count++;
            }
        }
        return count;
    }
}