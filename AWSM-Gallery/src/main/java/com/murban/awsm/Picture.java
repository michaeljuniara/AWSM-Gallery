package com.murban.awsm;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Picture
{
    private int picture_id;
    private int owner_id;
    private String description;
}