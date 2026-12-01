package b.s;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static final String[] k = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f2016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, Set<String>> f2017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f2018d;
    public volatile b.u.a.f.f g;
    public b h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicBoolean f2019e = new AtomicBoolean(false);
    public volatile boolean f = false;

    @SuppressLint({"RestrictedApi"})
    public final b.c.a.b.b<c, d> i = new b.c.a.b.b<>();
    public Runnable j = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, Integer> f2015a = new HashMap<>();

    public class a implements Runnable {
        public a() {
        }

        public final Set<Integer> a() {
            HashSet hashSet = new HashSet();
            Cursor cursorJ = e.this.f2018d.j(new b.u.a.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null);
            while (cursorJ.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(cursorJ.getInt(0)));
                } catch (Throwable th) {
                    cursorJ.close();
                    throw th;
                }
            }
            cursorJ.close();
            if (!hashSet.isEmpty()) {
                e.this.g.a();
            }
            return hashSet;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Set] */
        /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
        /* JADX WARN: Type inference failed for: r5v9 */
        @Override // java.lang.Runnable
        public void run() {
            ?? A;
            ReentrantReadWriteLock.ReadLock lock = e.this.f2018d.h.readLock();
            try {
                try {
                    lock.lock();
                    if (!e.this.a()) {
                        lock.unlock();
                        return;
                    }
                    if (!e.this.f2019e.compareAndSet(true, false)) {
                        lock.unlock();
                        return;
                    }
                    if (e.this.f2018d.h()) {
                        lock.unlock();
                        return;
                    }
                    f fVar = e.this.f2018d;
                    A = fVar.f;
                    if (A != 0) {
                        try {
                            b.u.a.b bVarE = fVar.f2032c.e();
                            ((b.u.a.f.a) bVarE).f2103b.beginTransaction();
                            try {
                                Set<Integer> setA = a();
                                try {
                                    ((b.u.a.f.a) bVarE).f2103b.setTransactionSuccessful();
                                    ((b.u.a.f.a) bVarE).f2103b.endTransaction();
                                    A = setA;
                                } catch (Throwable th) {
                                    th = th;
                                    ((b.u.a.f.a) bVarE).f2103b.endTransaction();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                        } catch (IllegalStateException e3) {
                            e = e3;
                            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                        }
                    } else {
                        A = a();
                    }
                    lock.unlock();
                    if (A != 0 || A.isEmpty()) {
                    }
                    synchronized (e.this.i) {
                        Iterator<Map.Entry<c, d>> it = e.this.i.iterator();
                        while (true) {
                            b.c.a.b.b.e eVar = (b.c.a.b.b.e) it;
                            if (eVar.hasNext()) {
                                d dVar = (d) ((Map.Entry) eVar.next()).getValue();
                                int length = dVar.f2026a.length;
                                Set<String> hashSet = null;
                                for (int i = 0; i < length; i++) {
                                    if (A.contains(Integer.valueOf(dVar.f2026a[i]))) {
                                        if (length == 1) {
                                            hashSet = dVar.f2029d;
                                        } else {
                                            if (hashSet == null) {
                                                hashSet = new HashSet<>(length);
                                            }
                                            hashSet.add(dVar.f2027b[i]);
                                        }
                                    }
                                }
                                if (hashSet != null) {
                                    dVar.f2028c.a(hashSet);
                                }
                            }
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    lock.unlock();
                    throw th3;
                }
            } catch (SQLiteException | IllegalStateException e4) {
                e = e4;
                A = 0;
            }
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
            lock.unlock();
            if (A != 0) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f2021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f2022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f2023c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2024d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2025e;

        public b(int i) {
            long[] jArr = new long[i];
            this.f2021a = jArr;
            boolean[] zArr = new boolean[i];
            this.f2022b = zArr;
            this.f2023c = new int[i];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        public int[] a() {
            synchronized (this) {
                if (this.f2024d && !this.f2025e) {
                    int length = this.f2021a.length;
                    int i = 0;
                    while (true) {
                        int i2 = 1;
                        if (i >= length) {
                            this.f2025e = true;
                            this.f2024d = false;
                            return this.f2023c;
                        }
                        boolean z = this.f2021a[i] > 0;
                        boolean[] zArr = this.f2022b;
                        if (z != zArr[i]) {
                            int[] iArr = this.f2023c;
                            if (!z) {
                                i2 = 2;
                            }
                            iArr[i] = i2;
                        } else {
                            this.f2023c[i] = 0;
                        }
                        zArr[i] = z;
                        i++;
                    }
                }
                return null;
            }
        }
    }

    public static abstract class c {
        public abstract void a(Set<String> set);
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f2026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f2027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f2028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set<String> f2029d;
    }

    public e(f fVar, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f2018d = fVar;
        this.h = new b(strArr.length);
        this.f2017c = map2;
        Collections.newSetFromMap(new IdentityHashMap());
        int length = strArr.length;
        this.f2016b = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f2015a.put(lowerCase, Integer.valueOf(i));
            String str2 = map.get(strArr[i]);
            if (str2 != null) {
                this.f2016b[i] = str2.toLowerCase(locale);
            } else {
                this.f2016b[i] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = value.toLowerCase(locale2);
            if (this.f2015a.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(locale2);
                HashMap<String, Integer> map3 = this.f2015a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    public boolean a() {
        if (!this.f2018d.i()) {
            return false;
        }
        if (!this.f) {
            this.f2018d.f2032c.e();
        }
        if (this.f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void b(b.u.a.b bVar, int i) {
        b.u.a.f.a aVar = (b.u.a.f.a) bVar;
        aVar.f2103b.execSQL("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.f2016b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : k) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb.append("`");
            sb.append("room_table_modification_trigger_");
            c.a.a.a.a.k(sb, str, "_", str2, "`");
            c.a.a.a.a.k(sb, " AFTER ", str2, " ON `", str);
            c.a.a.a.a.k(sb, "` BEGIN UPDATE ", "room_table_modification_log", " SET ", "invalidated");
            c.a.a.a.a.k(sb, " = 1", " WHERE ", "table_id", " = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            aVar.f2103b.execSQL(sb.toString());
        }
    }

    public final void c(b.u.a.b bVar, int i) {
        String str = this.f2016b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : k) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            sb.append("`");
            sb.append("room_table_modification_trigger_");
            ((b.u.a.f.a) bVar).f2103b.execSQL(c.a.a.a.a.h(sb, str, "_", str2, "`"));
        }
    }

    public void d(b.u.a.b bVar) {
        if (((b.u.a.f.a) bVar).f2103b.inTransaction()) {
            return;
        }
        while (true) {
            try {
                ReentrantReadWriteLock.ReadLock lock = this.f2018d.h.readLock();
                lock.lock();
                try {
                    int[] iArrA = this.h.a();
                    if (iArrA == null) {
                        lock.unlock();
                        return;
                    }
                    int length = iArrA.length;
                    ((b.u.a.f.a) bVar).f2103b.beginTransaction();
                    for (int i = 0; i < length; i++) {
                        try {
                            int i2 = iArrA[i];
                            if (i2 == 1) {
                                b(bVar, i);
                            } else if (i2 == 2) {
                                c(bVar, i);
                            }
                        } catch (Throwable th) {
                            ((b.u.a.f.a) bVar).f2103b.endTransaction();
                            throw th;
                        }
                    }
                    ((b.u.a.f.a) bVar).f2103b.setTransactionSuccessful();
                    ((b.u.a.f.a) bVar).f2103b.endTransaction();
                    b bVar2 = this.h;
                    synchronized (bVar2) {
                        bVar2.f2025e = false;
                    }
                    lock.unlock();
                } catch (Throwable th2) {
                    lock.unlock();
                    throw th2;
                }
            } catch (SQLiteException | IllegalStateException e2) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
                return;
            }
        }
    }
}
