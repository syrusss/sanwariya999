package com.kolkataffplayResultAp.RoomDatabase;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.TypeConverters;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    @TypeConverters(value = ListConverter.class)
    void InsertMarketDetails(MarketDetailsListTable marketDetailsListTable);

    @Query("Select * from MarketDetailsListTable")
    @TypeConverters(value = ListConverter.class)
    LiveData<List<MarketDetailsListTable>> getMarketDetailsList();

    @Query("Delete from MarketDetailsListTable")
    int DeleteMarketDetailsListTable();


    /////////////////////////////////////


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    @TypeConverters(value = ListConverter.class)
    void InsertProfileDetailList(ProfileDetailListTable note);

    @Query("Select * from ProfileDetailListTable")
    @TypeConverters(value = ListConverter.class)
    LiveData<List<ProfileDetailListTable>> getprofiledetailslist();

    @Query("Delete  from ProfileDetailListTable ")
    int DeleteProfiledetailList();


}
