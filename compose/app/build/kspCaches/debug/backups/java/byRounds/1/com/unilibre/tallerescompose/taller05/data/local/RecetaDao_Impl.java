package com.unilibre.tallerescompose.taller05.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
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
public final class RecetaDao_Impl implements RecetaDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<RecetaEntity> __insertionAdapterOfRecetaEntity;

  private final EntityDeletionOrUpdateAdapter<RecetaEntity> __deletionAdapterOfRecetaEntity;

  public RecetaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRecetaEntity = new EntityInsertionAdapter<RecetaEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `recetas_favoritas` (`id`,`nombre`,`tiempoMinutos`,`dificultad`,`pasosJson`,`calorias`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RecetaEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNombre());
        statement.bindLong(3, entity.getTiempoMinutos());
        statement.bindString(4, entity.getDificultad());
        statement.bindString(5, entity.getPasosJson());
        statement.bindLong(6, entity.getCalorias());
      }
    };
    this.__deletionAdapterOfRecetaEntity = new EntityDeletionOrUpdateAdapter<RecetaEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `recetas_favoritas` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RecetaEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insertar(final RecetaEntity r, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfRecetaEntity.insert(r);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object eliminar(final RecetaEntity r, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfRecetaEntity.handle(r);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<RecetaEntity>> getAll() {
    final String _sql = "SELECT * FROM recetas_favoritas ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"recetas_favoritas"}, new Callable<List<RecetaEntity>>() {
      @Override
      @NonNull
      public List<RecetaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
          final int _cursorIndexOfTiempoMinutos = CursorUtil.getColumnIndexOrThrow(_cursor, "tiempoMinutos");
          final int _cursorIndexOfDificultad = CursorUtil.getColumnIndexOrThrow(_cursor, "dificultad");
          final int _cursorIndexOfPasosJson = CursorUtil.getColumnIndexOrThrow(_cursor, "pasosJson");
          final int _cursorIndexOfCalorias = CursorUtil.getColumnIndexOrThrow(_cursor, "calorias");
          final List<RecetaEntity> _result = new ArrayList<RecetaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RecetaEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNombre;
            _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            final int _tmpTiempoMinutos;
            _tmpTiempoMinutos = _cursor.getInt(_cursorIndexOfTiempoMinutos);
            final String _tmpDificultad;
            _tmpDificultad = _cursor.getString(_cursorIndexOfDificultad);
            final String _tmpPasosJson;
            _tmpPasosJson = _cursor.getString(_cursorIndexOfPasosJson);
            final int _tmpCalorias;
            _tmpCalorias = _cursor.getInt(_cursorIndexOfCalorias);
            _item = new RecetaEntity(_tmpId,_tmpNombre,_tmpTiempoMinutos,_tmpDificultad,_tmpPasosJson,_tmpCalorias);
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
