package com.autocoreextractor.data.local.dao;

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
import com.autocoreextractor.data.local.entities.MeetingMinutesEntity;
import com.autocoreextractor.data.local.entities.TranscriptEntity;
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
public final class TranscriptDao_Impl implements TranscriptDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TranscriptEntity> __insertionAdapterOfTranscriptEntity;

  private final EntityInsertionAdapter<MeetingMinutesEntity> __insertionAdapterOfMeetingMinutesEntity;

  private final EntityDeletionOrUpdateAdapter<TranscriptEntity> __updateAdapterOfTranscriptEntity;

  public TranscriptDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTranscriptEntity = new EntityInsertionAdapter<TranscriptEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `transcripts` (`id`,`fileName`,`localAudioPath`,`status`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TranscriptEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getFileName());
        statement.bindString(3, entity.getLocalAudioPath());
        statement.bindString(4, entity.getStatus());
        statement.bindLong(5, entity.getCreatedAt());
      }
    };
    this.__insertionAdapterOfMeetingMinutesEntity = new EntityInsertionAdapter<MeetingMinutesEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `minutes` (`id`,`transcriptId`,`markdownContent`,`createdAt`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MeetingMinutesEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTranscriptId());
        statement.bindString(3, entity.getMarkdownContent());
        statement.bindLong(4, entity.getCreatedAt());
      }
    };
    this.__updateAdapterOfTranscriptEntity = new EntityDeletionOrUpdateAdapter<TranscriptEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `transcripts` SET `id` = ?,`fileName` = ?,`localAudioPath` = ?,`status` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TranscriptEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getFileName());
        statement.bindString(3, entity.getLocalAudioPath());
        statement.bindString(4, entity.getStatus());
        statement.bindLong(5, entity.getCreatedAt());
        statement.bindLong(6, entity.getId());
      }
    };
  }

  @Override
  public Object insertTranscript(final TranscriptEntity transcript,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTranscriptEntity.insertAndReturnId(transcript);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertMeetingMinutes(final MeetingMinutesEntity minutes,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfMeetingMinutesEntity.insertAndReturnId(minutes);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTranscript(final TranscriptEntity transcript,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTranscriptEntity.handle(transcript);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TranscriptEntity>> getAllTranscripts() {
    final String _sql = "SELECT * FROM transcripts ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"transcripts"}, new Callable<List<TranscriptEntity>>() {
      @Override
      @NonNull
      public List<TranscriptEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFileName = CursorUtil.getColumnIndexOrThrow(_cursor, "fileName");
          final int _cursorIndexOfLocalAudioPath = CursorUtil.getColumnIndexOrThrow(_cursor, "localAudioPath");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<TranscriptEntity> _result = new ArrayList<TranscriptEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TranscriptEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpFileName;
            _tmpFileName = _cursor.getString(_cursorIndexOfFileName);
            final String _tmpLocalAudioPath;
            _tmpLocalAudioPath = _cursor.getString(_cursorIndexOfLocalAudioPath);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new TranscriptEntity(_tmpId,_tmpFileName,_tmpLocalAudioPath,_tmpStatus,_tmpCreatedAt);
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
  public Object getMinutesForTranscript(final long transcriptId,
      final Continuation<? super MeetingMinutesEntity> $completion) {
    final String _sql = "SELECT * FROM minutes WHERE transcriptId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, transcriptId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<MeetingMinutesEntity>() {
      @Override
      @Nullable
      public MeetingMinutesEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTranscriptId = CursorUtil.getColumnIndexOrThrow(_cursor, "transcriptId");
          final int _cursorIndexOfMarkdownContent = CursorUtil.getColumnIndexOrThrow(_cursor, "markdownContent");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final MeetingMinutesEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTranscriptId;
            _tmpTranscriptId = _cursor.getLong(_cursorIndexOfTranscriptId);
            final String _tmpMarkdownContent;
            _tmpMarkdownContent = _cursor.getString(_cursorIndexOfMarkdownContent);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new MeetingMinutesEntity(_tmpId,_tmpTranscriptId,_tmpMarkdownContent,_tmpCreatedAt);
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
