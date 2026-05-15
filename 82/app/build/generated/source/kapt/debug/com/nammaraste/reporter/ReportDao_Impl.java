package com.nammaraste.reporter;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Integer;
import java.lang.Long;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class ReportDao_Impl implements ReportDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Report> __insertAdapterOfReport;

  private final EntityDeleteOrUpdateAdapter<Report> __deleteAdapterOfReport;

  private final EntityDeleteOrUpdateAdapter<Report> __updateAdapterOfReport;

  public ReportDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfReport = new EntityInsertAdapter<Report>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `reports` (`id`,`ticket_id`,`user_id`,`issue_type`,`severity`,`description`,`image_path`,`latitude`,`longitude`,`address`,`status`,`timestamp`,`synced`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Report entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTicketId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getTicketId());
        }
        statement.bindLong(3, entity.getUserId());
        if (entity.getIssueType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getIssueType());
        }
        if (entity.getSeverity() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getSeverity());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getDescription());
        }
        if (entity.getImagePath() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getImagePath());
        }
        statement.bindDouble(8, entity.getLatitude());
        statement.bindDouble(9, entity.getLongitude());
        if (entity.getAddress() == null) {
          statement.bindNull(10);
        } else {
          statement.bindText(10, entity.getAddress());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, entity.getStatus());
        }
        statement.bindLong(12, entity.getTimestamp());
        final int _tmp = entity.getSynced() ? 1 : 0;
        statement.bindLong(13, _tmp);
      }
    };
    this.__deleteAdapterOfReport = new EntityDeleteOrUpdateAdapter<Report>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `reports` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Report entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfReport = new EntityDeleteOrUpdateAdapter<Report>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `reports` SET `id` = ?,`ticket_id` = ?,`user_id` = ?,`issue_type` = ?,`severity` = ?,`description` = ?,`image_path` = ?,`latitude` = ?,`longitude` = ?,`address` = ?,`status` = ?,`timestamp` = ?,`synced` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Report entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTicketId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getTicketId());
        }
        statement.bindLong(3, entity.getUserId());
        if (entity.getIssueType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getIssueType());
        }
        if (entity.getSeverity() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getSeverity());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getDescription());
        }
        if (entity.getImagePath() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getImagePath());
        }
        statement.bindDouble(8, entity.getLatitude());
        statement.bindDouble(9, entity.getLongitude());
        if (entity.getAddress() == null) {
          statement.bindNull(10);
        } else {
          statement.bindText(10, entity.getAddress());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, entity.getStatus());
        }
        statement.bindLong(12, entity.getTimestamp());
        final int _tmp = entity.getSynced() ? 1 : 0;
        statement.bindLong(13, _tmp);
        statement.bindLong(14, entity.getId());
      }
    };
  }

  @Override
  public Object insertReport(final Report report, final Continuation<? super Long> $completion) {
    if (report == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfReport.insertAndReturnId(_connection, report);
    }, $completion);
  }

  @Override
  public Object deleteReport(final Report report, final Continuation<? super Unit> $completion) {
    if (report == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfReport.handle(_connection, report);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object updateReport(final Report report, final Continuation<? super Unit> $completion) {
    if (report == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfReport.handle(_connection, report);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public LiveData<List<Report>> getAllReports() {
    final String _sql = "SELECT * FROM reports ORDER BY timestamp DESC";
    return __db.getInvalidationTracker().createLiveData(new String[] {"reports"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfTicketId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ticket_id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "user_id");
        final int _columnIndexOfIssueType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "issue_type");
        final int _columnIndexOfSeverity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "severity");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfImagePath = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "image_path");
        final int _columnIndexOfLatitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "latitude");
        final int _columnIndexOfLongitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "longitude");
        final int _columnIndexOfAddress = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "address");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<Report> _result = new ArrayList<Report>();
        while (_stmt.step()) {
          final Report _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpTicketId;
          if (_stmt.isNull(_columnIndexOfTicketId)) {
            _tmpTicketId = null;
          } else {
            _tmpTicketId = _stmt.getText(_columnIndexOfTicketId);
          }
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final String _tmpIssueType;
          if (_stmt.isNull(_columnIndexOfIssueType)) {
            _tmpIssueType = null;
          } else {
            _tmpIssueType = _stmt.getText(_columnIndexOfIssueType);
          }
          final String _tmpSeverity;
          if (_stmt.isNull(_columnIndexOfSeverity)) {
            _tmpSeverity = null;
          } else {
            _tmpSeverity = _stmt.getText(_columnIndexOfSeverity);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpImagePath;
          if (_stmt.isNull(_columnIndexOfImagePath)) {
            _tmpImagePath = null;
          } else {
            _tmpImagePath = _stmt.getText(_columnIndexOfImagePath);
          }
          final double _tmpLatitude;
          _tmpLatitude = _stmt.getDouble(_columnIndexOfLatitude);
          final double _tmpLongitude;
          _tmpLongitude = _stmt.getDouble(_columnIndexOfLongitude);
          final String _tmpAddress;
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null;
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          final boolean _tmpSynced;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfSynced));
          _tmpSynced = _tmp != 0;
          _item = new Report(_tmpId,_tmpTicketId,_tmpUserId,_tmpIssueType,_tmpSeverity,_tmpDescription,_tmpImagePath,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpTimestamp,_tmpSynced);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public LiveData<Report> getReportByTicketId(final String ticketId) {
    final String _sql = "SELECT * FROM reports WHERE ticket_id = ? LIMIT 1";
    return __db.getInvalidationTracker().createLiveData(new String[] {"reports"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (ticketId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, ticketId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfTicketId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ticket_id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "user_id");
        final int _columnIndexOfIssueType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "issue_type");
        final int _columnIndexOfSeverity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "severity");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfImagePath = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "image_path");
        final int _columnIndexOfLatitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "latitude");
        final int _columnIndexOfLongitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "longitude");
        final int _columnIndexOfAddress = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "address");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final Report _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpTicketId;
          if (_stmt.isNull(_columnIndexOfTicketId)) {
            _tmpTicketId = null;
          } else {
            _tmpTicketId = _stmt.getText(_columnIndexOfTicketId);
          }
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final String _tmpIssueType;
          if (_stmt.isNull(_columnIndexOfIssueType)) {
            _tmpIssueType = null;
          } else {
            _tmpIssueType = _stmt.getText(_columnIndexOfIssueType);
          }
          final String _tmpSeverity;
          if (_stmt.isNull(_columnIndexOfSeverity)) {
            _tmpSeverity = null;
          } else {
            _tmpSeverity = _stmt.getText(_columnIndexOfSeverity);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpImagePath;
          if (_stmt.isNull(_columnIndexOfImagePath)) {
            _tmpImagePath = null;
          } else {
            _tmpImagePath = _stmt.getText(_columnIndexOfImagePath);
          }
          final double _tmpLatitude;
          _tmpLatitude = _stmt.getDouble(_columnIndexOfLatitude);
          final double _tmpLongitude;
          _tmpLongitude = _stmt.getDouble(_columnIndexOfLongitude);
          final String _tmpAddress;
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null;
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          final boolean _tmpSynced;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfSynced));
          _tmpSynced = _tmp != 0;
          _result = new Report(_tmpId,_tmpTicketId,_tmpUserId,_tmpIssueType,_tmpSeverity,_tmpDescription,_tmpImagePath,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpTimestamp,_tmpSynced);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public LiveData<List<Report>> getReportsByStatus(final String status) {
    final String _sql = "SELECT * FROM reports WHERE status = ? ORDER BY timestamp DESC";
    return __db.getInvalidationTracker().createLiveData(new String[] {"reports"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (status == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, status);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfTicketId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ticket_id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "user_id");
        final int _columnIndexOfIssueType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "issue_type");
        final int _columnIndexOfSeverity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "severity");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfImagePath = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "image_path");
        final int _columnIndexOfLatitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "latitude");
        final int _columnIndexOfLongitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "longitude");
        final int _columnIndexOfAddress = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "address");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<Report> _result = new ArrayList<Report>();
        while (_stmt.step()) {
          final Report _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpTicketId;
          if (_stmt.isNull(_columnIndexOfTicketId)) {
            _tmpTicketId = null;
          } else {
            _tmpTicketId = _stmt.getText(_columnIndexOfTicketId);
          }
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final String _tmpIssueType;
          if (_stmt.isNull(_columnIndexOfIssueType)) {
            _tmpIssueType = null;
          } else {
            _tmpIssueType = _stmt.getText(_columnIndexOfIssueType);
          }
          final String _tmpSeverity;
          if (_stmt.isNull(_columnIndexOfSeverity)) {
            _tmpSeverity = null;
          } else {
            _tmpSeverity = _stmt.getText(_columnIndexOfSeverity);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpImagePath;
          if (_stmt.isNull(_columnIndexOfImagePath)) {
            _tmpImagePath = null;
          } else {
            _tmpImagePath = _stmt.getText(_columnIndexOfImagePath);
          }
          final double _tmpLatitude;
          _tmpLatitude = _stmt.getDouble(_columnIndexOfLatitude);
          final double _tmpLongitude;
          _tmpLongitude = _stmt.getDouble(_columnIndexOfLongitude);
          final String _tmpAddress;
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null;
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          final boolean _tmpSynced;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfSynced));
          _tmpSynced = _tmp != 0;
          _item = new Report(_tmpId,_tmpTicketId,_tmpUserId,_tmpIssueType,_tmpSeverity,_tmpDescription,_tmpImagePath,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpTimestamp,_tmpSynced);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public LiveData<List<Report>> getRecentReports(final int limit) {
    final String _sql = "SELECT * FROM reports ORDER BY timestamp DESC LIMIT ?";
    return __db.getInvalidationTracker().createLiveData(new String[] {"reports"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, limit);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfTicketId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "ticket_id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "user_id");
        final int _columnIndexOfIssueType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "issue_type");
        final int _columnIndexOfSeverity = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "severity");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfImagePath = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "image_path");
        final int _columnIndexOfLatitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "latitude");
        final int _columnIndexOfLongitude = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "longitude");
        final int _columnIndexOfAddress = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "address");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final int _columnIndexOfTimestamp = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "timestamp");
        final int _columnIndexOfSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "synced");
        final List<Report> _result = new ArrayList<Report>();
        while (_stmt.step()) {
          final Report _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpTicketId;
          if (_stmt.isNull(_columnIndexOfTicketId)) {
            _tmpTicketId = null;
          } else {
            _tmpTicketId = _stmt.getText(_columnIndexOfTicketId);
          }
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final String _tmpIssueType;
          if (_stmt.isNull(_columnIndexOfIssueType)) {
            _tmpIssueType = null;
          } else {
            _tmpIssueType = _stmt.getText(_columnIndexOfIssueType);
          }
          final String _tmpSeverity;
          if (_stmt.isNull(_columnIndexOfSeverity)) {
            _tmpSeverity = null;
          } else {
            _tmpSeverity = _stmt.getText(_columnIndexOfSeverity);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpImagePath;
          if (_stmt.isNull(_columnIndexOfImagePath)) {
            _tmpImagePath = null;
          } else {
            _tmpImagePath = _stmt.getText(_columnIndexOfImagePath);
          }
          final double _tmpLatitude;
          _tmpLatitude = _stmt.getDouble(_columnIndexOfLatitude);
          final double _tmpLongitude;
          _tmpLongitude = _stmt.getDouble(_columnIndexOfLongitude);
          final String _tmpAddress;
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null;
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          final long _tmpTimestamp;
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp);
          final boolean _tmpSynced;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfSynced));
          _tmpSynced = _tmp != 0;
          _item = new Report(_tmpId,_tmpTicketId,_tmpUserId,_tmpIssueType,_tmpSeverity,_tmpDescription,_tmpImagePath,_tmpLatitude,_tmpLongitude,_tmpAddress,_tmpStatus,_tmpTimestamp,_tmpSynced);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public LiveData<Integer> getTotalReportsCount() {
    final String _sql = "SELECT COUNT(*) FROM reports";
    return __db.getInvalidationTracker().createLiveData(new String[] {"reports"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public LiveData<Integer> getReportsCountByStatus(final String status) {
    final String _sql = "SELECT COUNT(*) FROM reports WHERE status = ?";
    return __db.getInvalidationTracker().createLiveData(new String[] {"reports"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (status == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, status);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
