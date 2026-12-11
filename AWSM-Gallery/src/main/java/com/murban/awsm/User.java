package com.murban.awsm;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User
{
    private int user_id;
    private String username;
    private String email;
    private String fullname;
    private String password_hash;
    private Role role;
}