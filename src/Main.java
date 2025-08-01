import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<String> cast = new ArrayList<>();
        cast.add("Ismail");
        cast.add("Farhad");
        cast.add("Naimo");
        ArrayList<String> tvCast = new ArrayList<>();
        tvCast.add("Chris Tucker");
        tvCast.add("Jackie chan");
        Movie movie = new Movie("Friday", "R", "Chan", cast, 2, "so funny", 300000 );
        System.out.println("Cast: " + movie.getCast());
        System.out.println("Description: " + movie.getDescription());
        TvShow tvshow = new TvShow("rush Hour", "R", "Chris Tucker", tvCast, 2, 10);
        System.out.println(tvshow.getEpisodes() + " Episodes");
        System.out.println(tvshow.getSeasons() + " Seasons");
    }
}