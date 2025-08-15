package com.kolkataffplayResultAp.RoomDatabase;

import androidx.room.TypeConverter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.kolkataffplayResultAp.Models.MarketListModel;
import com.kolkataffplayResultAp.Models.ProfileDetailsModal;

import java.lang.reflect.Type;
import java.util.List;

public class ListConverter {
    @TypeConverter
    public static String fromArrayListServiceMarketList(List<MarketListModel> marketList)
    {
        Gson gson = new Gson();
        String json = gson.toJson(marketList);
        return json;
    }

    @TypeConverter
    public static List<MarketListModel> fromArrayListServiceMarketList(String value) {
        Type listType = new TypeToken<List<MarketListModel>>() {}.getType();
        return new Gson().fromJson(value, listType);
    }

///////profile  detail model
    @TypeConverter
    public static List<ProfileDetailsModal> fromStringService(String value) {
        Type listType = new TypeToken<List<ProfileDetailsModal>>() {}.getType();
        return new Gson().fromJson(value, listType);
    }
    @TypeConverter
    public static String fromArrayListServiceMarketList1(List<ProfileDetailsModal> marketList)
    {
        Gson gson = new Gson();
        String json = gson.toJson(marketList);
        return json;
    }

}
