package c.d.b.a.f.b;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f9793d;

    public w3(String str, String str2, Bundle bundle, long j) {
        this.f9790a = str;
        this.f9791b = str2;
        this.f9793d = bundle;
        this.f9792c = j;
    }

    public static w3 b(p pVar) {
        return new w3(pVar.f9649b, pVar.f9651d, pVar.f9650c.u(), pVar.f9652e);
    }

    public final p a() {
        return new p(this.f9790a, new o(new Bundle(this.f9793d)), this.f9791b, this.f9792c);
    }

    public final String toString() {
        String str = this.f9791b;
        String str2 = this.f9790a;
        String strValueOf = String.valueOf(this.f9793d);
        StringBuilder sb = new StringBuilder(strValueOf.length() + String.valueOf(str2).length() + String.valueOf(str).length() + 21);
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        return c.a.a.a.a.f(sb, ",params=", strValueOf);
    }
}
