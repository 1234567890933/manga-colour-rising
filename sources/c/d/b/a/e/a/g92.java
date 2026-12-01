package c.d.b.a.e.a;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class g92 extends k92 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4729a;

    public g92(String str) {
        this.f4729a = str;
    }

    @Override // c.d.b.a.e.a.k92
    public final void a(String str) {
        String str2 = this.f4729a;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
        sb.append(str2);
        sb.append(":");
        sb.append(str);
        Log.d("isoparser", sb.toString());
    }
}
