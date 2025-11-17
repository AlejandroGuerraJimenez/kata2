package software.ulpgc.kata2.serializer;

import software.ulpgc.kata2.Model.Movie;

public interface MovieParser {
    Movie from(String movieString);
}
