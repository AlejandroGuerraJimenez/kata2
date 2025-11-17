package software.ulpgc.kata2;

import software.ulpgc.kata2.Model.Movie;
import software.ulpgc.kata2.io.RemoteMovieLoader;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        RemoteMovieLoader movieLoader = new RemoteMovieLoader();
        List<Movie> movies = movieLoader.loadAll();
        for (Movie movie : movies) {
            System.out.println(movie);
        }

    }
}
