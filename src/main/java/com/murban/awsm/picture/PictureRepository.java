
package com.murban.awsm.picture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class PictureRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final RowMapper<Picture> rowMapper = (rs, rowNum) -> new Picture(rs.getInt("picture_id"),
            rs.getInt("owner_id"), rs.getString("description"));

    public boolean update(int id, String description, List<Integer> tags) {
        Object[] params = new Object[tags.size() * 2 + 3];
        int i;
        StringBuilder sb = new StringBuilder("""
                BEGIN;

                DELETE FROM tagging WHERE picture_id = ?;

                UPDATE pictures
                SET description = ?
                WHERE picture_id = ?;""");

        params[0] = id;
        params[1] = description;
        params[2] = id;

        i = 3;
        for (Integer tag : tags) {
            sb.append("INSERT INTO tagging(picture_id, tag_id) VALUES (?, ?);");
            params[i] = id;
            params[i + 1] = tag;
            i += 2;
        }

        sb.append("COMMIT;");

        try {
            jdbcTemplate.update(sb.toString(), params);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public List<Picture> searchByUser(int user_id) {
        return jdbcTemplate.query("SELECT * FROM pictures WHERE owner_id = ?",
                rowMapper, user_id);
    }

    public List<Picture> searchWithoutTags(int page, int pageSize, String filter, int sortById) {
        filter = "%" + filter + "%";
        StringBuilder sb = new StringBuilder("""
                SELECT * FROM pictures
                WHERE description ILIKE ?""");
        if (sortById > 0)
            sb.append(" ORDER BY picture_id");
        else if (sortById < 0)
            sb.append(" ORDER BY picture_id DESC");
        sb.append(" LIMIT ? OFFSET ?");

        return jdbcTemplate.query(sb.toString(), rowMapper, filter, pageSize, (page - 1) * pageSize);
    }

    // public List<Picture> searchWithTags(int page, int pageSize, String filter,
    // int sortById, List<String> tags) {


    
    // filter = "%" + filter + "%";
    // Object[] params = new Object[tags.size() + 4];
    // int i;
    // StringBuilder sb = new StringBuilder("""
    // SELECT DISTINCT(picture_id, owner_id, description) FROM pictures
    // INNER JOIN tagging ON picture_id = tagging.picture_id
    // INNER JOIN tags ON tagging.tag_id = tags.tag_id
    // WHERE description ILIKE ?""");
    // params[0] = filter;

    // sb.append(" AND tags.name IN (?");
    // i = 1;
    // for (String tag : tags) {
    // sb.append(", ?");
    // params[i++] = tag;
    // }
    // sb.append(" HAVING COUNT(DISTINCT(tags.tag_id)) = ?");

    // if (sortById > 0)
    // sb.append(" ORDER BY pictures.picture_id");
    // else if (sortById < 0)
    // sb.append(" ORDER BY pictures.picture_id DESC");

    // sb.append(" LIMIT ? OFFSET ?");
    // // nilai i pada saat ini = tags.size() + 1
    // // set params[tags.size() + 2] = tags.size()
    // params[i + 1] = i;
    // params[i + 2] = pageSize;
    // params[i + 3] = (page - 1) * pageSize;

    // return jdbcTemplate.query(sb.toString(), rowMapper, params);
    // }
    public List<Picture> searchWithTags(int page, int pageSize, String filter, int sortById, List<String> tags) {
        filter = "%" + filter + "%";
        Object[] params = new Object[tags.size() + 4];
        int i = 0;
        params[i++] = filter;

        StringBuilder sb = new StringBuilder("""
                SELECT pictures.picture_id, pictures.owner_id, pictures.description
                FROM pictures
                INNER JOIN tagging ON pictures.picture_id = tagging.picture_id
                INNER JOIN tags ON tagging.tag_id = tags.tag_id
                WHERE pictures.description ILIKE ?
                AND tags.name IN (""");

        for (int t = 0; t < tags.size(); t++) {
            if (t > 0)
                sb.append(", ");
            sb.append("?");
            params[i++] = tags.get(t);
        }

        sb.append(") GROUP BY pictures.picture_id, pictures.owner_id, pictures.description");
        sb.append(" HAVING COUNT(DISTINCT tags.tag_id) = ?");

        if (sortById > 0)
            sb.append(" ORDER BY pictures.picture_id");
        else if (sortById < 0)
            sb.append(" ORDER BY pictures.picture_id DESC");

        sb.append(" LIMIT ? OFFSET ?");
        params[i++] = tags.size();
        params[i++] = pageSize;
        params[i] = (page - 1) * pageSize;

        return jdbcTemplate.query(sb.toString(), rowMapper, params);
    }

    public boolean deletePicture(int id) {
        try {
            jdbcTemplate.update("""
                    BEGIN;

                    DELETE FROM tagging WHERE picture_id = ?;

                    DELETE FROM pictures WHERE picture_id = ?;

                    COMMIT;""", id, id);
        } catch (Exception e) {
            return false;
        }
        return true;
    }
}