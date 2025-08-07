package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class SimpleCursorAdapter extends ResourceCursorAdapter {
    public interface CursorToStringConverter {
        CharSequence convertToString(Cursor arg1);
    }

    public interface ViewBinder {
        boolean setViewValue(View arg1, Cursor arg2, int arg3);
    }

    protected int[] adm;
    protected int[] adn;
    private int ado;
    private CursorToStringConverter adp;
    private ViewBinder adq;
    String[] adr;

    public SimpleCursorAdapter(Context context0, int v, Cursor cursor0, String[] arr_s, int[] arr_v) {
    }

    public SimpleCursorAdapter(Context context0, int v, Cursor cursor0, String[] arr_s, int[] arr_v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cursor cursor0, String[] arr_s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CursorToStringConverter simpleCursorAdapter$CursorToStringConverter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewBinder simpleCursorAdapter$ViewBinder0) {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public void bindView(View view0, Context context0, Cursor cursor0) {
    }

    public void changeCursorAndColumns(Cursor cursor0, String[] arr_s, int[] arr_v) {
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public CharSequence convertToString(Cursor cursor0) {
    }

    public int getStringConversionColumn() {
        return this.ado;
    }

    public ViewBinder iL() {
    }

    public CursorToStringConverter iM() {
    }

    public void setStringConversionColumn(int v) {
    }

    public void setViewImage(ImageView imageView0, String s) {
        try {
            imageView0.setImageResource(Integer.parseInt(s));
        }
        catch(NumberFormatException unused_ex) {
            imageView0.setImageURI(Uri.parse(s));
        }
    }

    public void setViewText(TextView textView0, String s) {
        textView0.setText(s);
    }

    @Override  // androidx.cursoradapter.widget.CursorAdapter
    public Cursor swapCursor(Cursor cursor0) {
    }
}

