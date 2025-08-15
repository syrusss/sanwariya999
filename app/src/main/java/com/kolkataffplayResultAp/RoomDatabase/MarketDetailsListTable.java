package com.kolkataffplayResultAp.RoomDatabase;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.kolkataffplayResultAp.Models.MarketListModel;

import java.util.List;

@Entity(tableName = "MarketDetailsListTable")
public class MarketDetailsListTable {
    @PrimaryKey(autoGenerate = true)
@NonNull
public int id;
@ColumnInfo(name = "LiveMarketList")
    @TypeConverters(value = ListConverter.class)
    List<MarketListModel> marketListModels = null;

    public MarketDetailsListTable(List<MarketListModel> marketListModels) {
        this.marketListModels = marketListModels;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<MarketListModel> getMarketListModels() {
        return marketListModels;
    }

    public void setMarketListModels(List<MarketListModel> marketListModels) {
        this.marketListModels = marketListModels;
    }
}
