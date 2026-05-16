package com.nammakathey.app.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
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
public final class ProgressDao_Impl implements ProgressDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<HeroProgressEntity> __insertionAdapterOfHeroProgressEntity;

  public ProgressDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfHeroProgressEntity = new EntityInsertionAdapter<HeroProgressEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `hero_progress` (`heroId`,`completed`,`bestScore`,`xpEarned`,`badge`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final HeroProgressEntity entity) {
        statement.bindString(1, entity.getHeroId());
        final int _tmp = entity.getCompleted() ? 1 : 0;
        statement.bindLong(2, _tmp);
        statement.bindLong(3, entity.getBestScore());
        statement.bindLong(4, entity.getXpEarned());
        if (entity.getBadge() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getBadge());
        }
      }
    };
  }

  @Override
  public Object upsert(final HeroProgressEntity progress,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfHeroProgressEntity.insert(progress);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<HeroProgressEntity>> observeAll() {
    final String _sql = "SELECT * FROM hero_progress";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"hero_progress"}, new Callable<List<HeroProgressEntity>>() {
      @Override
      @NonNull
      public List<HeroProgressEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfHeroId = CursorUtil.getColumnIndexOrThrow(_cursor, "heroId");
          final int _cursorIndexOfCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "completed");
          final int _cursorIndexOfBestScore = CursorUtil.getColumnIndexOrThrow(_cursor, "bestScore");
          final int _cursorIndexOfXpEarned = CursorUtil.getColumnIndexOrThrow(_cursor, "xpEarned");
          final int _cursorIndexOfBadge = CursorUtil.getColumnIndexOrThrow(_cursor, "badge");
          final List<HeroProgressEntity> _result = new ArrayList<HeroProgressEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final HeroProgressEntity _item;
            final String _tmpHeroId;
            _tmpHeroId = _cursor.getString(_cursorIndexOfHeroId);
            final boolean _tmpCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfCompleted);
            _tmpCompleted = _tmp != 0;
            final int _tmpBestScore;
            _tmpBestScore = _cursor.getInt(_cursorIndexOfBestScore);
            final int _tmpXpEarned;
            _tmpXpEarned = _cursor.getInt(_cursorIndexOfXpEarned);
            final String _tmpBadge;
            if (_cursor.isNull(_cursorIndexOfBadge)) {
              _tmpBadge = null;
            } else {
              _tmpBadge = _cursor.getString(_cursorIndexOfBadge);
            }
            _item = new HeroProgressEntity(_tmpHeroId,_tmpCompleted,_tmpBestScore,_tmpXpEarned,_tmpBadge);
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
