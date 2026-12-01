package c.d.b.a.e.d;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import c.d.b.a.e.a.wh1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class y1 implements b2 {
    public static final Map<Uri, y1> g = new b.f.a();
    public static final String[] h = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f9242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f9243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ContentObserver f9244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f9245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Map<String, String> f9246e;
    public final List<z1> f;

    public y1(ContentResolver contentResolver, Uri uri) {
        a2 a2Var = new a2(this);
        this.f9244c = a2Var;
        this.f9245d = new Object();
        this.f = new ArrayList();
        Objects.requireNonNull(contentResolver);
        Objects.requireNonNull(uri);
        this.f9242a = contentResolver;
        this.f9243b = uri;
        contentResolver.registerContentObserver(uri, false, a2Var);
    }

    public static y1 a(ContentResolver contentResolver, Uri uri) {
        y1 y1Var;
        synchronized (y1.class) {
            Object obj = g;
            y1Var = (y1) ((b.f.h) obj).get(uri);
            if (y1Var == null) {
                try {
                    y1 y1Var2 = new y1(contentResolver, uri);
                    try {
                        ((b.f.h) obj).put(uri, y1Var2);
                    } catch (SecurityException unused) {
                    }
                    y1Var = y1Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return y1Var;
    }

    public static synchronized void c() {
        Object obj = g;
        synchronized (y1.class) {
            for (y1 y1Var : (b.f.g.e) ((b.f.a) obj).values()) {
                y1Var.f9242a.unregisterContentObserver(y1Var.f9244c);
            }
            ((b.f.h) obj).clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map<String, String> b() {
        ?? r0;
        Map<String, String> map;
        Map<String, String> map2 = this.f9246e;
        ?? r1 = map2;
        if (map2 == null) {
            synchronized (this.f9245d) {
                Map<String, String> map3 = this.f9246e;
                r0 = map3;
                if (map3 == null) {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) wh1.y(new d2(this) { // from class: c.d.b.a.e.d.x1

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final y1 f9231a;

                                {
                                    this.f9231a = this;
                                }

                                @Override // c.d.b.a.e.d.d2
                                public final Object zza() {
                                    y1 y1Var = this.f9231a;
                                    Cursor cursorQuery = y1Var.f9242a.query(y1Var.f9243b, y1.h, null, null, null);
                                    if (cursorQuery == null) {
                                        return Collections.emptyMap();
                                    }
                                    try {
                                        int count = cursorQuery.getCount();
                                        if (count == 0) {
                                            return Collections.emptyMap();
                                        }
                                        Map aVar = count <= 256 ? new b.f.a(count) : new HashMap(count, 1.0f);
                                        while (cursorQuery.moveToNext()) {
                                            aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
                                        }
                                        return aVar;
                                    } finally {
                                        cursorQuery.close();
                                    }
                                }
                            });
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            throw th;
                        }
                    } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                        Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        map = null;
                    }
                    this.f9246e = map;
                    AllowThreadDiskReads = map;
                    r0 = AllowThreadDiskReads;
                }
            }
            r1 = r0;
        }
        return r1 != 0 ? r1 : Collections.emptyMap();
    }

    @Override // c.d.b.a.e.d.b2
    public final /* synthetic */ Object g(String str) {
        return b().get(str);
    }
}
