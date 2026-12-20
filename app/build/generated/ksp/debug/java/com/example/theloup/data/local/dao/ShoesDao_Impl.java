package com.example.theloup.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.theloup.data.local.entity.ShoesEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ShoesDao_Impl implements ShoesDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ShoesEntity> __insertionAdapterOfShoesEntity;

  private final EntityDeletionOrUpdateAdapter<ShoesEntity> __deletionAdapterOfShoesEntity;

  private final SharedSQLiteStatement __preparedStmtOfAddMileage;

  public ShoesDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfShoesEntity = new EntityInsertionAdapter<ShoesEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `shoes` (`id`,`brand`,`model`,`purchaseEpochDay`,`maxMileage`,`currentMileage`,`isActive`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ShoesEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getBrand());
        statement.bindString(3, entity.getModel());
        statement.bindLong(4, entity.getPurchaseEpochDay());
        statement.bindLong(5, entity.getMaxMileage());
        statement.bindDouble(6, entity.getCurrentMileage());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(7, _tmp);
      }
    };
    this.__deletionAdapterOfShoesEntity = new EntityDeletionOrUpdateAdapter<ShoesEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `shoes` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ShoesEntity entity) {
        statement.bindString(1, entity.getId());
      }
    };
    this.__preparedStmtOfAddMileage = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE shoes SET currentMileage = currentMileage + ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertShoes(final ShoesEntity shoes, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfShoesEntity.insert(shoes);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteShoes(final ShoesEntity shoes, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfShoesEntity.handle(shoes);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object addMileage(final String id, final double addKm,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfAddMileage.acquire();
        int _argIndex = 1;
        _stmt.bindDouble(_argIndex, addKm);
        _argIndex = 2;
        _stmt.bindString(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfAddMileage.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ShoesEntity>> getAllShoes() {
    final String _sql = "SELECT * FROM shoes ORDER BY isActive DESC, purchaseEpochDay ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"shoes"}, new Callable<List<ShoesEntity>>() {
      @Override
      @NonNull
      public List<ShoesEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfModel = CursorUtil.getColumnIndexOrThrow(_cursor, "model");
          final int _cursorIndexOfPurchaseEpochDay = CursorUtil.getColumnIndexOrThrow(_cursor, "purchaseEpochDay");
          final int _cursorIndexOfMaxMileage = CursorUtil.getColumnIndexOrThrow(_cursor, "maxMileage");
          final int _cursorIndexOfCurrentMileage = CursorUtil.getColumnIndexOrThrow(_cursor, "currentMileage");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ShoesEntity> _result = new ArrayList<ShoesEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ShoesEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpBrand;
            _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            final String _tmpModel;
            _tmpModel = _cursor.getString(_cursorIndexOfModel);
            final long _tmpPurchaseEpochDay;
            _tmpPurchaseEpochDay = _cursor.getLong(_cursorIndexOfPurchaseEpochDay);
            final int _tmpMaxMileage;
            _tmpMaxMileage = _cursor.getInt(_cursorIndexOfMaxMileage);
            final double _tmpCurrentMileage;
            _tmpCurrentMileage = _cursor.getDouble(_cursorIndexOfCurrentMileage);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            _item = new ShoesEntity(_tmpId,_tmpBrand,_tmpModel,_tmpPurchaseEpochDay,_tmpMaxMileage,_tmpCurrentMileage,_tmpIsActive);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ShoesEntity>> getActiveShoes() {
    final String _sql = "SELECT * FROM shoes WHERE isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"shoes"}, new Callable<List<ShoesEntity>>() {
      @Override
      @NonNull
      public List<ShoesEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfModel = CursorUtil.getColumnIndexOrThrow(_cursor, "model");
          final int _cursorIndexOfPurchaseEpochDay = CursorUtil.getColumnIndexOrThrow(_cursor, "purchaseEpochDay");
          final int _cursorIndexOfMaxMileage = CursorUtil.getColumnIndexOrThrow(_cursor, "maxMileage");
          final int _cursorIndexOfCurrentMileage = CursorUtil.getColumnIndexOrThrow(_cursor, "currentMileage");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ShoesEntity> _result = new ArrayList<ShoesEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ShoesEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpBrand;
            _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            final String _tmpModel;
            _tmpModel = _cursor.getString(_cursorIndexOfModel);
            final long _tmpPurchaseEpochDay;
            _tmpPurchaseEpochDay = _cursor.getLong(_cursorIndexOfPurchaseEpochDay);
            final int _tmpMaxMileage;
            _tmpMaxMileage = _cursor.getInt(_cursorIndexOfMaxMileage);
            final double _tmpCurrentMileage;
            _tmpCurrentMileage = _cursor.getDouble(_cursorIndexOfCurrentMileage);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            _item = new ShoesEntity(_tmpId,_tmpBrand,_tmpModel,_tmpPurchaseEpochDay,_tmpMaxMileage,_tmpCurrentMileage,_tmpIsActive);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
