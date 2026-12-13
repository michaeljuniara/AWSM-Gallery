package com.murban.awsm.tag;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class TagRepository
{
    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final String sortCols[] = {"tag_id", "name"};
    private static final RowMapper<Tag> rowMapper = (rs, rowNum) ->
        new Tag(rs.getInt("tag_id"), rs.getString("name"));

    private static final RowMapper<NOfPicsOfTagData> NPODRowMapper = (rs, rowNum) ->
        new NOfPicsOfTagData(rs.getString("name"), rs.getInt("pic_count"));

    public List<Tag> findAll(){
        return jdbcTemplate.query("SELECT * FROM tags ORDER BY name", rowMapper);
    }

    public boolean addTag(String tag)
    {
        try {jdbcTemplate.update("INSERT INTO tags(name) VALUES(?)", tag);}
        catch (Exception e) {return false;}
        return true;
    }

    public boolean deleteTag(int id)
    {
        try {jdbcTemplate.update("DELETE FROM tags WHERE tag_id = ?", id);}
        catch (Exception e) {return false;}
        return true;
    }

    public List<Tag> searchByPicture(int picture_id){
        return jdbcTemplate.query(
            "SELECT * FROM tags WHERE tag_id IN (SELECT tag_id FROM tagging WHERE picture_id = ?)",
            rowMapper, picture_id
        );
    }

    public List<Tag> search(int page, int pageSize, String filter, int sortBy, boolean asc)
    {
        filter = "%" + filter + "%";
        StringBuilder sb = new StringBuilder("SELECT * FROM tags WHERE name ILIKE ?");

        if (sortBy >= 0) sb.append(" ORDER BY " + sortCols[sortBy] + (!asc ? " DESC" : ""));

        sb.append(" LIMIT ? OFFSET ?");

        return jdbcTemplate.query(sb.toString(), rowMapper, filter, pageSize, (page - 1) * pageSize);
    }

    public int validRecords(String filter)
    {
        filter = "%" + filter + "%";
        Integer res;
        try {
            res = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM tags WHERE name ILIKE ?",
                Integer.class, filter
            );
        } catch(Exception e) {res = 0;}

        return res;
    }
    public List<NOfPicsOfTagData> nOfPicsOfAllTags()
    {
        return jdbcTemplate.query("""
            SELECT name, COUNT(*) AS pic_count
            FROM tagging JOIN tags ON tagging.tag_id = tags.tag_id
            GROUP BY tags.name""", NPODRowMapper
        );
    }
}