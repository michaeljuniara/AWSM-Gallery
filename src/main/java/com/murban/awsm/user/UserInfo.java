package com.murban.awsm.user;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserInfo
{
    private int userID;
    private String username;
    private String email;
    private String fullname;
    private String passwordHash;
    private Role role;
}