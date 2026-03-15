package com.example.sincethen.data;

import android.database.Cursor;
import android.os.CancellationSignal;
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
import java.lang.Exception;
import java.lang.Long;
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
public final class EventDao_Impl implements EventDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<EventEntity> __insertionAdapterOfEventEntity;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<EventEntity> __deletionAdapterOfEventEntity;

  private final EntityDeletionOrUpdateAdapter<EventEntity> __updateAdapterOfEventEntity;

  public EventDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfEventEntity = new EntityInsertionAdapter<EventEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `events` (`id`,`title`,`note`,`epochMillis`,`displayMode`,`showYears`,`showDays`,`showHours`,`showMinutes`,`showSeconds`,`sortOrder`,`createdAt`,`updatedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EventEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getNote());
        statement.bindLong(4, entity.getEpochMillis());
        final String _tmp = __converters.fromDisplayMode(entity.getDisplayMode());
        statement.bindString(5, _tmp);
        final int _tmp_1 = entity.getShowYears() ? 1 : 0;
        statement.bindLong(6, _tmp_1);
        final int _tmp_2 = entity.getShowDays() ? 1 : 0;
        statement.bindLong(7, _tmp_2);
        final int _tmp_3 = entity.getShowHours() ? 1 : 0;
        statement.bindLong(8, _tmp_3);
        final int _tmp_4 = entity.getShowMinutes() ? 1 : 0;
        statement.bindLong(9, _tmp_4);
        final int _tmp_5 = entity.getShowSeconds() ? 1 : 0;
        statement.bindLong(10, _tmp_5);
        statement.bindLong(11, entity.getSortOrder());
        statement.bindLong(12, entity.getCreatedAt());
        statement.bindLong(13, entity.getUpdatedAt());
      }
    };
    this.__deletionAdapterOfEventEntity = new EntityDeletionOrUpdateAdapter<EventEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `events` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EventEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfEventEntity = new EntityDeletionOrUpdateAdapter<EventEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `events` SET `id` = ?,`title` = ?,`note` = ?,`epochMillis` = ?,`displayMode` = ?,`showYears` = ?,`showDays` = ?,`showHours` = ?,`showMinutes` = ?,`showSeconds` = ?,`sortOrder` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EventEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getNote());
        statement.bindLong(4, entity.getEpochMillis());
        final String _tmp = __converters.fromDisplayMode(entity.getDisplayMode());
        statement.bindString(5, _tmp);
        final int _tmp_1 = entity.getShowYears() ? 1 : 0;
        statement.bindLong(6, _tmp_1);
        final int _tmp_2 = entity.getShowDays() ? 1 : 0;
        statement.bindLong(7, _tmp_2);
        final int _tmp_3 = entity.getShowHours() ? 1 : 0;
        statement.bindLong(8, _tmp_3);
        final int _tmp_4 = entity.getShowMinutes() ? 1 : 0;
        statement.bindLong(9, _tmp_4);
        final int _tmp_5 = entity.getShowSeconds() ? 1 : 0;
        statement.bindLong(10, _tmp_5);
        statement.bindLong(11, entity.getSortOrder());
        statement.bindLong(12, entity.getCreatedAt());
        statement.bindLong(13, entity.getUpdatedAt());
        statement.bindLong(14, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final EventEntity event, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfEventEntity.insertAndReturnId(event);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final EventEntity event, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfEventEntity.handle(event);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final EventEntity event, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfEventEntity.handle(event);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<EventEntity>> observeAll() {
    final String _sql = "SELECT * FROM events ORDER BY sortOrder ASC, createdAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"events"}, new Callable<List<EventEntity>>() {
      @Override
      @NonNull
      public List<EventEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final int _cursorIndexOfEpochMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "epochMillis");
          final int _cursorIndexOfDisplayMode = CursorUtil.getColumnIndexOrThrow(_cursor, "displayMode");
          final int _cursorIndexOfShowYears = CursorUtil.getColumnIndexOrThrow(_cursor, "showYears");
          final int _cursorIndexOfShowDays = CursorUtil.getColumnIndexOrThrow(_cursor, "showDays");
          final int _cursorIndexOfShowHours = CursorUtil.getColumnIndexOrThrow(_cursor, "showHours");
          final int _cursorIndexOfShowMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "showMinutes");
          final int _cursorIndexOfShowSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "showSeconds");
          final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<EventEntity> _result = new ArrayList<EventEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EventEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            _tmpNote = _cursor.getString(_cursorIndexOfNote);
            final long _tmpEpochMillis;
            _tmpEpochMillis = _cursor.getLong(_cursorIndexOfEpochMillis);
            final DisplayMode _tmpDisplayMode;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfDisplayMode);
            _tmpDisplayMode = __converters.toDisplayMode(_tmp);
            final boolean _tmpShowYears;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfShowYears);
            _tmpShowYears = _tmp_1 != 0;
            final boolean _tmpShowDays;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfShowDays);
            _tmpShowDays = _tmp_2 != 0;
            final boolean _tmpShowHours;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfShowHours);
            _tmpShowHours = _tmp_3 != 0;
            final boolean _tmpShowMinutes;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfShowMinutes);
            _tmpShowMinutes = _tmp_4 != 0;
            final boolean _tmpShowSeconds;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfShowSeconds);
            _tmpShowSeconds = _tmp_5 != 0;
            final int _tmpSortOrder;
            _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new EventEntity(_tmpId,_tmpTitle,_tmpNote,_tmpEpochMillis,_tmpDisplayMode,_tmpShowYears,_tmpShowDays,_tmpShowHours,_tmpShowMinutes,_tmpShowSeconds,_tmpSortOrder,_tmpCreatedAt,_tmpUpdatedAt);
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
  public Object getAll(final Continuation<? super List<EventEntity>> $completion) {
    final String _sql = "SELECT * FROM events ORDER BY sortOrder ASC, createdAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<EventEntity>>() {
      @Override
      @NonNull
      public List<EventEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final int _cursorIndexOfEpochMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "epochMillis");
          final int _cursorIndexOfDisplayMode = CursorUtil.getColumnIndexOrThrow(_cursor, "displayMode");
          final int _cursorIndexOfShowYears = CursorUtil.getColumnIndexOrThrow(_cursor, "showYears");
          final int _cursorIndexOfShowDays = CursorUtil.getColumnIndexOrThrow(_cursor, "showDays");
          final int _cursorIndexOfShowHours = CursorUtil.getColumnIndexOrThrow(_cursor, "showHours");
          final int _cursorIndexOfShowMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "showMinutes");
          final int _cursorIndexOfShowSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "showSeconds");
          final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<EventEntity> _result = new ArrayList<EventEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EventEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            _tmpNote = _cursor.getString(_cursorIndexOfNote);
            final long _tmpEpochMillis;
            _tmpEpochMillis = _cursor.getLong(_cursorIndexOfEpochMillis);
            final DisplayMode _tmpDisplayMode;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfDisplayMode);
            _tmpDisplayMode = __converters.toDisplayMode(_tmp);
            final boolean _tmpShowYears;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfShowYears);
            _tmpShowYears = _tmp_1 != 0;
            final boolean _tmpShowDays;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfShowDays);
            _tmpShowDays = _tmp_2 != 0;
            final boolean _tmpShowHours;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfShowHours);
            _tmpShowHours = _tmp_3 != 0;
            final boolean _tmpShowMinutes;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfShowMinutes);
            _tmpShowMinutes = _tmp_4 != 0;
            final boolean _tmpShowSeconds;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfShowSeconds);
            _tmpShowSeconds = _tmp_5 != 0;
            final int _tmpSortOrder;
            _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new EventEntity(_tmpId,_tmpTitle,_tmpNote,_tmpEpochMillis,_tmpDisplayMode,_tmpShowYears,_tmpShowDays,_tmpShowHours,_tmpShowMinutes,_tmpShowSeconds,_tmpSortOrder,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getById(final long id, final Continuation<? super EventEntity> $completion) {
    final String _sql = "SELECT * FROM events WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<EventEntity>() {
      @Override
      @Nullable
      public EventEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final int _cursorIndexOfEpochMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "epochMillis");
          final int _cursorIndexOfDisplayMode = CursorUtil.getColumnIndexOrThrow(_cursor, "displayMode");
          final int _cursorIndexOfShowYears = CursorUtil.getColumnIndexOrThrow(_cursor, "showYears");
          final int _cursorIndexOfShowDays = CursorUtil.getColumnIndexOrThrow(_cursor, "showDays");
          final int _cursorIndexOfShowHours = CursorUtil.getColumnIndexOrThrow(_cursor, "showHours");
          final int _cursorIndexOfShowMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "showMinutes");
          final int _cursorIndexOfShowSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "showSeconds");
          final int _cursorIndexOfSortOrder = CursorUtil.getColumnIndexOrThrow(_cursor, "sortOrder");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final EventEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            _tmpNote = _cursor.getString(_cursorIndexOfNote);
            final long _tmpEpochMillis;
            _tmpEpochMillis = _cursor.getLong(_cursorIndexOfEpochMillis);
            final DisplayMode _tmpDisplayMode;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfDisplayMode);
            _tmpDisplayMode = __converters.toDisplayMode(_tmp);
            final boolean _tmpShowYears;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfShowYears);
            _tmpShowYears = _tmp_1 != 0;
            final boolean _tmpShowDays;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfShowDays);
            _tmpShowDays = _tmp_2 != 0;
            final boolean _tmpShowHours;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfShowHours);
            _tmpShowHours = _tmp_3 != 0;
            final boolean _tmpShowMinutes;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfShowMinutes);
            _tmpShowMinutes = _tmp_4 != 0;
            final boolean _tmpShowSeconds;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfShowSeconds);
            _tmpShowSeconds = _tmp_5 != 0;
            final int _tmpSortOrder;
            _tmpSortOrder = _cursor.getInt(_cursorIndexOfSortOrder);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new EventEntity(_tmpId,_tmpTitle,_tmpNote,_tmpEpochMillis,_tmpDisplayMode,_tmpShowYears,_tmpShowDays,_tmpShowHours,_tmpShowMinutes,_tmpShowSeconds,_tmpSortOrder,_tmpCreatedAt,_tmpUpdatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
