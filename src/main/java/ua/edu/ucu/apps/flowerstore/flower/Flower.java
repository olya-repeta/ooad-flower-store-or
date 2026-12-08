package ua.edu.ucu.apps.flowerstore.flower;

/**
 * A single flower: sepal length, colour, price and type.
 */
public class Flower {
    private double sepalLength;
    private FlowerColor color;
    private double price;
    private final FlowerType flowerType;

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        if (flowerType == null) {
            throw new IllegalArgumentException("Flower type must not be null");
        }
        this.flowerType = flowerType;
    }

    /** Copy constructor. */
    public Flower(Flower other) {
        if (other == null) {
            throw new IllegalArgumentException("Flower must not be null");
        }
        this.sepalLength = other.sepalLength;
        this.color = other.color;
        this.price = other.price;
        this.flowerType = other.flowerType;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0) {
            throw new IllegalArgumentException("Sepal length must be non-negative");
        }
        this.sepalLength = sepalLength;
    }

    public String getColor() {
        return color == null ? null : color.toString();
    }

    public void setColor(FlowerColor color) {
        if (color == null) {
            throw new IllegalArgumentException("Color must not be null");
        }
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must be non-negative");
        }
        this.price = price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }
}
