package algorithm;

public class Position {
    private double x;
    private double y;

    public Position(double x, double y){
        this.x = x;
        this.y = y;
    }

    public Position(){
        this(0, 0);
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

    public Position add(Position other) {
        return new Position(x + other.getX(), y + other.getY());
    }

    public Position subtract(Position otherPosition){
        return new Position(x - otherPosition.getX(), y - otherPosition.getY());
    }

    public Position divide(Position other) {
        if (other.getX() == 0 || other.getY() == 0) {
            throw new ArithmeticException("Division par zéro dans Position.divide()");
        }
        return new Position(x / other.getX(), y / other.getY());
    }

    public void setY(double y) {
        this.y = y;
    }

    public double magnitude(){
        return Math.sqrt(x*x + y*y);
    }

    public Position multiply(Position other) {
        return new Position(x * other.getX(), y * other.getY());
    }


    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
}
