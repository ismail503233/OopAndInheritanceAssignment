import java.util.ArrayList;
public class Movie extends Media {
    private int length;
    private String description;
    private double grossing;
    // This constructor is whats needed to create an instance(object) of this class in the main() method.
    public Movie(String title, String rating, String director, ArrayList<String> cast, int length, String description, double grossing) {
        super(title, rating, director, cast);
        this.length = length;
        this.description = description;
        this.grossing = grossing;
    }
    public int getLength() {
        return length;
    }
    public void setLength(int length) {
        this.length = length;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public double getGrossing() {
        return grossing;
    }
    public void setGrossing(double grossing) {
        this.grossing = grossing;
    }
    @Override
    public void play() {
        System.out.println("Playing movie, " + this.getTitle() );
    }
}