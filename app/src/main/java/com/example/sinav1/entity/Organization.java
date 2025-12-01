package com.example.sinav1.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "organizations")
public class Organization {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "org_name")
    public String name;

    @ColumnInfo(name = "description")
    public String description;

    @ColumnInfo(name = "unit_name")
    public String unit;

    public Organization(String name, String description, String unit) {
        this.name = name;
        this.description = description;
        this.unit = unit;
    }

    public Organization() {}
}