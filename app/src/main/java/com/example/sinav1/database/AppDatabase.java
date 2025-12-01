package com.example.sinav1.database;


import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.sinav1.dao.OrganizationDao;
import com.example.sinav1.entity.Organization;

@Database(entities = {Organization.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract OrganizationDao organizationDao();

    private static AppDatabase INSTANCE;

    public static AppDatabase getDbInstance(Context context) {
        if(INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "ORG_DB")
                    .allowMainThreadQueries() // Sınav için pratik, ana thread'de çalıştır.
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return INSTANCE;
    }
}
