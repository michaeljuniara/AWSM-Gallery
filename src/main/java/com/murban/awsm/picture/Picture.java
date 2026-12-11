package com.murban.awsm.picture;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Picture
{
    private int pictureID;
    private int ownerID;
    private String description;
}