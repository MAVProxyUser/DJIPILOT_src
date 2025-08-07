package dji.thirdparty.ciphersql;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Map;

public interface IBulkCursor extends IInterface {
    public static final int CLOSE_TRANSACTION;
    public static final int COUNT_TRANSACTION;
    public static final int DEACTIVATE_TRANSACTION;
    public static final int DELETE_ROW_TRANSACTION;
    public static final int GET_COLUMN_NAMES_TRANSACTION;
    public static final int GET_CURSOR_WINDOW_TRANSACTION;
    public static final int GET_EXTRAS_TRANSACTION;
    public static final int ON_MOVE_TRANSACTION;
    public static final int REQUERY_TRANSACTION;
    public static final int RESPOND_TRANSACTION;
    public static final int UPDATE_ROWS_TRANSACTION;
    public static final int WANTS_ON_MOVE_TRANSACTION;
    public static final String descriptor;

    void close() throws RemoteException;

    int count() throws RemoteException;

    void deactivate() throws RemoteException;

    boolean deleteRow(int arg1) throws RemoteException;

    String[] getColumnNames() throws RemoteException;

    Bundle getExtras() throws RemoteException;

    boolean getWantsAllOnMoveCalls() throws RemoteException;

    CursorWindow getWindow(int arg1) throws RemoteException;

    void onMove(int arg1) throws RemoteException;

    int requery(IContentObserver arg1, CursorWindow arg2) throws RemoteException;

    Bundle respond(Bundle arg1) throws RemoteException;

    boolean updateRows(Map arg1) throws RemoteException;
}

