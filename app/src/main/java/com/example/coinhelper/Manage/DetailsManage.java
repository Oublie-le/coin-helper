package com.example.coinhelper.Manage;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.coinhelper.Bean.Details;
import com.example.coinhelper.db.DetailsDBHelper;

public class DetailsManage {
    private SQLiteOpenHelper dbHelper;
    public DetailsManage(Context context){
        dbHelper = new DetailsDBHelper(context);
    }
    public long addDetails(Details details){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DetailsDBHelper.COLUMN_ICON,details.getIcon());
        values.put(DetailsDBHelper.COLUMN_MONEY,details.getMoney());
        values.put(DetailsDBHelper.COLUMN_DATE,details.getDate());
        values.put(DetailsDBHelper.COLUMN_USERNAME,details.getUsername());
        values.put(DetailsDBHelper.COLUMN_OPERATION,details.getOperation());

        long id = db.insert(DetailsDBHelper.TABLE_DETAILS,null,values);
        db.close();
        return id;
    }
}
