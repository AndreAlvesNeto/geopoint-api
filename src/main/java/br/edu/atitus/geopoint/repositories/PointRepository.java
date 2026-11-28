package br.edu.atitus.geopoint.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.atitus.geopoint.entities.Point;

@Repository
public class PointRepository {

    private final JdbcTemplate jdbcTemplate;

    public PointRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Transforma cada linha do banco em um objeto Point
    private RowMapper<Point> mapper = (rs, rowNum) -> {
        Point point = new Point();
        point.setId(UUID.fromString(rs.getString("id")));
        point.setName(rs.getString("name"));
        point.setDescription(rs.getString("description"));
        point.setLatitude(rs.getBigDecimal("latitude"));
        point.setLongitude(rs.getBigDecimal("longitude"));
        return point;
    };

    public void save(Point point) {
        String sql = "INSERT INTO points (id, name, description, latitude, longitude) "
                + "VALUES (?::uuid, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, point.getId().toString(), point.getName(),
                point.getDescription(), point.getLatitude(), point.getLongitude());
    }

    public List<Point> findAll() {
        String sql = "SELECT * FROM points ORDER BY name";
        return jdbcTemplate.query(sql, mapper);
    }

    public Point findById(UUID id) {
        String sql = "SELECT * FROM points WHERE id = ?::uuid";
        List<Point> lista = jdbcTemplate.query(sql, mapper, id.toString());
        if (lista.isEmpty()) {
            return null;
        }
        return lista.get(0);
    }

    public boolean existsByName(String name) {
        String sql = "SELECT COUNT(*) FROM points WHERE name = ?";
        Integer total = jdbcTemplate.queryForObject(sql, Integer.class, name);
        return total != null && total > 0;
    }

    // Usado no PUT: procura o nome em OUTROS pontos, sem contar o próprio
    public boolean existsByNameAndIdNot(String name, UUID id) {
        String sql = "SELECT COUNT(*) FROM points WHERE name = ? AND id <> ?::uuid";
        Integer total = jdbcTemplate.queryForObject(sql, Integer.class, name, id.toString());
        return total != null && total > 0;
    }

    public void update(Point point) {
        String sql = "UPDATE points SET name = ?, description = ?, latitude = ?, longitude = ? "
                + "WHERE id = ?::uuid";
        jdbcTemplate.update(sql, point.getName(), point.getDescription(),
                point.getLatitude(), point.getLongitude(), point.getId().toString());
    }

    public void deleteById(UUID id) {
        String sql = "DELETE FROM points WHERE id = ?::uuid";
        jdbcTemplate.update(sql, id.toString());
    }
}
