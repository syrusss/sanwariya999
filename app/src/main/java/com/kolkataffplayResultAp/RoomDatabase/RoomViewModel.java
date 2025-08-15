package com.kolkataffplayResultAp.RoomDatabase;

import android.app.Application;
import android.os.AsyncTask;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class RoomViewModel extends AndroidViewModel {
    private  String TAG =this.getClass().getSimpleName();
    private NoteDao noteDao;
    private TitanRoomDatabase notDB;
    private LiveData<List<MarketDetailsListTable>> mAllMarketList;
    public LiveData<List<ProfileDetailListTable>> mAllNotes;


    public RoomViewModel(@NonNull Application application) {
        super(application);
        notDB = TitanRoomDatabase.getTitanRoomDatabase(application);
        noteDao = notDB.noteDao();
        mAllMarketList =noteDao.getMarketDetailsList();


    }
    public void InsertMarketDetailListTable(final MarketDetailsListTable note ){
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {
                noteDao.DeleteMarketDetailsListTable();
                noteDao.InsertMarketDetails(note);
            }
        });
    }

    public LiveData<List<MarketDetailsListTable>>getmAllMarketList(){
        return mAllMarketList =  noteDao.getMarketDetailsList();
    }
    public void DeleteMarketDetailsListTable(){noteDao.DeleteMarketDetailsListTable();}



    //////////////////////////////////////////



    public void InsertProfileDetailList(final ProfileDetailListTable note)
    {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {

                noteDao.DeleteProfiledetailList();

                noteDao.InsertProfileDetailList(note);
            }
        });
    }


    public LiveData<List<ProfileDetailListTable>> getprofiledetailslist() {
        return  mAllNotes = noteDao.getprofiledetailslist();
    }

    public void DeleteProfiledetailList() {
        noteDao.DeleteProfiledetailList();
    }

}
