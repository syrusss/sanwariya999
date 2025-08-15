package com.kolkataffplayResultAp.RoomDatabase;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.kolkataffplayResultAp.Models.ProfileDetailsModal;

import java.util.List;



@Entity(tableName ="ProfileDetailListTable")
public class ProfileDetailListTable
{

    @PrimaryKey(autoGenerate = true)
    @NonNull
    public int id;

    @ColumnInfo(name = "LiverService")
    @TypeConverters(value = ListConverter.class)
    List<ProfileDetailsModal> profileDetailsModals =null;

    public ProfileDetailListTable(List<ProfileDetailsModal> profileDetailsModals) {
        this.profileDetailsModals = profileDetailsModals;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<ProfileDetailsModal> getProfileDetailsModals() {
        return profileDetailsModals;
    }

    public void setProfileDetailsModals(List<ProfileDetailsModal> profileDetailsModals) {
        this.profileDetailsModals = profileDetailsModals;
    }
}
