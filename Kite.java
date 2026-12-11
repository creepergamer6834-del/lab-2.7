public class Kite extends Polygon {
    private double diagonal1;
    private double diagonal2;

    public Kite(int diagonal1, int diagonal2) {
        super(4);
        this.diagonal1 = diagonal1;
        this.diagonal2 = diagonal2;
    }

    public Kite() {
        super(4);
        this.diagonal1 = 4;
        this.diagonal2 = 2;
    }

    public double getArea() {
        return diagonal1 * diagonal2 / 2.0;
    }

    public String toString() {
        return super.toString() + " This shape is a kite with diagonals "
                + diagonal1 + " and " + diagonal2 + ", and area " + getArea() + ".";
    }
}