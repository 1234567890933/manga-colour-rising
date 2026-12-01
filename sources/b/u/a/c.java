package b.u.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.Closeable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public interface c extends Closeable {

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2097a;

        public a(int i) {
            this.f2097a = i;
        }

        public final void a(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e2) {
                Log.w("SupportSQLite", "delete failed: ", e2);
            }
        }

        public abstract void b(b.u.a.b bVar, int i, int i2);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f2100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2101d;

        public b(Context context, String str, a aVar, boolean z) {
            this.f2098a = context;
            this.f2099b = str;
            this.f2100c = aVar;
            this.f2101d = z;
        }
    }

    /* JADX INFO: renamed from: b.u.a.c$c, reason: collision with other inner class name */
    public interface InterfaceC0045c {
        c a(b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    b.u.a.b e();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z);
}
