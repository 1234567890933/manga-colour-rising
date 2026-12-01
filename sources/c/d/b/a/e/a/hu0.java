package c.d.b.a.e.a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.RemoteException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class hu0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static yt1 f5085a;

    public static <V> ct1<V> a(@NullableDecl V v) {
        return v == null ? (ct1<V>) ys1.f8624c : new ys1(v);
    }

    public static ArrayList<eq2> b(SQLiteDatabase sQLiteDatabase) {
        ArrayList<eq2> arrayList = new ArrayList<>();
        Cursor cursorQuery = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(eq2.K(cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("serialized_proto_data"))));
            } catch (j52 e2) {
                b.v.c.n1("Unable to deserialize proto from offline signals database:");
                b.v.c.n1(e2.getMessage());
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    public static void c(int i, Throwable th, String str) {
        StringBuilder sb = new StringBuilder(31);
        sb.append("Ad failed to load : ");
        sb.append(i);
        b.v.c.s1(sb.toString());
        b.v.c.O0(str, th);
        if (i == 3) {
            return;
        }
        c.d.b.a.a.v.u.B.g.d(th, str);
    }

    public static <T> void d(AtomicReference<T> atomicReference, ed1<T> ed1Var) {
        T t = atomicReference.get();
        if (t == null) {
            return;
        }
        try {
            ed1Var.a(t);
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        } catch (NullPointerException e3) {
            b.v.c.w1("NullPointerException occurs when invoking a method from a delegating listener.", e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:52:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0035 A[EXC_TOP_SPLITTER, PHI: r0
      0x0035: PHI (r0v7 java.lang.String) = (r0v5 java.lang.String), (r0v3 java.lang.String) binds: [B:16:0x0033, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed A[SYNTHETIC] */
    public static boolean e(eb2 eb2Var) throws GeneralSecurityException {
        Method methodC;
        yt1 yt1VarT;
        if (f5085a != null) {
            return true;
        }
        String str = (String) ct2.j.f.a(w2.w1);
        if (str == null || str.length() == 0) {
            str = null;
            if (eb2Var != null && (methodC = eb2Var.c("4ioREl2wGHUH3L1Ffod4L799Wcu9qX0THPnnrMniz0uOTIixizwJO+JKyjfP+vUT", "/fmVllZVlSra7BEtwv3jJDV2EycO3hpoom0fb/ewpTo=")) != null) {
                str = (String) methodC.invoke(null, new Object[0]);
            }
            if (str != null) {
                try {
                    eu1 eu1VarU = wh1.u(wh1.B0(str, true));
                    for (l02 l02Var : pw1.f6770a.v()) {
                        if (!l02Var.w().isEmpty()) {
                            throw new GeneralSecurityException("Missing type_url.");
                        }
                        if (!l02Var.v().isEmpty()) {
                            throw new GeneralSecurityException("Missing primitive_name.");
                        }
                        if (!l02Var.y().isEmpty()) {
                            throw new GeneralSecurityException("Missing catalogue_name.");
                        }
                        if (l02Var.y().equals("TinkAead") && !l02Var.y().equals("TinkMac") && !l02Var.y().equals("TinkHybridDecrypt") && !l02Var.y().equals("TinkHybridEncrypt") && !l02Var.y().equals("TinkPublicKeySign") && !l02Var.y().equals("TinkPublicKeyVerify") && !l02Var.y().equals("TinkStreamingAead") && !l02Var.y().equals("TinkDeterministicAead")) {
                            tt1<?> tt1VarA = uu1.a(l02Var.y());
                            uu1.e(tt1VarA.zza());
                            uu1.b(tt1VarA.a(), l02Var.x());
                        }
                    }
                    yt1VarT = wh1.t(eu1VarU);
                    f5085a = yt1VarT;
                    if (yt1VarT != null) {
                        return true;
                    }
                } catch (IllegalArgumentException | GeneralSecurityException unused) {
                }
            }
        } else {
            eu1 eu1VarU2 = wh1.u(wh1.B0(str, true));
            while (r0.hasNext()) {
                if (!l02Var.w().isEmpty()) {
                    throw new GeneralSecurityException("Missing type_url.");
                }
                if (!l02Var.v().isEmpty()) {
                    throw new GeneralSecurityException("Missing primitive_name.");
                }
                if (!l02Var.y().isEmpty()) {
                    throw new GeneralSecurityException("Missing catalogue_name.");
                }
                if (l02Var.y().equals("TinkAead")) {
                }
            }
            yt1VarT = wh1.t(eu1VarU2);
            f5085a = yt1VarT;
            if (yt1VarT != null) {
                return true;
            }
        }
        return false;
    }

    public static int f(SQLiteDatabase sQLiteDatabase, int i) {
        int i2;
        Cursor cursorM = m(sQLiteDatabase, i);
        if (cursorM.getCount() > 0) {
            cursorM.moveToNext();
            i2 = cursorM.getInt(cursorM.getColumnIndexOrThrow("value"));
        } else {
            i2 = 0;
        }
        cursorM.close();
        return i2;
    }

    public static <V> ct1<V> g(Throwable th) {
        Objects.requireNonNull(th);
        return new xs1(th);
    }

    public static void h(int i, long j, String str, int i2, PriorityQueue<om2> priorityQueue) {
        om2 om2Var = new om2(j, str, i2);
        if ((priorityQueue.size() != i || (priorityQueue.peek().f6511c <= om2Var.f6511c && priorityQueue.peek().f6509a <= om2Var.f6509a)) && !priorityQueue.contains(om2Var)) {
            priorityQueue.add(om2Var);
            if (priorityQueue.size() > i) {
                priorityQueue.poll();
            }
        }
    }

    public static void i(Context context, boolean z) {
        String string;
        if (z) {
            string = "This request is sent from a test device.";
        } else {
            im imVar = ct2.j.f3976a;
            String strL = im.l(context);
            StringBuilder sb = new StringBuilder(String.valueOf(strL).length() + 102);
            sb.append("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"");
            sb.append(strL);
            sb.append("\")) to get test ads on this device.");
            string = sb.toString();
        }
        b.v.c.s1(string);
    }

    public static long j(SQLiteDatabase sQLiteDatabase) {
        long j;
        Cursor cursorM = m(sQLiteDatabase, 2);
        if (cursorM.getCount() > 0) {
            cursorM.moveToNext();
            j = cursorM.getLong(cursorM.getColumnIndexOrThrow("value"));
        } else {
            j = 0;
        }
        cursorM.close();
        return j;
    }

    public static String k(String[] strArr, int i, int i2) {
        int i3 = i2 + i;
        if (strArr.length < i3) {
            b.v.c.n1("Unable to construct shingle");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i4 = i3 - 1;
            if (i >= i4) {
                sb.append(strArr[i4]);
                return sb.toString();
            }
            sb.append(strArr[i]);
            sb.append(' ');
            i++;
        }
    }

    public static long l(long j, int i) {
        if (i == 1) {
            return j;
        }
        return (i & 1) == 0 ? l((j * j) % 1073807359, i >> 1) % 1073807359 : ((l((j * j) % 1073807359, i >> 1) % 1073807359) * j) % 1073807359;
    }

    public static Cursor m(SQLiteDatabase sQLiteDatabase, int i) {
        String[] strArr = {"value"};
        String[] strArr2 = new String[1];
        if (i == 0) {
            strArr2[0] = "failed_requests";
        } else if (i != 1) {
            strArr2[0] = "last_successful_request_time";
        } else {
            strArr2[0] = "total_requests";
        }
        return sQLiteDatabase.query("offline_signal_statistics", strArr, "statistic_name = ?", strArr2, null, null, null);
    }

    public static <O> ct1<O> n(hs1<O> hs1Var, Executor executor) {
        pt1 pt1Var = new pt1(hs1Var);
        executor.execute(pt1Var);
        return pt1Var;
    }

    public static long o(String[] strArr, int i, int i2) {
        long j = (((long) wh1.j(strArr[0])) + 2147483647L) % 1073807359;
        for (int i3 = 1; i3 < i2; i3++) {
            j = (((((long) wh1.j(strArr[i3])) + 2147483647L) % 1073807359) + ((j * 16785407) % 1073807359)) % 1073807359;
        }
        return j;
    }

    public static <V, X extends Throwable> ct1<V> p(ct1<? extends V> ct1Var, Class<X> cls, tp1<? super X, ? extends V> tp1Var, Executor executor) {
        hr1 hr1Var = new hr1(ct1Var, cls, tp1Var);
        Objects.requireNonNull(executor);
        if (executor != ns1.INSTANCE) {
            executor = new et1(executor, hr1Var);
        }
        ct1Var.d(hr1Var, executor);
        return hr1Var;
    }

    public static <V, X extends Throwable> ct1<V> q(ct1<? extends V> ct1Var, Class<X> cls, is1<? super X, ? extends V> is1Var, Executor executor) {
        gr1 gr1Var = new gr1(ct1Var, cls, is1Var);
        Objects.requireNonNull(executor);
        if (executor != ns1.INSTANCE) {
            executor = new et1(executor, gr1Var);
        }
        ct1Var.d(gr1Var, executor);
        return gr1Var;
    }

    public static <V> ct1<V> r(ct1<V> ct1Var, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (ct1Var.isDone()) {
            return ct1Var;
        }
        mt1 mt1Var = new mt1(ct1Var);
        kt1 kt1Var = new kt1(mt1Var);
        mt1Var.j = scheduledExecutorService.schedule(kt1Var, j, timeUnit);
        ct1Var.d(kt1Var, ns1.INSTANCE);
        return mt1Var;
    }

    public static <I, O> ct1<O> s(ct1<I> ct1Var, is1<? super I, ? extends O> is1Var, Executor executor) {
        int i = yr1.k;
        Objects.requireNonNull(executor);
        wr1 wr1Var = new wr1(ct1Var, is1Var);
        if (executor != ns1.INSTANCE) {
            executor = new et1(executor, wr1Var);
        }
        ct1Var.d(wr1Var, executor);
        return wr1Var;
    }

    public static <I, O> ct1<O> t(ct1<I> ct1Var, tp1<? super I, ? extends O> tp1Var, Executor executor) {
        int i = yr1.k;
        Objects.requireNonNull(tp1Var);
        xr1 xr1Var = new xr1(ct1Var, tp1Var);
        Objects.requireNonNull(executor);
        if (executor != ns1.INSTANCE) {
            executor = new et1(executor, xr1Var);
        }
        ct1Var.d(xr1Var, executor);
        return xr1Var;
    }

    @SafeVarargs
    public static <V> ws1<V> u(ct1<? extends V>... ct1VarArr) {
        fq1<Object> fq1Var = kq1.f5701c;
        Object[] objArr = (Object[]) ct1VarArr.clone();
        int length = objArr.length;
        wh1.h0(objArr, length);
        return new ws1<>(true, kq1.t(objArr, length));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <V> ws1<V> v(Iterable<? extends ct1<? extends V>> iterable) {
        fq1<Object> fq1Var = kq1.f5701c;
        Objects.requireNonNull(iterable);
        return new ws1<>(true, kq1.s(iterable));
    }

    public static <V> void w(ct1<V> ct1Var, us1<? super V> us1Var, Executor executor) {
        Objects.requireNonNull(us1Var);
        ct1Var.d(new vs1(ct1Var, us1Var), executor);
    }

    public static <V> V x(Future<V> future) {
        if (future.isDone()) {
            return (V) wh1.A(future);
        }
        throw new IllegalStateException(wh1.f1("Future was expected to be done: %s", future));
    }

    public static <V> V y(Future<V> future) {
        try {
            return (V) wh1.A(future);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof Error) {
                throw new os1((Error) cause);
            }
            throw new qt1(cause);
        }
    }
}
