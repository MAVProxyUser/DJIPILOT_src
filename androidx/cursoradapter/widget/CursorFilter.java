package androidx.cursoradapter.widget;

import android.database.Cursor;
import android.widget.Filter.FilterResults;
import android.widget.Filter;

class CursorFilter extends Filter {
    interface CursorFilterClient {
        void changeCursor(Cursor arg1);

        CharSequence convertToString(Cursor arg1);

        Cursor getCursor();

        Cursor runQueryOnBackgroundThread(CharSequence arg1);
    }

    CursorFilterClient adj;

    CursorFilter(CursorFilterClient cursorFilter$CursorFilterClient0) {
    }

    @Override  // android.widget.Filter
    public CharSequence convertResultToString(Object object0) {
    }

    @Override  // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence0) {
    }

    @Override  // android.widget.Filter
    protected void publishResults(CharSequence charSequence0, Filter.FilterResults filter$FilterResults0) {
    }
}

