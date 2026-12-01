package c.d.b.a.f.b;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class s3 extends t5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f9714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9716e;
    public final u3 f;
    public final u3 g;
    public final u3 h;
    public final u3 i;
    public final u3 j;
    public final u3 k;
    public final u3 l;
    public final u3 m;
    public final u3 n;

    public s3(w4 w4Var) {
        super(w4Var);
        this.f9714c = (char) 0;
        this.f9715d = -1L;
        this.f = new u3(this, 6, false, false);
        this.g = new u3(this, 6, true, false);
        this.h = new u3(this, 6, false, true);
        this.i = new u3(this, 5, false, false);
        this.j = new u3(this, 5, true, false);
        this.k = new u3(this, 5, false, true);
        this.l = new u3(this, 4, false, false);
        this.m = new u3(this, 3, false, false);
        this.n = new u3(this, 2, false, false);
    }

    public static Object s(String str) {
        if (str == null) {
            return null;
        }
        return new x3(str);
    }

    public static String t(boolean z, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder(str.length() + str.length() + 43);
            sb.append(str);
            sb.append(jRound);
            sb.append("...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof x3) {
                return ((x3) obj).f9817a;
            }
            return z ? "-" : String.valueOf(obj);
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strY = y(w4.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && y(className).equals(strY)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
        }
        return sb2.toString();
    }

    public static String u(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strT = t(z, obj);
        String strT2 = t(z, obj2);
        String strT3 = t(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strT)) {
            sb.append(str2);
            sb.append(strT);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strT2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strT2);
        }
        if (!TextUtils.isEmpty(strT3)) {
            sb.append(str3);
            sb.append(strT3);
        }
        return sb.toString();
    }

    public static String y(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    public final u3 A() {
        return this.i;
    }

    public final u3 B() {
        return this.k;
    }

    public final u3 C() {
        return this.m;
    }

    public final u3 D() {
        return this.n;
    }

    public final String E() {
        long jAbs;
        Pair<String, Long> pair;
        m4 m4Var = g().f9400d;
        m4Var.f9588e.b();
        m4Var.f9588e.b();
        long j = m4Var.f9588e.w().getLong(m4Var.f9584a, 0L);
        if (j == 0) {
            m4Var.a();
            jAbs = 0;
        } else {
            jAbs = Math.abs(j - m4Var.f9588e.f9757a.n.a());
        }
        long j2 = m4Var.f9587d;
        if (jAbs < j2) {
            pair = null;
        } else if (jAbs > (j2 << 1)) {
            m4Var.a();
            pair = null;
        } else {
            String string = m4Var.f9588e.w().getString(m4Var.f9586c, null);
            long j3 = m4Var.f9588e.w().getLong(m4Var.f9585b, 0L);
            m4Var.a();
            pair = (string == null || j3 <= 0) ? f4.D : new Pair<>(string, Long.valueOf(j3));
        }
        if (pair == null || pair == f4.D) {
            return null;
        }
        String strValueOf = String.valueOf(pair.second);
        String str = (String) pair.first;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + strValueOf.length() + 1);
        sb.append(strValueOf);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    public final String F() {
        String str;
        synchronized (this) {
            if (this.f9716e == null) {
                String str2 = this.f9757a.f9797d;
                if (str2 == null) {
                    str2 = "FA";
                }
                this.f9716e = str2;
            }
            str = this.f9716e;
        }
        return str;
    }

    @Override // c.d.b.a.f.b.t5
    public final boolean r() {
        return false;
    }

    public final void v(int i, String str) {
        Log.println(i, F(), str);
    }

    public final void w(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        String str2;
        if (!z && Log.isLoggable(F(), i)) {
            Log.println(i, F(), u(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        Objects.requireNonNull(str, "null reference");
        t4 t4Var = this.f9757a.j;
        if (t4Var == null) {
            str2 = "Scheduler not set. Not logging error/warn";
        } else {
            if (t4Var.i()) {
                if (i < 0) {
                    i = 0;
                }
                if (i >= 9) {
                    i = 8;
                }
                t4Var.v(new v3(this, i, str, obj, obj2, obj3));
                return;
            }
            str2 = "Scheduler not initialized. Not logging error/warn";
        }
        v(6, str2);
    }

    public final boolean x(int i) {
        return Log.isLoggable(F(), i);
    }

    public final u3 z() {
        return this.f;
    }
}
