package com.jalsanchay.tracker.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class RainfallDao_Impl implements RainfallDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<RainfallEntry> __insertionAdapterOfRainfallEntry;

  private final EntityDeletionOrUpdateAdapter<RainfallEntry> __deletionAdapterOfRainfallEntry;

  public RainfallDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRainfallEntry = new EntityInsertionAdapter<RainfallEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `rainfall_entries` (`id`,`dateEpochDays`,`rainfallMm`,`waterCollectedLiters`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RainfallEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getDateEpochDays());
        statement.bindDouble(3, entity.getRainfallMm());
        statement.bindDouble(4, entity.getWaterCollectedLiters());
      }
    };
    this.__deletionAdapterOfRainfallEntry = new EntityDeletionOrUpdateAdapter<RainfallEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `rainfall_entries` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RainfallEntry entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public long insert(final RainfallEntry entry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfRainfallEntry.insertAndReturnId(entry);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public int delete(final RainfallEntry entry) {
    __db.assertNotSuspendingTransaction();
    int _total = 0;
    __db.beginTransaction();
    try {
      _total += __deletionAdapterOfRainfallEntry.handle(entry);
      __db.setTransactionSuccessful();
      return _total;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public Flow<List<RainfallEntry>> getAllEntries() {
    final String _sql = "SELECT * FROM rainfall_entries ORDER BY dateEpochDays DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"rainfall_entries"}, new Callable<List<RainfallEntry>>() {
      @Override
      @NonNull
      public List<RainfallEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDateEpochDays = CursorUtil.getColumnIndexOrThrow(_cursor, "dateEpochDays");
          final int _cursorIndexOfRainfallMm = CursorUtil.getColumnIndexOrThrow(_cursor, "rainfallMm");
          final int _cursorIndexOfWaterCollectedLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "waterCollectedLiters");
          final List<RainfallEntry> _result = new ArrayList<RainfallEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RainfallEntry _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final long _tmpDateEpochDays;
            _tmpDateEpochDays = _cursor.getLong(_cursorIndexOfDateEpochDays);
            final double _tmpRainfallMm;
            _tmpRainfallMm = _cursor.getDouble(_cursorIndexOfRainfallMm);
            final double _tmpWaterCollectedLiters;
            _tmpWaterCollectedLiters = _cursor.getDouble(_cursorIndexOfWaterCollectedLiters);
            _item = new RainfallEntry(_tmpId,_tmpDateEpochDays,_tmpRainfallMm,_tmpWaterCollectedLiters);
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
  public Flow<Double> getTotalWaterCollected() {
    final String _sql = "SELECT SUM(waterCollectedLiters) FROM rainfall_entries";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"rainfall_entries"}, new Callable<Double>() {
      @Override
      @Nullable
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final Double _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getDouble(0);
            }
            _result = _tmp;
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

  @Override
  public Flow<Double> getWaterCollectedToday(final long todayEpochDays) {
    final String _sql = "SELECT SUM(waterCollectedLiters) FROM rainfall_entries WHERE dateEpochDays = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, todayEpochDays);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"rainfall_entries"}, new Callable<Double>() {
      @Override
      @Nullable
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final Double _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getDouble(0);
            }
            _result = _tmp;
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

  @Override
  public Flow<Double> getWaterCollectedInPeriod(final long startEpochDays,
      final long endEpochDays) {
    final String _sql = "SELECT SUM(waterCollectedLiters) FROM rainfall_entries WHERE dateEpochDays >= ? AND dateEpochDays <= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startEpochDays);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endEpochDays);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"rainfall_entries"}, new Callable<Double>() {
      @Override
      @Nullable
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final Double _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getDouble(0);
            }
            _result = _tmp;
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
