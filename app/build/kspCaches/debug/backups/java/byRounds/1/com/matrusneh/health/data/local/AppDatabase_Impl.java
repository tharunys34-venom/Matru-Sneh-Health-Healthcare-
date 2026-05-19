package com.matrusneh.health.data.local;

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
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile HealthDao _healthDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `kick_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `count` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `nutrition_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL, `foodName` TEXT NOT NULL, `completed` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `reminders` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `dateTime` INTEGER NOT NULL, `type` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `danger_alerts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `symptom` TEXT NOT NULL, `severity` TEXT NOT NULL, `timestamp` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_profile` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `role` TEXT NOT NULL, `pregnancyStartDate` INTEGER, `edd` INTEGER, `preferredLanguage` TEXT NOT NULL, `doctorId` TEXT, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `vitals_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `weight` REAL, `sysBp` INTEGER, `diaBp` INTEGER, `pulse` INTEGER, `notes` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `medical_reports` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `patientId` TEXT NOT NULL, `title` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `fileUri` TEXT NOT NULL, `category` TEXT NOT NULL, `doctorNotes` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `registered_mothers` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `week` INTEGER NOT NULL, `status` TEXT NOT NULL, `lastUpdate` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a694723f427c1f80e90100559f22f149')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `kick_entries`");
        db.execSQL("DROP TABLE IF EXISTS `nutrition_entries`");
        db.execSQL("DROP TABLE IF EXISTS `reminders`");
        db.execSQL("DROP TABLE IF EXISTS `danger_alerts`");
        db.execSQL("DROP TABLE IF EXISTS `user_profile`");
        db.execSQL("DROP TABLE IF EXISTS `vitals_entries`");
        db.execSQL("DROP TABLE IF EXISTS `medical_reports`");
        db.execSQL("DROP TABLE IF EXISTS `registered_mothers`");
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
        final HashMap<String, TableInfo.Column> _columnsKickEntries = new HashMap<String, TableInfo.Column>(3);
        _columnsKickEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsKickEntries.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsKickEntries.put("count", new TableInfo.Column("count", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysKickEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesKickEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoKickEntries = new TableInfo("kick_entries", _columnsKickEntries, _foreignKeysKickEntries, _indicesKickEntries);
        final TableInfo _existingKickEntries = TableInfo.read(db, "kick_entries");
        if (!_infoKickEntries.equals(_existingKickEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "kick_entries(com.matrusneh.health.data.local.KickEntry).\n"
                  + " Expected:\n" + _infoKickEntries + "\n"
                  + " Found:\n" + _existingKickEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsNutritionEntries = new HashMap<String, TableInfo.Column>(4);
        _columnsNutritionEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionEntries.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionEntries.put("foodName", new TableInfo.Column("foodName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionEntries.put("completed", new TableInfo.Column("completed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNutritionEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesNutritionEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoNutritionEntries = new TableInfo("nutrition_entries", _columnsNutritionEntries, _foreignKeysNutritionEntries, _indicesNutritionEntries);
        final TableInfo _existingNutritionEntries = TableInfo.read(db, "nutrition_entries");
        if (!_infoNutritionEntries.equals(_existingNutritionEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "nutrition_entries(com.matrusneh.health.data.local.NutritionEntry).\n"
                  + " Expected:\n" + _infoNutritionEntries + "\n"
                  + " Found:\n" + _existingNutritionEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsReminders = new HashMap<String, TableInfo.Column>(4);
        _columnsReminders.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminders.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminders.put("dateTime", new TableInfo.Column("dateTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReminders.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysReminders = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesReminders = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoReminders = new TableInfo("reminders", _columnsReminders, _foreignKeysReminders, _indicesReminders);
        final TableInfo _existingReminders = TableInfo.read(db, "reminders");
        if (!_infoReminders.equals(_existingReminders)) {
          return new RoomOpenHelper.ValidationResult(false, "reminders(com.matrusneh.health.data.local.Reminder).\n"
                  + " Expected:\n" + _infoReminders + "\n"
                  + " Found:\n" + _existingReminders);
        }
        final HashMap<String, TableInfo.Column> _columnsDangerAlerts = new HashMap<String, TableInfo.Column>(4);
        _columnsDangerAlerts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDangerAlerts.put("symptom", new TableInfo.Column("symptom", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDangerAlerts.put("severity", new TableInfo.Column("severity", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDangerAlerts.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDangerAlerts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDangerAlerts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDangerAlerts = new TableInfo("danger_alerts", _columnsDangerAlerts, _foreignKeysDangerAlerts, _indicesDangerAlerts);
        final TableInfo _existingDangerAlerts = TableInfo.read(db, "danger_alerts");
        if (!_infoDangerAlerts.equals(_existingDangerAlerts)) {
          return new RoomOpenHelper.ValidationResult(false, "danger_alerts(com.matrusneh.health.data.local.DangerAlert).\n"
                  + " Expected:\n" + _infoDangerAlerts + "\n"
                  + " Found:\n" + _existingDangerAlerts);
        }
        final HashMap<String, TableInfo.Column> _columnsUserProfile = new HashMap<String, TableInfo.Column>(7);
        _columnsUserProfile.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("pregnancyStartDate", new TableInfo.Column("pregnancyStartDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("edd", new TableInfo.Column("edd", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("preferredLanguage", new TableInfo.Column("preferredLanguage", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("doctorId", new TableInfo.Column("doctorId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserProfile = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserProfile = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserProfile = new TableInfo("user_profile", _columnsUserProfile, _foreignKeysUserProfile, _indicesUserProfile);
        final TableInfo _existingUserProfile = TableInfo.read(db, "user_profile");
        if (!_infoUserProfile.equals(_existingUserProfile)) {
          return new RoomOpenHelper.ValidationResult(false, "user_profile(com.matrusneh.health.data.local.UserProfile).\n"
                  + " Expected:\n" + _infoUserProfile + "\n"
                  + " Found:\n" + _existingUserProfile);
        }
        final HashMap<String, TableInfo.Column> _columnsVitalsEntries = new HashMap<String, TableInfo.Column>(7);
        _columnsVitalsEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsEntries.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsEntries.put("weight", new TableInfo.Column("weight", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsEntries.put("sysBp", new TableInfo.Column("sysBp", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsEntries.put("diaBp", new TableInfo.Column("diaBp", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsEntries.put("pulse", new TableInfo.Column("pulse", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVitalsEntries.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysVitalsEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesVitalsEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoVitalsEntries = new TableInfo("vitals_entries", _columnsVitalsEntries, _foreignKeysVitalsEntries, _indicesVitalsEntries);
        final TableInfo _existingVitalsEntries = TableInfo.read(db, "vitals_entries");
        if (!_infoVitalsEntries.equals(_existingVitalsEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "vitals_entries(com.matrusneh.health.data.local.VitalsEntry).\n"
                  + " Expected:\n" + _infoVitalsEntries + "\n"
                  + " Found:\n" + _existingVitalsEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsMedicalReports = new HashMap<String, TableInfo.Column>(7);
        _columnsMedicalReports.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicalReports.put("patientId", new TableInfo.Column("patientId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicalReports.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicalReports.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicalReports.put("fileUri", new TableInfo.Column("fileUri", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicalReports.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMedicalReports.put("doctorNotes", new TableInfo.Column("doctorNotes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMedicalReports = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMedicalReports = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMedicalReports = new TableInfo("medical_reports", _columnsMedicalReports, _foreignKeysMedicalReports, _indicesMedicalReports);
        final TableInfo _existingMedicalReports = TableInfo.read(db, "medical_reports");
        if (!_infoMedicalReports.equals(_existingMedicalReports)) {
          return new RoomOpenHelper.ValidationResult(false, "medical_reports(com.matrusneh.health.data.local.MedicalReport).\n"
                  + " Expected:\n" + _infoMedicalReports + "\n"
                  + " Found:\n" + _existingMedicalReports);
        }
        final HashMap<String, TableInfo.Column> _columnsRegisteredMothers = new HashMap<String, TableInfo.Column>(5);
        _columnsRegisteredMothers.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRegisteredMothers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRegisteredMothers.put("week", new TableInfo.Column("week", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRegisteredMothers.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRegisteredMothers.put("lastUpdate", new TableInfo.Column("lastUpdate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysRegisteredMothers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesRegisteredMothers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRegisteredMothers = new TableInfo("registered_mothers", _columnsRegisteredMothers, _foreignKeysRegisteredMothers, _indicesRegisteredMothers);
        final TableInfo _existingRegisteredMothers = TableInfo.read(db, "registered_mothers");
        if (!_infoRegisteredMothers.equals(_existingRegisteredMothers)) {
          return new RoomOpenHelper.ValidationResult(false, "registered_mothers(com.matrusneh.health.data.local.RegisteredMother).\n"
                  + " Expected:\n" + _infoRegisteredMothers + "\n"
                  + " Found:\n" + _existingRegisteredMothers);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "a694723f427c1f80e90100559f22f149", "6078fc7e8b0de83e3a2fce2dabc9ceaf");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "kick_entries","nutrition_entries","reminders","danger_alerts","user_profile","vitals_entries","medical_reports","registered_mothers");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `kick_entries`");
      _db.execSQL("DELETE FROM `nutrition_entries`");
      _db.execSQL("DELETE FROM `reminders`");
      _db.execSQL("DELETE FROM `danger_alerts`");
      _db.execSQL("DELETE FROM `user_profile`");
      _db.execSQL("DELETE FROM `vitals_entries`");
      _db.execSQL("DELETE FROM `medical_reports`");
      _db.execSQL("DELETE FROM `registered_mothers`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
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
    _typeConvertersMap.put(HealthDao.class, HealthDao_Impl.getRequiredConverters());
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
  public HealthDao healthDao() {
    if (_healthDao != null) {
      return _healthDao;
    } else {
      synchronized(this) {
        if(_healthDao == null) {
          _healthDao = new HealthDao_Impl(this);
        }
        return _healthDao;
      }
    }
  }
}
