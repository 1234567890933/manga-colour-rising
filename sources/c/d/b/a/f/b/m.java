package c.d.b.a.f.b;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9580e;
    public final o f;

    public m(w4 w4Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        o oVar;
        b.v.c.f(str2);
        b.v.c.f(str3);
        this.f9576a = str2;
        this.f9577b = str3;
        this.f9578c = TextUtils.isEmpty(str) ? null : str;
        this.f9579d = j;
        this.f9580e = j2;
        if (j2 != 0 && j2 > j) {
            w4Var.l().i.b("Event created with reverse previous/current timestamps. appId", s3.s(str2));
        }
        if (bundle.isEmpty()) {
            oVar = new o(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    w4Var.l().f.a("Param name can't be null");
                } else {
                    Object objD = w4Var.t().D(next, bundle2.get(next));
                    if (objD == null) {
                        w4Var.l().i.b("Param value can't be null", w4Var.u().x(next));
                    } else {
                        w4Var.t().I(bundle2, next, objD);
                    }
                }
                it.remove();
            }
            oVar = new o(bundle2);
        }
        this.f = oVar;
    }

    public final m a(w4 w4Var, long j) {
        return new m(w4Var, this.f9578c, this.f9576a, this.f9577b, this.f9579d, j, this.f);
    }

    public final String toString() {
        String str = this.f9576a;
        String str2 = this.f9577b;
        String strValueOf = String.valueOf(this.f);
        StringBuilder sb = new StringBuilder(strValueOf.length() + String.valueOf(str2).length() + String.valueOf(str).length() + 33);
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        sb.append("', params=");
        sb.append(strValueOf);
        sb.append('}');
        return sb.toString();
    }

    public m(w4 w4Var, String str, String str2, String str3, long j, long j2, o oVar) {
        b.v.c.f(str2);
        b.v.c.f(str3);
        Objects.requireNonNull(oVar, "null reference");
        this.f9576a = str2;
        this.f9577b = str3;
        this.f9578c = TextUtils.isEmpty(str) ? null : str;
        this.f9579d = j;
        this.f9580e = j2;
        if (j2 != 0 && j2 > j) {
            w4Var.l().i.c("Event created with reverse previous/current timestamps. appId, name", s3.s(str2), s3.s(str3));
        }
        this.f = oVar;
    }
}
