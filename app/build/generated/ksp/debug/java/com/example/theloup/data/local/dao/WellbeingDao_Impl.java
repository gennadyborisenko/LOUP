package com.example.theloup.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.theloup.data.local.entity.WellbeingEntity;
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
public final class WellbeingDao_Impl implements WellbeingDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<WellbeingEntity> __insertionAdapterOfWellbeingEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByDate;

  public WellbeingDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWellbeingEntity = new EntityInsertionAdapter<WellbeingEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `wellbeing` (`epochDay`,`sleepHours`,`sleepQuality`,`energyLevel`,`stressLevel`,`muscleSoreness`,`hasCold`,`hasInjury`,`injuryDescription`,`notes`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WellbeingEntity entity) {
        statement.bindLong(1, entity.getEpochDay());
        statement.bindDouble(2, entity.getSleepHours());
        statement.bindLong(3, entity.getSleepQuality());
        statement.bindLong(4, entity.getEnergyLevel());
        statement.bindLong(5, entity.getStressLevel());
        statement.bindLong(6, entity.getMuscleSoreness());
        final int _tmp = entity.getHasCold() ? 1 : 0;
        statement.bindLong(7, _tmp);
        final int _tmp_1 = entity.getHasInjury() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        statement.bindString(9, entity.getInjuryDescription());
        statement.bindString(10, entity.getNotes());
      }
    };
    this.__preparedStmtOfDeleteByDate = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM wellbeing WHERE epochDay = ?";
        return _query;
      }
    };
  }

  @Override
  public Object upsert(final WellbeingEntity entity, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfWellbeingEntity.insert(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteByDate(final long epochDay, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByDate.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, epochDay);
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
          __preparedStmtOfDeleteByDate.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<WellbeingEntity>> getAll() {
    final String _sql = "SELECT * FROM wellbeing ORDER BY epochDay DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"wellbeing"}, new Callable<List<WellbeingEntity>>() {
      @Override
      @NonNull
      public List<WellbeingEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfEpochDay = CursorUtil.getColumnIndexOrThrow(_cursor, "epochDay");
          final int _cursorIndexOfSleepHours = CursorUtil.getColumnIndexOrThrow(_cursor, "sleepHours");
          final int _cursorIndexOfSleepQuality = CursorUtil.getColumnIndexOrThrow(_cursor, "sleepQuality");
          final int _cursorIndexOfEnergyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "energyLevel");
          final int _cursorIndexOfStressLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "stressLevel");
          final int _cursorIndexOfMuscleSoreness = CursorUtil.getColumnIndexOrThrow(_cursor, "muscleSoreness");
          final int _cursorIndexOfHasCold = CursorUtil.getColumnIndexOrThrow(_cursor, "hasCold");
          final int _cursorIndexOfHasInjury = CursorUtil.getColumnIndexOrThrow(_cursor, "hasInjury");
          final int _cursorIndexOfInjuryDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "injuryDescription");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<WellbeingEntity> _result = new ArrayList<WellbeingEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WellbeingEntity _item;
            final long _tmpEpochDay;
            _tmpEpochDay = _cursor.getLong(_cursorIndexOfEpochDay);
            final float _tmpSleepHours;
            _tmpSleepHours = _cursor.getFloat(_cursorIndexOfSleepHours);
            final int _tmpSleepQuality;
            _tmpSleepQuality = _cursor.getInt(_cursorIndexOfSleepQuality);
            final int _tmpEnergyLevel;
            _tmpEnergyLevel = _cursor.getInt(_cursorIndexOfEnergyLevel);
            final int _tmpStressLevel;
            _tmpStressLevel = _cursor.getInt(_cursorIndexOfStressLevel);
            final int _tmpMuscleSoreness;
            _tmpMuscleSoreness = _cursor.getInt(_cursorIndexOfMuscleSoreness);
            final boolean _tmpHasCold;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasCold);
            _tmpHasCold = _tmp != 0;
            final boolean _tmpHasInjury;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfHasInjury);
            _tmpHasInjury = _tmp_1 != 0;
            final String _tmpInjuryDescription;
            _tmpInjuryDescription = _cursor.getString(_cursorIndexOfInjuryDescription);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new WellbeingEntity(_tmpEpochDay,_tmpSleepHours,_tmpSleepQuality,_tmpEnergyLevel,_tmpStressLevel,_tmpMuscleSoreness,_tmpHasCold,_tmpHasInjury,_tmpInjuryDescription,_tmpNotes);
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
  public Flow<WellbeingEntity> getByDate(final long epochDay) {
    final String _sql = "SELECT * FROM wellbeing WHERE epochDay = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, epochDay);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"wellbeing"}, new Callable<WellbeingEntity>() {
      @Override
      @Nullable
      public WellbeingEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfEpochDay = CursorUtil.getColumnIndexOrThrow(_cursor, "epochDay");
          final int _cursorIndexOfSleepHours = CursorUtil.getColumnIndexOrThrow(_cursor, "sleepHours");
          final int _cursorIndexOfSleepQuality = CursorUtil.getColumnIndexOrThrow(_cursor, "sleepQuality");
          final int _cursorIndexOfEnergyLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "energyLevel");
          final int _cursorIndexOfStressLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "stressLevel");
          final int _cursorIndexOfMuscleSoreness = CursorUtil.getColumnIndexOrThrow(_cursor, "muscleSoreness");
          final int _cursorIndexOfHasCold = CursorUtil.getColumnIndexOrThrow(_cursor, "hasCold");
          final int _cursorIndexOfHasInjury = CursorUtil.getColumnIndexOrThrow(_cursor, "hasInjury");
          final int _cursorIndexOfInjuryDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "injuryDescription");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final WellbeingEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpEpochDay;
            _tmpEpochDay = _cursor.getLong(_cursorIndexOfEpochDay);
            final float _tmpSleepHours;
            _tmpSleepHours = _cursor.getFloat(_cursorIndexOfSleepHours);
            final int _tmpSleepQuality;
            _tmpSleepQuality = _cursor.getInt(_cursorIndexOfSleepQuality);
            final int _tmpEnergyLevel;
            _tmpEnergyLevel = _cursor.getInt(_cursorIndexOfEnergyLevel);
            final int _tmpStressLevel;
            _tmpStressLevel = _cursor.getInt(_cursorIndexOfStressLevel);
            final int _tmpMuscleSoreness;
            _tmpMuscleSoreness = _cursor.getInt(_cursorIndexOfMuscleSoreness);
            final boolean _tmpHasCold;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasCold);
            _tmpHasCold = _tmp != 0;
            final boolean _tmpHasInjury;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfHasInjury);
            _tmpHasInjury = _tmp_1 != 0;
            final String _tmpInjuryDescription;
            _tmpInjuryDescription = _cursor.getString(_cursorIndexOfInjuryDescription);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new WellbeingEntity(_tmpEpochDay,_tmpSleepHours,_tmpSleepQuality,_tmpEnergyLevel,_tmpStressLevel,_tmpMuscleSoreness,_tmpHasCold,_tmpHasInjury,_tmpInjuryDescription,_tmpNotes);
          } else {
            _result = null;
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
