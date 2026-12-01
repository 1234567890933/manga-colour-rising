package c.d.b.a.e.d;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import c.d.b.a.e.a.wh1;
import java.util.HashMap;
import java.util.TreeMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements b2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c2 f8909c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Context f8910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ContentObserver f8911b;

    public c2() {
        this.f8910a = null;
        this.f8911b = null;
    }

    public c2(Context context) {
        this.f8910a = context;
        f2 f2Var = new f2();
        this.f8911b = f2Var;
        context.getContentResolver().registerContentObserver(u1.f9190a, true, f2Var);
    }

    public static c2 a(Context context) {
        c2 c2Var;
        synchronized (c2.class) {
            if (f8909c == null) {
                f8909c = b.i.b.e.g(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new c2(context) : new c2();
            }
            c2Var = f8909c;
        }
        return c2Var;
    }

    @Override // c.d.b.a.e.d.b2
    public final Object g(final String str) {
        if (this.f8910a == null) {
            return null;
        }
        try {
            return (String) wh1.y(new d2(this, str) { // from class: c.d.b.a.e.d.g2

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final c2 f8970a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f8971b;

                {
                    this.f8970a = this;
                    this.f8971b = str;
                }

                @Override // c.d.b.a.e.d.d2
                public final Object zza() {
                    String str2;
                    String str3;
                    c2 c2Var = this.f8970a;
                    String str4 = this.f8971b;
                    ContentResolver contentResolver = c2Var.f8910a.getContentResolver();
                    Uri uri = u1.f9190a;
                    synchronized (u1.class) {
                        if (u1.f == null) {
                            u1.f9194e.set(false);
                            u1.f = new HashMap<>();
                            u1.k = new Object();
                            u1.l = false;
                            contentResolver.registerContentObserver(u1.f9190a, true, new t1());
                        } else if (u1.f9194e.getAndSet(false)) {
                            u1.f.clear();
                            u1.g.clear();
                            u1.h.clear();
                            u1.i.clear();
                            u1.j.clear();
                            u1.k = new Object();
                            u1.l = false;
                        }
                        Object obj = u1.k;
                        str2 = null;
                        if (u1.f.containsKey(str4)) {
                            str3 = u1.f.get(str4);
                            if (str3 != null) {
                                str2 = str3;
                            }
                        } else {
                            String[] strArr = u1.m;
                            int length = strArr.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    Cursor cursorQuery = contentResolver.query(u1.f9190a, null, null, new String[]{str4}, null);
                                    if (cursorQuery != null) {
                                        try {
                                            if (cursorQuery.moveToFirst()) {
                                                String string = cursorQuery.getString(1);
                                                if (string != null && string.equals(null)) {
                                                    string = null;
                                                }
                                                u1.a(obj, str4, string);
                                                if (string != null) {
                                                    str2 = string;
                                                }
                                            } else {
                                                u1.a(obj, str4, null);
                                            }
                                        } finally {
                                            cursorQuery.close();
                                        }
                                    } else if (cursorQuery != null) {
                                    }
                                } else if (!str4.startsWith(strArr[i])) {
                                    i++;
                                } else if (!u1.l || u1.f.isEmpty()) {
                                    String[] strArr2 = u1.m;
                                    HashMap<String, String> map = u1.f;
                                    Cursor cursorQuery2 = contentResolver.query(u1.f9191b, null, null, strArr2, null);
                                    TreeMap treeMap = new TreeMap();
                                    if (cursorQuery2 != null) {
                                        while (cursorQuery2.moveToNext()) {
                                            try {
                                                treeMap.put(cursorQuery2.getString(0), cursorQuery2.getString(1));
                                            } catch (Throwable th) {
                                                cursorQuery2.close();
                                                throw th;
                                            }
                                        }
                                        cursorQuery2.close();
                                    }
                                    map.putAll(treeMap);
                                    u1.l = true;
                                    if (u1.f.containsKey(str4) && (str3 = u1.f.get(str4)) != null) {
                                        break;
                                    }
                                }
                            }
                            str2 = str3;
                        }
                    }
                    return str2;
                }
            });
        } catch (IllegalStateException | SecurityException e2) {
            String strValueOf = String.valueOf(str);
            Log.e("GservicesLoader", strValueOf.length() != 0 ? "Unable to read GServices for: ".concat(strValueOf) : new String("Unable to read GServices for: "), e2);
            return null;
        }
    }
}
