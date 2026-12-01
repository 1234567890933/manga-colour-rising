package c.b.a.l.v;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class k implements n<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2606a;

    public static final class a implements o<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2607a;

        public a(Context context) {
            this.f2607a = context;
        }

        @Override // c.b.a.l.v.o
        public n<Uri, File> b(r rVar) {
            return new k(this.f2607a);
        }
    }

    public static class b implements c.b.a.l.t.d<File> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String[] f2608d = {"_data"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f2609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f2610c;

        public b(Context context, Uri uri) {
            this.f2609b = context;
            this.f2610c = uri;
        }

        @Override // c.b.a.l.t.d
        public Class<File> a() {
            return File.class;
        }

        @Override // c.b.a.l.t.d
        public void b() {
        }

        @Override // c.b.a.l.t.d
        public void cancel() {
        }

        @Override // c.b.a.l.t.d
        public c.b.a.l.a e() {
            return c.b.a.l.a.LOCAL;
        }

        @Override // c.b.a.l.t.d
        public void f(c.b.a.e eVar, c.b.a.l.t.d.a<? super File> aVar) {
            Cursor cursorQuery = this.f2609b.getContentResolver().query(this.f2610c, f2608d, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.d(new File(string));
                return;
            }
            StringBuilder sbJ = c.a.a.a.a.j("Failed to find file path for: ");
            sbJ.append(this.f2610c);
            aVar.c(new FileNotFoundException(sbJ.toString()));
        }
    }

    public k(Context context) {
        this.f2606a = context;
    }

    @Override // c.b.a.l.v.n
    public n.a<File> a(Uri uri, int i, int i2, c.b.a.l.o oVar) {
        Uri uri2 = uri;
        return new n.a<>(new c.b.a.q.d(uri2), new b(this.f2606a, uri2));
    }

    @Override // c.b.a.l.v.n
    public boolean b(Uri uri) {
        return b.v.c.L(uri);
    }
}
