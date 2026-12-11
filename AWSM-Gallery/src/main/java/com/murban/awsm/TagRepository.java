package com.murban.awsm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class TagRepository
{
    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final String sortCols[] = {"tag_id", "name"};
    private static final RowMapper<Tag> rowMapper = (rs, rowNum) ->
        new Tag(rs.getInt("tag_id"), rs.getString("name"));

    public boolean addTag(String tag)
    {
        try {jdbcTemplate.update("INSERT INTO tags(name) VALUES(?)", tag);}
        catch (Exception e) {return false;}
        return true;
    }

    public List<Tag> searchByPicture(int picture_id)
    {
        return jdbcTemplate.query(
            "SELECT * FROM tags WHERE tag_id IN (SELECT tag_id FROM taggings WHERE picture_id = ?)",
            rowMapper, picture_id
        );
    }

    public List<Tag> findTags(int page, int pageSize, String filter, int sortBy, boolean asc)
    {
        filter = "%" + filter + "%";
        StringBuilder sb = new StringBuilder("SELECT * FROM tags WHERE name ILIKE ?");

        if (sortBy >= 0) sb.append(" ORDER BY " + sortCols[sortBy] + (!asc ? " DESC" : ""));

        sb.append(" LIMIT ? OFFSET ?");

        return jdbcTemplate.query(sb.toString(), rowMapper, filter, pageSize, (page - 1) * pageSize);
    }
}