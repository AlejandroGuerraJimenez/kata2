package software.ulpgc.kata2.io;

import software.ulpgc.kata2.Model.Movie;

import java.util.List;

public interface MovieLoader {
    List<Movie> loadAll();
}
