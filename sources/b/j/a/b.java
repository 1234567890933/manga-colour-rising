package b.j.a;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import b.b.i.t0;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b extends Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f1612a;

    public interface a {
    }

    public b(a aVar) {
        this.f1612a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return ((t0) this.f1612a).c((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorI;
        t0 t0Var = (t0) this.f1612a;
        Objects.requireNonNull(t0Var);
        String string = charSequence == null ? "" : charSequence.toString();
        if (t0Var.m.getVisibility() == 0 && t0Var.m.getWindowVisibility() == 0) {
            try {
                cursorI = t0Var.i(t0Var.n, string, 50);
                if (cursorI != null) {
                    cursorI.getCount();
                } else {
                    cursorI = null;
                }
            } catch (RuntimeException e2) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e2);
            }
        } else {
            cursorI = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorI != null) {
            filterResults.count = cursorI.getCount();
            filterResults.values = cursorI;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        a aVar = this.f1612a;
        Cursor cursor = ((b.j.a.a) aVar).f1608d;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((t0) aVar).b((Cursor) obj);
    }
}
