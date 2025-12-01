package com.example.sinav1.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.sinav1.entity.Organization;

import java.util.List;

@Dao
public interface OrganizationDao {
    @Insert
    void insertOrg(Organization org);

    @Update
    void updateOrg(Organization org);

    @Delete
    void deleteOrg(Organization org);
    @Query("SELECT * FROM organizations ORDER BY id DESC") // En son eklenen en üste gelsin
    List<Organization> getAllOrgs();
}
