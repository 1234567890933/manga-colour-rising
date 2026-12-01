package b.a0;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static m f416a;

    public static class a extends m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f417b;

        public a(int i) {
            this.f417b = i;
        }

        @Override // b.a0.m
        public void a(String str, String str2, Throwable... thArr) {
            if (this.f417b <= 3) {
                if (thArr.length >= 1) {
                    Log.d(str, str2, thArr[0]);
                } else {
                    Log.d(str, str2);
                }
            }
        }

        @Override // b.a0.m
        public void b(String str, String str2, Throwable... thArr) {
            if (this.f417b <= 6) {
                if (thArr.length >= 1) {
                    Log.e(str, str2, thArr[0]);
                } else {
                    Log.e(str, str2);
                }
            }
        }

        @Override // b.a0.m
        public void d(String str, String str2, Throwable... thArr) {
            if (this.f417b <= 4) {
                if (thArr.length >= 1) {
                    Log.i(str, str2, thArr[0]);
                } else {
                    Log.i(str, str2);
                }
            }
        }

        @Override // b.a0.m
        public void f(String str, String str2, Throwable... thArr) {
            if (this.f417b <= 5) {
                if (thArr.length >= 1) {
                    Log.w(str, str2, thArr[0]);
                } else {
                    Log.w(str, str2);
                }
            }
        }
    }

    public static synchronized m c() {
        if (f416a == null) {
            f416a = new a(3);
        }
        return f416a;
    }

    public static String e(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            str = str.substring(0, 20);
        }
        sb.append(str);
        return sb.toString();
    }

    public abstract void a(String str, String str2, Throwable... thArr);

    public abstract void b(String str, String str2, Throwable... thArr);

    public abstract void d(String str, String str2, Throwable... thArr);

    public abstract void f(String str, String str2, Throwable... thArr);
}
