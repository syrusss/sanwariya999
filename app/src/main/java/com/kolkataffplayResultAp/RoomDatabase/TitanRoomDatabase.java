package com.kolkataffplayResultAp.RoomDatabase;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

@Database(entities = {ProfileDetailListTable.class,MarketDetailsListTable.class},version = 1,exportSchema = false)
@TypeConverters({ListConverter.class})
public abstract class TitanRoomDatabase extends RoomDatabase {
    public abstract NoteDao noteDao();
    private static volatile TitanRoomDatabase titanRoomInstance;

    static TitanRoomDatabase getTitanRoomDatabase(final Context context){
//        File database = new File(context.getApplicationInfo().dataDir + "/databases");
//        File db = new File(database,"Titanmatka");
//        if (db.delete())
//            System.out.println("Database is deleted");
//
//        else
//            System.out.println("Failed to Databases");

        if (titanRoomInstance == null){
            synchronized (TitanRoomDatabase.class)
            {
                if (titanRoomInstance == null)
                {
                    titanRoomInstance = Room.databaseBuilder(context.getApplicationContext(),
                            TitanRoomDatabase.class,"Titanmatka").build();
                }
            }
        }
    return titanRoomInstance;

    }
}
