package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class at2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cs2 f3579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bs2 f3580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c7 f3581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final lg f3582d;

    public at2(cs2 cs2Var, bs2 bs2Var, q1 q1Var, c7 c7Var, jj jjVar, lg lgVar, d7 d7Var) {
        this.f3579a = cs2Var;
        this.f3580b = bs2Var;
        this.f3581c = c7Var;
        this.f3582d = lgVar;
    }

    public static void b(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "no_ads_fallback");
        bundle.putString("flow", str);
        ct2 ct2Var = ct2.j;
        im imVar = ct2Var.f3976a;
        String str2 = ct2Var.g.f7519b;
        Objects.requireNonNull(imVar);
        im.j(context, str2, "gmob-apps", bundle, new gm());
    }

    public final bg a(Context context, xc xcVar) {
        return new us2(context, xcVar).d(context, false);
    }
}
