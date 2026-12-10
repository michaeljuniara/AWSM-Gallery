package com.murban.awsm.user;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User
{
    private int userID;
    private String username;
    private String fullname;
    private Role role;
}