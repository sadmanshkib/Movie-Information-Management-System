package com.movieapp.daoimpl;

import com.movieapp.dao.MovieDao;
import com.movieapp.util.DbTool;
import com.movieapp.vo.Actor;
import com.movieapp.vo.Genre;
import com.movieapp.vo.Movie;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDaoImpl implements MovieDao {

    // -------- INSERT --------
    @Override
    public int insertMovie(Movie movie, List<Integer> actorIds, List<Integer> genreIds) {
        int result = 0;
        String sql = "INSERT INTO movie (title, release_year, rating, poster_url, description, director_id, username) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbTool.getConnection()) {
            // check duplicate by title (case-insensitive), year and username
            if (movieExists(conn, movie.getTitle(), movie.getReleaseYear(), movie.getUsername())) {
                return -1; // indicate duplicate
            }
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, movie.getTitle());
                ps.setInt(2, movie.getReleaseYear());
                ps.setBigDecimal(3, movie.getRating());
                ps.setString(4, movie.getPosterUrl());
                ps.setString(5, movie.getDescription());
                ps.setInt(6, movie.getDirectorId());
                ps.setString(7, movie.getUsername());
                result = ps.executeUpdate();

                // get generated movie_id
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int movieId = rs.getInt(1);
                        // insert actors
                        insertActors(conn, movieId, actorIds);
                        // insert genres
                        insertGenres(conn, movieId, genreIds);
                    }
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return result;
    }

    private boolean movieExists(Connection conn, String title, int year, String username) throws SQLException {
        String sql = "SELECT movie_id FROM movie WHERE LOWER(TRIM(title)) = ? AND release_year = ? AND username = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title == null ? "" : title.trim().toLowerCase());
            ps.setInt(2, year);
            ps.setString(3, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private void insertActors(Connection conn, int movieId, List<Integer> actorIds) throws SQLException {
        String sql = "INSERT INTO movie_actor (movie_id, actor_id) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int id : actorIds) {
                ps.setInt(1, movieId);
                ps.setInt(2, id);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private void insertGenres(Connection conn, int movieId, List<Integer> genreIds) throws SQLException {
        String sql = "INSERT INTO movie_genre (movie_id, genre_id) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int id : genreIds) {
                ps.setInt(1, movieId);
                ps.setInt(2, id);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    // -------- UPDATE --------
    @Override
    public int updateMovie(Movie movie, List<Integer> actorIds, List<Integer> genreIds) {
        int result = 0;
        String sql = "UPDATE movie SET title=?, release_year=?, rating=?, poster_url=?, description=?, director_id=? WHERE movie_id=?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, movie.getTitle());
            ps.setInt(2, movie.getReleaseYear());
            ps.setBigDecimal(3, movie.getRating());
            ps.setString(4, movie.getPosterUrl());
            ps.setString(5, movie.getDescription());
            ps.setInt(6, movie.getDirectorId());
            ps.setInt(7, movie.getMovieId());
            result = ps.executeUpdate();

            // delete old actors/genres and insert new ones
            deleteActors(conn, movie.getMovieId());
            deleteGenres(conn, movie.getMovieId());
            insertActors(conn, movie.getMovieId(), actorIds);
            insertGenres(conn, movie.getMovieId(), genreIds);
        } catch (SQLException e) { e.printStackTrace(); }
        return result;
    }

    private void deleteActors(Connection conn, int movieId) throws SQLException {
        String sql = "DELETE FROM movie_actor WHERE movie_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            ps.executeUpdate();
        }
    }
    private void deleteGenres(Connection conn, int movieId) throws SQLException {
        String sql = "DELETE FROM movie_genre WHERE movie_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            ps.executeUpdate();
        }
    }

    // -------- DELETE --------
    @Override
    public int deleteMovie(int movieId) {
        String sql = "DELETE FROM movie WHERE movie_id=?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            return ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public int deleteAllMoviesForUser(String username) {
        int totalDeleted = 0;
        String sqlGetMovies = "SELECT movie_id FROM movie WHERE username=?";
        String sqlDeleteMovie = "DELETE FROM movie WHERE username=?";
        
        try (Connection conn = DbTool.getConnection();
             PreparedStatement psGet = conn.prepareStatement(sqlGetMovies)) {
            psGet.setString(1, username);
            try (ResultSet rs = psGet.executeQuery()) {
                while (rs.next()) {
                    int movieId = rs.getInt("movie_id");
                    deleteActors(conn, movieId);
                    deleteGenres(conn, movieId);
                }
            }
            
            try (PreparedStatement psDelete = conn.prepareStatement(sqlDeleteMovie)) {
                psDelete.setString(1, username);
                totalDeleted = psDelete.executeUpdate();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return totalDeleted;
    }

    // -------- QUERY BY ID (with actors and genres) --------
    @Override
    public Movie queryByMovieId(int movieId) {
        Movie movie = null;
        String sql = "SELECT m.*, d.name as director_name FROM movie m "
                + "LEFT JOIN director d ON m.director_id = d.director_id "
                + "WHERE m.movie_id=?";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    movie = mapMovie(rs);
                    movie.setActors(getActorsForMovie(conn, movieId));
                    movie.setGenres(getGenresForMovie(conn, movieId));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return movie;
    }

    // -------- QUERY ALL (for a specific user) --------
    @Override
    public List<Movie> queryAllMovies(String username) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT m.*, d.name as director_name FROM movie m "
                + "LEFT JOIN director d ON m.director_id = d.director_id "
                + "WHERE m.username=? ORDER BY m.title";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                java.util.Set<String> seenKeys = new java.util.HashSet<>();
                while (rs.next()) {
                    Movie m = mapMovie(rs);
                    String key = (m.getTitle() == null ? "" : m.getTitle().trim().toLowerCase()) + "|" + m.getReleaseYear();
                    if (seenKeys.contains(key)) continue; // skip duplicate movies by title+year
                    seenKeys.add(key);
                    m.setActors(getActorsForMovie(conn, m.getMovieId()));
                    m.setGenres(getGenresForMovie(conn, m.getMovieId()));
                    list.add(m);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Movie> queryAllMoviesGlobal() {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT m.*, d.name as director_name FROM movie m "
                + "LEFT JOIN director d ON m.director_id = d.director_id ORDER BY m.title";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            java.util.Set<String> seenKeys = new java.util.HashSet<>();
            while (rs.next()) {
                Movie m = mapMovie(rs);
                String key = (m.getTitle() == null ? "" : m.getTitle().trim().toLowerCase()) + "|" + m.getReleaseYear();
                if (seenKeys.contains(key)) continue; // skip duplicate movies by title+year
                seenKeys.add(key);
                m.setActors(getActorsForMovie(conn, m.getMovieId()));
                m.setGenres(getGenresForMovie(conn, m.getMovieId()));
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // -------- SEARCH BY TITLE (for a specific user) --------
    @Override
    public List<Movie> searchMoviesByTitle(String keyword, String username) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT m.*, d.name as director_name FROM movie m "
                + "LEFT JOIN director d ON m.director_id = d.director_id "
                + "WHERE m.username=? AND LOWER(m.title) LIKE ? ORDER BY m.title";
        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, "%" + keyword.toLowerCase() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                java.util.Set<String> seenKeys = new java.util.HashSet<>();
                while (rs.next()) {
                    Movie m = mapMovie(rs);
                    String key = (m.getTitle() == null ? "" : m.getTitle().trim().toLowerCase()) + "|" + m.getReleaseYear();
                    if (seenKeys.contains(key)) continue; // skip duplicate movies by title+year
                    seenKeys.add(key);
                    m.setActors(getActorsForMovie(conn, m.getMovieId()));
                    m.setGenres(getGenresForMovie(conn, m.getMovieId()));
                    list.add(m);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Movie> advancedSearch(String title, Integer directorId, Integer actorId, Integer genreId,
                                      Integer yearFrom, Integer yearTo, Double ratingFrom, Double ratingTo, String username) {
        List<Movie> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT m.*, d.name as director_name FROM movie m ");
        sql.append("LEFT JOIN director d ON m.director_id = d.director_id ");
        sql.append("LEFT JOIN movie_actor ma ON m.movie_id = ma.movie_id ");
        sql.append("LEFT JOIN actor a ON ma.actor_id = a.actor_id ");
        sql.append("LEFT JOIN movie_genre mg ON m.movie_id = mg.movie_id ");
        sql.append("LEFT JOIN genre g ON mg.genre_id = g.genre_id ");
        sql.append("WHERE m.username = ? ");

        List<Object> params = new ArrayList<>();
        params.add(username);

        if (title != null && !title.trim().isEmpty()) {
            sql.append("AND LOWER(m.title) LIKE ? ");
            params.add("%" + title.toLowerCase() + "%");
        }
        if (directorId != null && directorId > 0) {
            sql.append("AND m.director_id = ? ");
            params.add(directorId);
        }
        if (actorId != null && actorId > 0) {
            sql.append("AND a.actor_id = ? ");
            params.add(actorId);
        }
        if (genreId != null && genreId > 0) {
            sql.append("AND g.genre_id = ? ");
            params.add(genreId);
        }
        if (yearFrom != null) {
            sql.append("AND m.release_year >= ? ");
            params.add(yearFrom);
        }
        if (yearTo != null) {
            sql.append("AND m.release_year <= ? ");
            params.add(yearTo);
        }
        if (ratingFrom != null) {
            sql.append("AND m.rating >= ? ");
            params.add(ratingFrom);
        }
        if (ratingTo != null) {
            sql.append("AND m.rating <= ? ");
            params.add(ratingTo);
        }

        sql.append("GROUP BY m.movie_id, d.name "); // to avoid duplicates from joins
        sql.append("ORDER BY m.title");

        try (Connection conn = DbTool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            int idx = 1;
            for (Object param : params) {
                if (param instanceof String) {
                    ps.setString(idx, (String) param);
                } else if (param instanceof Integer) {
                    ps.setInt(idx, (Integer) param);
                } else if (param instanceof Double) {
                    ps.setDouble(idx, (Double) param);
                }
                idx++;
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Movie m = mapMovie(rs);
                    // fetch actors and genres for each movie (optional, but can be lazy-loaded)
                    m.setActors(getActorsForMovie(conn, m.getMovieId()));
                    m.setGenres(getGenresForMovie(conn, m.getMovieId()));
                    list.add(m);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // ---------- Helper methods ----------
    private Movie mapMovie(ResultSet rs) throws SQLException {
        Movie m = new Movie();
        m.setMovieId(rs.getInt("movie_id"));
        m.setTitle(rs.getString("title"));
        m.setReleaseYear(rs.getInt("release_year"));
        m.setRating(rs.getBigDecimal("rating"));
        m.setPosterUrl(rs.getString("poster_url"));
        m.setDescription(rs.getString("description"));
        m.setDirectorId(rs.getInt("director_id"));
        m.setUsername(rs.getString("username"));
        m.setDirectorName(rs.getString("director_name"));
        return m;
    }

    private List<Actor> getActorsForMovie(Connection conn, int movieId) throws SQLException {
        List<Actor> actors = new ArrayList<>();
        String sql = "SELECT a.* FROM actor a "
                + "JOIN movie_actor ma ON a.actor_id = ma.actor_id "
                + "WHERE ma.movie_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            try (ResultSet rs = ps.executeQuery()) {
                java.util.Set<Integer> seenActors = new java.util.HashSet<>();
                while (rs.next()) {
                    int actorId = rs.getInt("actor_id");
                    if (seenActors.contains(actorId)) continue; // skip duplicates
                    seenActors.add(actorId);
                    Actor a = new Actor();
                    a.setActorId(actorId);
                    a.setName(rs.getString("name"));
                    actors.add(a);
                }
            }
        }
        return actors;
    }

    private List<Genre> getGenresForMovie(Connection conn, int movieId) throws SQLException {
        List<Genre> genres = new ArrayList<>();
        String sql = "SELECT g.* FROM genre g "
                + "JOIN movie_genre mg ON g.genre_id = mg.genre_id "
                + "WHERE mg.movie_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            try (ResultSet rs = ps.executeQuery()) {
                java.util.Set<Integer> seenGenres = new java.util.HashSet<>();
                while (rs.next()) {
                    int genreId = rs.getInt("genre_id");
                    if (seenGenres.contains(genreId)) continue; // skip duplicates
                    seenGenres.add(genreId);
                    Genre g = new Genre();
                    g.setGenreId(genreId);
                    g.setName(rs.getString("name"));
                    genres.add(g);
                }
            }
        }
        return genres;
    }
}
