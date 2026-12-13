package com.murban.awsm.picture;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class PictureRepository
{
    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final RowMapper<Picture> rowMapper = (rs, rowNum) ->
        new Picture(rs.getInt("picture_id"), rs.getInt("owner_id"), rs.getString("description"));

    public Picture findById(int id)
    {
        try {
            return jdbcTemplate.queryForObject(
                "SELECT * FROM pictures WHERE picture_id = ?",
                rowMapper, id
            );
        } catch(Exception e) {return null;}
    }

    public int uploadPicture(int ownerId, String description, List<Integer> tags)
    {
        try {
            jdbcTemplate.update(
                "INSERT INTO pictures (owner_id, description) VALUES (?, ?)",
                ownerId, description
            );

            int pictureId = jdbcTemplate.query(
                "SELECT * FROM pictures ORDER BY picture_id DESC LIMIT 1",
                rowMapper
            ).get(0).getPictureID();

            if (tags != null) {
                for (Integer tagId : tags) {
                    jdbcTemplate.update(
                        "INSERT INTO tagging (picture_id, tag_id) VALUES (?, ?)",
                        pictureId, tagId
                    );
                }
            }
            return pictureId;
        } catch(Exception e) {
            System.err.println(e.getMessage());
            return -1;
        }
    }

    public boolean update(int id, String description, List<Integer> tags)
    {
        int tagCount = (tags == null) ? 0 : tags.size();
        Object[] params = new Object[tagCount * 2 + 3];
        StringBuilder sb = new StringBuilder("""
            BEGIN;

            DELETE FROM tagging WHERE picture_id = ?;

            UPDATE pictures
            SET description = ?
            WHERE picture_id = ?;""");

        params[0] = id;
        params[1] = description;
        params[2] = id;

        int i = 3;
        if (tags != null) {
            for (Integer tag : tags) {
                sb.append("INSERT INTO tagging(picture_id, tag_id) VALUES (?, ?);");
                params[i] = id;
                params[i + 1] = tag;
                i += 2;
            }
        }

        sb.append("COMMIT;");

        try {jdbcTemplate.update(sb.toString(), params);}
        catch(Exception e) {return false;}
        return true;
    }

    public List<Picture> searchByUser(int user_id)
    {
        return jdbcTemplate.query(
            "SELECT * FROM pictures WHERE owner_id = ?",
            rowMapper, user_id
        );
    }

    public List<Picture> searchWithoutTags(int page, int pageSize, String filter, int sortById)
    {
        filter = "%" + filter + "%";
        StringBuilder sb = new StringBuilder("""
            SELECT * FROM pictures
            WHERE description ILIKE ?""");
        if (sortById > 0) sb.append(" ORDER BY picture_id");
        else if (sortById < 0) sb.append(" ORDER BY picture_id DESC");
        sb.append(" LIMIT ? OFFSET ?");

        return jdbcTemplate.query(sb.toString(), rowMapper, filter, pageSize, (page - 1) * pageSize);
    }

    public List<Picture> searchWithTags(int page, int pageSize, String filter, int sortById, List<String> tags)
    {
        filter = "%" + filter + "%";
        Object[] params = new Object[tags.size() + 3];
        int i = 0;
        params[i++] = filter;

        StringBuilder sb = new StringBuilder("""
            SELECT DISTINCT pictures.picture_id, pictures.owner_id, pictures.description
            FROM pictures
            INNER JOIN tagging ON pictures.picture_id = tagging.picture_id
            INNER JOIN tags ON tagging.tag_id = tags.tag_id
            WHERE pictures.description ILIKE ?
            AND tags.name IN (""");

        for (int t = 0; t < tags.size(); t++) {
            if (t > 0) sb.append(", ");
            sb.append("?");
            params[i++] = tags.get(t);
        }

        sb.append(")");

        if (sortById > 0) sb.append(" ORDER BY pictures.picture_id");
        else if (sortById < 0) sb.append(" ORDER BY pictures.picture_id DESC");

        sb.append(" LIMIT ? OFFSET ?");
        params[i++] = pageSize;
        params[i] = (page - 1) * pageSize;

        return jdbcTemplate.query(sb.toString(), rowMapper, params);
    }

    public int validRecordsWithoutTags(String filter)
    {
        filter = "%" + filter + "%";
        Integer res;
        try {
            res = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM pictures WHERE description ILIKE ?",
                Integer.class, filter
            );
        } catch(Exception e) {res = 0;}

        return res;
    }

    public int validRecordsWithTags(String filter, List<String> tags)
    {
        filter = "%" + filter + "%";

        StringBuilder sb = new StringBuilder("""
            SELECT COUNT(*) FROM pictures
            INNER JOIN tagging ON pictures.picture_id = tagging.picture_id
            INNER JOIN tags ON tagging.tag_id = tags.tag_id
            WHERE pictures.description ILIKE ?
            AND tags.name IN ("""
        );
        int i = 1;
        Object[] params = new Object[tags.size() + 1];
        params[0] = filter;
        for (String s : tags)
        {
            sb.append(", " + s);
            params[i++] = s;
        }
        sb.append(")");

        Integer res;
        try {
            res = jdbcTemplate.queryForObject(
                sb.toString(), Integer.class, filter
            );
        } catch(Exception e) {res = 0;}

        return res;
    }

    public boolean deletePicture(int id)
    {
        try {
            jdbcTemplate.update("""
                BEGIN;

                DELETE FROM tagging WHERE picture_id = ?;

                DELETE FROM pictures WHERE picture_id = ?;

                COMMIT;""", id, id);
        } catch(Exception e) {return false;}
        return true;
    }
}