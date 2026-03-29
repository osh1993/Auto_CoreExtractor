package com.autocoreextractor.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.autocoreextractor.data.local.dao.TranscriptDao;
import com.autocoreextractor.data.local.dao.TranscriptDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile TranscriptDao _transcriptDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `transcripts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `fileName` TEXT NOT NULL, `localAudioPath` TEXT NOT NULL, `status` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `minutes` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `transcriptId` INTEGER NOT NULL, `markdownContent` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, FOREIGN KEY(`transcriptId`) REFERENCES `transcripts`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_minutes_transcriptId` ON `minutes` (`transcriptId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '907089410fd4e4ccef9854fcf9d1ef43')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `transcripts`");
        db.execSQL("DROP TABLE IF EXISTS `minutes`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsTranscripts = new HashMap<String, TableInfo.Column>(5);
        _columnsTranscripts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTranscripts.put("fileName", new TableInfo.Column("fileName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTranscripts.put("localAudioPath", new TableInfo.Column("localAudioPath", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTranscripts.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTranscripts.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTranscripts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTranscripts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTranscripts = new TableInfo("transcripts", _columnsTranscripts, _foreignKeysTranscripts, _indicesTranscripts);
        final TableInfo _existingTranscripts = TableInfo.read(db, "transcripts");
        if (!_infoTranscripts.equals(_existingTranscripts)) {
          return new RoomOpenHelper.ValidationResult(false, "transcripts(com.autocoreextractor.data.local.entities.TranscriptEntity).\n"
                  + " Expected:\n" + _infoTranscripts + "\n"
                  + " Found:\n" + _existingTranscripts);
        }
        final HashMap<String, TableInfo.Column> _columnsMinutes = new HashMap<String, TableInfo.Column>(4);
        _columnsMinutes.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMinutes.put("transcriptId", new TableInfo.Column("transcriptId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMinutes.put("markdownContent", new TableInfo.Column("markdownContent", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMinutes.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMinutes = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysMinutes.add(new TableInfo.ForeignKey("transcripts", "CASCADE", "NO ACTION", Arrays.asList("transcriptId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesMinutes = new HashSet<TableInfo.Index>(1);
        _indicesMinutes.add(new TableInfo.Index("index_minutes_transcriptId", false, Arrays.asList("transcriptId"), Arrays.asList("ASC")));
        final TableInfo _infoMinutes = new TableInfo("minutes", _columnsMinutes, _foreignKeysMinutes, _indicesMinutes);
        final TableInfo _existingMinutes = TableInfo.read(db, "minutes");
        if (!_infoMinutes.equals(_existingMinutes)) {
          return new RoomOpenHelper.ValidationResult(false, "minutes(com.autocoreextractor.data.local.entities.MeetingMinutesEntity).\n"
                  + " Expected:\n" + _infoMinutes + "\n"
                  + " Found:\n" + _existingMinutes);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "907089410fd4e4ccef9854fcf9d1ef43", "730eb416bb2a6190dba470f812f3ba9b");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "transcripts","minutes");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `transcripts`");
      _db.execSQL("DELETE FROM `minutes`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(TranscriptDao.class, TranscriptDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public TranscriptDao transcriptDao() {
    if (_transcriptDao != null) {
      return _transcriptDao;
    } else {
      synchronized(this) {
        if(_transcriptDao == null) {
          _transcriptDao = new TranscriptDao_Impl(this);
        }
        return _transcriptDao;
      }
    }
  }
}
