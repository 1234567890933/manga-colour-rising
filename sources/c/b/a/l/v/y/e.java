package c.b.a.l.v.y;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import c.b.a.l.v.n;
import c.b.a.l.v.o;
import c.b.a.l.v.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e<DataT> implements n<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<File, DataT> f2665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n<Uri, DataT> f2666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class<DataT> f2667d;

    public static abstract class a<DataT> implements o<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<DataT> f2669b;

        public a(Context context, Class<DataT> cls) {
            this.f2668a = context;
            this.f2669b = cls;
        }

        @Override // c.b.a.l.v.o
        public final n<Uri, DataT> b(r rVar) {
            return new e(this.f2668a, rVar.b(File.class, this.f2669b), rVar.b(Uri.class, this.f2669b), this.f2669b);
        }
    }

    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    public static final class d<DataT> implements c.b.a.l.t.d<DataT> {
        public static final String[] l = {"_data"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f2670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final n<File, DataT> f2671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final n<Uri, DataT> f2672d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Uri f2673e;
        public final int f;
        public final int g;
        public final c.b.a.l.o h;
        public final Class<DataT> i;
        public volatile boolean j;
        public volatile c.b.a.l.t.d<DataT> k;

        public d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i, int i2, c.b.a.l.o oVar, Class<DataT> cls) {
            this.f2670b = context.getApplicationContext();
            this.f2671c = nVar;
            this.f2672d = nVar2;
            this.f2673e = uri;
            this.f = i;
            this.g = i2;
            this.h = oVar;
            this.i = cls;
        }

        @Override // c.b.a.l.t.d
        public Class<DataT> a() {
            return this.i;
        }

        @Override // c.b.a.l.t.d
        public void b() {
            c.b.a.l.t.d<DataT> dVar = this.k;
            if (dVar != null) {
                dVar.b();
            }
        }

        public final c.b.a.l.t.d<DataT> c() throws Throwable {
            n.a<DataT> aVarA;
            Cursor cursor = null;
            if (Environment.isExternalStorageLegacy()) {
                n<File, DataT> nVar = this.f2671c;
                Uri uri = this.f2673e;
                try {
                    Cursor cursorQuery = this.f2670b.getContentResolver().query(uri, l, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                if (TextUtils.isEmpty(string)) {
                                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                                }
                                File file = new File(string);
                                cursorQuery.close();
                                aVarA = nVar.a(file, this.f, this.g, this.h);
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                aVarA = this.f2672d.a(this.f2670b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0 ? MediaStore.setRequireOriginal(this.f2673e) : this.f2673e, this.f, this.g, this.h);
            }
            if (aVarA != null) {
                return aVarA.f2618c;
            }
            return null;
        }

        @Override // c.b.a.l.t.d
        public void cancel() {
            this.j = true;
            c.b.a.l.t.d<DataT> dVar = this.k;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // c.b.a.l.t.d
        public c.b.a.l.a e() {
            return c.b.a.l.a.LOCAL;
        }

        @Override // c.b.a.l.t.d
        public void f(c.b.a.e eVar, c.b.a.l.t.d.a<? super DataT> aVar) throws Throwable {
            try {
                c.b.a.l.t.d<DataT> dVarC = c();
                if (dVarC == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f2673e));
                    return;
                }
                this.k = dVarC;
                if (this.j) {
                    cancel();
                } else {
                    dVarC.f(eVar, aVar);
                }
            } catch (FileNotFoundException e2) {
                aVar.c(e2);
            }
        }
    }

    public e(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f2664a = context.getApplicationContext();
        this.f2665b = nVar;
        this.f2666c = nVar2;
        this.f2667d = cls;
    }

    @Override // c.b.a.l.v.n
    public n.a a(Uri uri, int i, int i2, c.b.a.l.o oVar) {
        Uri uri2 = uri;
        return new n.a(new c.b.a.q.d(uri2), new d(this.f2664a, this.f2665b, this.f2666c, uri2, i, i2, oVar, this.f2667d));
    }

    @Override // c.b.a.l.v.n
    public boolean b(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && b.v.c.L(uri);
    }
}
