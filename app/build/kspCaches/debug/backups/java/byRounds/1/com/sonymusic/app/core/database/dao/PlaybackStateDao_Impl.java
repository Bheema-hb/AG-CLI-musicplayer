package com.sonymusic.app.core.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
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
import com.sonymusic.app.core.database.entity.PlaybackStateEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PlaybackStateDao_Impl implements PlaybackStateDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PlaybackStateEntity> __insertionAdapterOfPlaybackStateEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearPlaybackState;

  public PlaybackStateDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPlaybackStateEntity = new EntityInsertionAdapter<PlaybackStateEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `playback_state` (`id`,`songId`,`positionMs`,`isPlaying`,`shuffleMode`,`repeatMode`,`queueMediaIds`,`timestamp`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PlaybackStateEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getSongId());
        statement.bindLong(3, entity.getPositionMs());
        final int _tmp = entity.isPlaying() ? 1 : 0;
        statement.bindLong(4, _tmp);
        final int _tmp_1 = entity.getShuffleMode() ? 1 : 0;
        statement.bindLong(5, _tmp_1);
        statement.bindLong(6, entity.getRepeatMode());
        statement.bindString(7, entity.getQueueMediaIds());
        statement.bindLong(8, entity.getTimestamp());
      }
    };
    this.__preparedStmtOfClearPlaybackState = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM playback_state WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object savePlaybackState(final PlaybackStateEntity state,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPlaybackStateEntity.insert(state);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearPlaybackState(final int id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearPlaybackState.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfClearPlaybackState.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getPlaybackState(final int id,
      final Continuation<? super PlaybackStateEntity> $completion) {
    final String _sql = "SELECT * FROM playback_state WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PlaybackStateEntity>() {
      @Override
      @Nullable
      public PlaybackStateEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSongId = CursorUtil.getColumnIndexOrThrow(_cursor, "songId");
          final int _cursorIndexOfPositionMs = CursorUtil.getColumnIndexOrThrow(_cursor, "positionMs");
          final int _cursorIndexOfIsPlaying = CursorUtil.getColumnIndexOrThrow(_cursor, "isPlaying");
          final int _cursorIndexOfShuffleMode = CursorUtil.getColumnIndexOrThrow(_cursor, "shuffleMode");
          final int _cursorIndexOfRepeatMode = CursorUtil.getColumnIndexOrThrow(_cursor, "repeatMode");
          final int _cursorIndexOfQueueMediaIds = CursorUtil.getColumnIndexOrThrow(_cursor, "queueMediaIds");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final PlaybackStateEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpSongId;
            _tmpSongId = _cursor.getString(_cursorIndexOfSongId);
            final long _tmpPositionMs;
            _tmpPositionMs = _cursor.getLong(_cursorIndexOfPositionMs);
            final boolean _tmpIsPlaying;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPlaying);
            _tmpIsPlaying = _tmp != 0;
            final boolean _tmpShuffleMode;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfShuffleMode);
            _tmpShuffleMode = _tmp_1 != 0;
            final int _tmpRepeatMode;
            _tmpRepeatMode = _cursor.getInt(_cursorIndexOfRepeatMode);
            final String _tmpQueueMediaIds;
            _tmpQueueMediaIds = _cursor.getString(_cursorIndexOfQueueMediaIds);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _result = new PlaybackStateEntity(_tmpId,_tmpSongId,_tmpPositionMs,_tmpIsPlaying,_tmpShuffleMode,_tmpRepeatMode,_tmpQueueMediaIds,_tmpTimestamp);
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
