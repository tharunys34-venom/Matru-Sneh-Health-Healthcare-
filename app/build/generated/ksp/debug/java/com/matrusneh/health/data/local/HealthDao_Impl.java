package com.matrusneh.health.data.local;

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
import java.lang.Class;
import java.lang.Exception;
import java.lang.Float;
import java.lang.Integer;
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
public final class HealthDao_Impl implements HealthDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<KickEntry> __insertionAdapterOfKickEntry;

  private final EntityInsertionAdapter<NutritionEntry> __insertionAdapterOfNutritionEntry;

  private final EntityInsertionAdapter<Reminder> __insertionAdapterOfReminder;

  private final EntityInsertionAdapter<DangerAlert> __insertionAdapterOfDangerAlert;

  private final EntityInsertionAdapter<VitalsEntry> __insertionAdapterOfVitalsEntry;

  private final EntityInsertionAdapter<MedicalReport> __insertionAdapterOfMedicalReport;

  private final EntityInsertionAdapter<RegisteredMother> __insertionAdapterOfRegisteredMother;

  private final EntityInsertionAdapter<UserProfile> __insertionAdapterOfUserProfile;

  private final SharedSQLiteStatement __preparedStmtOfDeleteUserProfile;

  public HealthDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfKickEntry = new EntityInsertionAdapter<KickEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `kick_entries` (`id`,`timestamp`,`count`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final KickEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindLong(3, entity.getCount());
      }
    };
    this.__insertionAdapterOfNutritionEntry = new EntityInsertionAdapter<NutritionEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `nutrition_entries` (`id`,`date`,`foodName`,`completed`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final NutritionEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getDate());
        statement.bindString(3, entity.getFoodName());
        final int _tmp = entity.getCompleted() ? 1 : 0;
        statement.bindLong(4, _tmp);
      }
    };
    this.__insertionAdapterOfReminder = new EntityInsertionAdapter<Reminder>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `reminders` (`id`,`title`,`dateTime`,`type`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Reminder entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindLong(3, entity.getDateTime());
        statement.bindString(4, entity.getType());
      }
    };
    this.__insertionAdapterOfDangerAlert = new EntityInsertionAdapter<DangerAlert>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `danger_alerts` (`id`,`symptom`,`severity`,`timestamp`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DangerAlert entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getSymptom());
        statement.bindString(3, entity.getSeverity());
        statement.bindLong(4, entity.getTimestamp());
      }
    };
    this.__insertionAdapterOfVitalsEntry = new EntityInsertionAdapter<VitalsEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `vitals_entries` (`id`,`timestamp`,`weight`,`sysBp`,`diaBp`,`pulse`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VitalsEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        if (entity.getWeight() == null) {
          statement.bindNull(3);
        } else {
          statement.bindDouble(3, entity.getWeight());
        }
        if (entity.getSysBp() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getSysBp());
        }
        if (entity.getDiaBp() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getDiaBp());
        }
        if (entity.getPulse() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getPulse());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNotes());
        }
      }
    };
    this.__insertionAdapterOfMedicalReport = new EntityInsertionAdapter<MedicalReport>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `medical_reports` (`id`,`patientId`,`title`,`timestamp`,`fileUri`,`category`,`doctorNotes`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MedicalReport entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getPatientId());
        statement.bindString(3, entity.getTitle());
        statement.bindLong(4, entity.getTimestamp());
        statement.bindString(5, entity.getFileUri());
        statement.bindString(6, entity.getCategory());
        if (entity.getDoctorNotes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getDoctorNotes());
        }
      }
    };
    this.__insertionAdapterOfRegisteredMother = new EntityInsertionAdapter<RegisteredMother>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `registered_mothers` (`id`,`name`,`week`,`status`,`lastUpdate`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RegisteredMother entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindLong(3, entity.getWeek());
        statement.bindString(4, entity.getStatus());
        statement.bindLong(5, entity.getLastUpdate());
      }
    };
    this.__insertionAdapterOfUserProfile = new EntityInsertionAdapter<UserProfile>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `user_profile` (`id`,`name`,`role`,`pregnancyStartDate`,`edd`,`preferredLanguage`,`doctorId`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserProfile entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getRole());
        if (entity.getPregnancyStartDate() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getPregnancyStartDate());
        }
        if (entity.getEdd() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getEdd());
        }
        statement.bindString(6, entity.getPreferredLanguage());
        if (entity.getDoctorId() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getDoctorId());
        }
      }
    };
    this.__preparedStmtOfDeleteUserProfile = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM user_profile WHERE id = 1";
        return _query;
      }
    };
  }

  @Override
  public Object insertKick(final KickEntry entry, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfKickEntry.insert(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertNutrition(final NutritionEntry entry,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfNutritionEntry.insert(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertReminder(final Reminder reminder,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfReminder.insert(reminder);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertDangerAlert(final DangerAlert alert,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDangerAlert.insert(alert);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertVitals(final VitalsEntry vitals,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfVitalsEntry.insert(vitals);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertReport(final MedicalReport report,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfMedicalReport.insert(report);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertRegisteredMother(final RegisteredMother mother,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfRegisteredMother.insert(mother);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object saveUserProfile(final UserProfile profile,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserProfile.insert(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteUserProfile(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteUserProfile.acquire();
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
          __preparedStmtOfDeleteUserProfile.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<KickEntry>> getAllKicks() {
    final String _sql = "SELECT * FROM kick_entries ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"kick_entries"}, new Callable<List<KickEntry>>() {
      @Override
      @NonNull
      public List<KickEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfCount = CursorUtil.getColumnIndexOrThrow(_cursor, "count");
          final List<KickEntry> _result = new ArrayList<KickEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final KickEntry _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpCount;
            _tmpCount = _cursor.getInt(_cursorIndexOfCount);
            _item = new KickEntry(_tmpId,_tmpTimestamp,_tmpCount);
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
  public Flow<List<NutritionEntry>> getNutritionByDate(final String date) {
    final String _sql = "SELECT * FROM nutrition_entries WHERE date = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, date);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"nutrition_entries"}, new Callable<List<NutritionEntry>>() {
      @Override
      @NonNull
      public List<NutritionEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfFoodName = CursorUtil.getColumnIndexOrThrow(_cursor, "foodName");
          final int _cursorIndexOfCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "completed");
          final List<NutritionEntry> _result = new ArrayList<NutritionEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final NutritionEntry _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final String _tmpFoodName;
            _tmpFoodName = _cursor.getString(_cursorIndexOfFoodName);
            final boolean _tmpCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfCompleted);
            _tmpCompleted = _tmp != 0;
            _item = new NutritionEntry(_tmpId,_tmpDate,_tmpFoodName,_tmpCompleted);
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
  public Flow<List<Reminder>> getAllReminders() {
    final String _sql = "SELECT * FROM reminders ORDER BY dateTime ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reminders"}, new Callable<List<Reminder>>() {
      @Override
      @NonNull
      public List<Reminder> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTime");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final List<Reminder> _result = new ArrayList<Reminder>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Reminder _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final long _tmpDateTime;
            _tmpDateTime = _cursor.getLong(_cursorIndexOfDateTime);
            final String _tmpType;
            _tmpType = _cursor.getString(_cursorIndexOfType);
            _item = new Reminder(_tmpId,_tmpTitle,_tmpDateTime,_tmpType);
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
  public Flow<List<VitalsEntry>> getAllVitals() {
    final String _sql = "SELECT * FROM vitals_entries ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"vitals_entries"}, new Callable<List<VitalsEntry>>() {
      @Override
      @NonNull
      public List<VitalsEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfSysBp = CursorUtil.getColumnIndexOrThrow(_cursor, "sysBp");
          final int _cursorIndexOfDiaBp = CursorUtil.getColumnIndexOrThrow(_cursor, "diaBp");
          final int _cursorIndexOfPulse = CursorUtil.getColumnIndexOrThrow(_cursor, "pulse");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<VitalsEntry> _result = new ArrayList<VitalsEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VitalsEntry _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final Float _tmpWeight;
            if (_cursor.isNull(_cursorIndexOfWeight)) {
              _tmpWeight = null;
            } else {
              _tmpWeight = _cursor.getFloat(_cursorIndexOfWeight);
            }
            final Integer _tmpSysBp;
            if (_cursor.isNull(_cursorIndexOfSysBp)) {
              _tmpSysBp = null;
            } else {
              _tmpSysBp = _cursor.getInt(_cursorIndexOfSysBp);
            }
            final Integer _tmpDiaBp;
            if (_cursor.isNull(_cursorIndexOfDiaBp)) {
              _tmpDiaBp = null;
            } else {
              _tmpDiaBp = _cursor.getInt(_cursorIndexOfDiaBp);
            }
            final Integer _tmpPulse;
            if (_cursor.isNull(_cursorIndexOfPulse)) {
              _tmpPulse = null;
            } else {
              _tmpPulse = _cursor.getInt(_cursorIndexOfPulse);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new VitalsEntry(_tmpId,_tmpTimestamp,_tmpWeight,_tmpSysBp,_tmpDiaBp,_tmpPulse,_tmpNotes);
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
  public Flow<List<MedicalReport>> getAllReports() {
    final String _sql = "SELECT * FROM medical_reports ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"medical_reports"}, new Callable<List<MedicalReport>>() {
      @Override
      @NonNull
      public List<MedicalReport> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPatientId = CursorUtil.getColumnIndexOrThrow(_cursor, "patientId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfFileUri = CursorUtil.getColumnIndexOrThrow(_cursor, "fileUri");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfDoctorNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "doctorNotes");
          final List<MedicalReport> _result = new ArrayList<MedicalReport>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MedicalReport _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpPatientId;
            _tmpPatientId = _cursor.getString(_cursorIndexOfPatientId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpFileUri;
            _tmpFileUri = _cursor.getString(_cursorIndexOfFileUri);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpDoctorNotes;
            if (_cursor.isNull(_cursorIndexOfDoctorNotes)) {
              _tmpDoctorNotes = null;
            } else {
              _tmpDoctorNotes = _cursor.getString(_cursorIndexOfDoctorNotes);
            }
            _item = new MedicalReport(_tmpId,_tmpPatientId,_tmpTitle,_tmpTimestamp,_tmpFileUri,_tmpCategory,_tmpDoctorNotes);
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
  public Flow<List<RegisteredMother>> getAllRegisteredMothers() {
    final String _sql = "SELECT * FROM registered_mothers ORDER BY lastUpdate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"registered_mothers"}, new Callable<List<RegisteredMother>>() {
      @Override
      @NonNull
      public List<RegisteredMother> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "week");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfLastUpdate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdate");
          final List<RegisteredMother> _result = new ArrayList<RegisteredMother>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RegisteredMother _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final int _tmpWeek;
            _tmpWeek = _cursor.getInt(_cursorIndexOfWeek);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final long _tmpLastUpdate;
            _tmpLastUpdate = _cursor.getLong(_cursorIndexOfLastUpdate);
            _item = new RegisteredMother(_tmpId,_tmpName,_tmpWeek,_tmpStatus,_tmpLastUpdate);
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
  public Flow<UserProfile> getUserProfile() {
    final String _sql = "SELECT * FROM user_profile WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"user_profile"}, new Callable<UserProfile>() {
      @Override
      @Nullable
      public UserProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfPregnancyStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "pregnancyStartDate");
          final int _cursorIndexOfEdd = CursorUtil.getColumnIndexOrThrow(_cursor, "edd");
          final int _cursorIndexOfPreferredLanguage = CursorUtil.getColumnIndexOrThrow(_cursor, "preferredLanguage");
          final int _cursorIndexOfDoctorId = CursorUtil.getColumnIndexOrThrow(_cursor, "doctorId");
          final UserProfile _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpRole;
            _tmpRole = _cursor.getString(_cursorIndexOfRole);
            final Long _tmpPregnancyStartDate;
            if (_cursor.isNull(_cursorIndexOfPregnancyStartDate)) {
              _tmpPregnancyStartDate = null;
            } else {
              _tmpPregnancyStartDate = _cursor.getLong(_cursorIndexOfPregnancyStartDate);
            }
            final Long _tmpEdd;
            if (_cursor.isNull(_cursorIndexOfEdd)) {
              _tmpEdd = null;
            } else {
              _tmpEdd = _cursor.getLong(_cursorIndexOfEdd);
            }
            final String _tmpPreferredLanguage;
            _tmpPreferredLanguage = _cursor.getString(_cursorIndexOfPreferredLanguage);
            final String _tmpDoctorId;
            if (_cursor.isNull(_cursorIndexOfDoctorId)) {
              _tmpDoctorId = null;
            } else {
              _tmpDoctorId = _cursor.getString(_cursorIndexOfDoctorId);
            }
            _result = new UserProfile(_tmpId,_tmpName,_tmpRole,_tmpPregnancyStartDate,_tmpEdd,_tmpPreferredLanguage,_tmpDoctorId);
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
