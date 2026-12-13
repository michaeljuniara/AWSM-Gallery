package com.murban.awsm.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class UserRepository
{
    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final String sortCols[] = {"user_id", "username", "fullname"};
    private static final RowMapper<User> rowMapper = (rs, rowNum) ->
        new User(
            rs.getInt("user_id"),
            rs.getString("username"),
            rs.getString("fullname"),
            Role.valueOf(rs.getString("role"))
        );
    private static final RowMapper<UserInfo> userInfoMapper = (rs, rowNum) ->
        new UserInfo(
            rs.getInt("user_id"),
            rs.getString("username"),
            rs.getString("email"),
            rs.getString("fullname"),
            rs.getString("password_hash"),
            Role.valueOf(rs.getString("role"))
        );

    public boolean addUser(String username, String email, String fullname, String password_hash, String role)
    {
        try {
            jdbcTemplate.update("""
                INSERT INTO users(username, email, fullname, password_hash, role)
                VALUES(?, ?, ?, ?, ?)
            """);
        } catch(Exception e) {return false;}
        return true;
    }

    public UserInfo getUserInfo(String email)
    {
        UserInfo res = null;
        
        try {
            res = jdbcTemplate.queryForObject(
                "SELECT * FROM users WHERE email = ?",
                userInfoMapper, email
            );
        } catch(Exception e) {res = null;}
        
        return res;
    }

    public User find(int id)
    {
        User res = null;
        
        try {
            res = jdbcTemplate.queryForObject(
                "SELECT user_id, username, fullname, role FROM users WHERE user_id = ?",
                rowMapper, id
            );
        } catch(Exception e) {res = null;}
        
        return res;
    }

    public List<User> search(int page, int pageSize, String filter, int sortBy, boolean asc)
    {
        filter = "%" + filter + "%";
        StringBuilder sb = new StringBuilder(
            "SELECT user_id, username, fullname, role FROM users WHERE username ILIKE ? OR fullname ILIKE ?"
        );

        if (sortBy >= 0) sb.append(" ORDER BY " + sortCols[sortBy] + (!asc ? " DESC" : ""));
        
        sb.append(" LIMIT ? OFFSET ?");

        return jdbcTemplate.query(sb.toString(), rowMapper, filter, filter, pageSize, (page - 1) * pageSize);
    }

    public int validRecords(String filter)
    {
        filter = "%" + filter + "%";
        Integer res;
        try {
            res = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users WHERE username ILIKE ? OR fullname ILIKE ?",
                Integer.class, filter
            );
        } catch(Exception e) {res = 0;}

        return res;
    }

    public boolean deleteUser(int id)
    {
        try
        {
            jdbcTemplate.update("""
                BEGIN;

                DELETE FROM taggings
                WHERE picture_id IN (
                    SELECT picture_id
                    FROM pictures
                    WHERE owner_id = ?
                );

                DELETE FROM pictures
                WHERE owner_id = ?;

                DELETE FROM users
                WHERE user_id = ?;

                COMMIT;""", id, id, id
            );
        } catch(Exception e) {return false;}
        return true;
    }
}