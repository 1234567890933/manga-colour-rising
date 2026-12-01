package c.d.b.a.e.a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class z30 implements q92<y30> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<bk1> f8681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f8682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<ApplicationInfo> f8683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<String> f8684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<List<String>> f8685e;
    public final w92<PackageInfo> f;
    public final w92<ct1<String>> g;
    public final w92<c.d.b.a.a.v.b.v0> h;
    public final w92<String> i;
    public final w92<r81<Bundle>> j;

    public z30(w92<bk1> w92Var, w92<tm> w92Var2, w92<ApplicationInfo> w92Var3, w92<String> w92Var4, w92<List<String>> w92Var5, w92<PackageInfo> w92Var6, w92<ct1<String>> w92Var7, w92<c.d.b.a.a.v.b.v0> w92Var8, w92<String> w92Var9, w92<r81<Bundle>> w92Var10) {
        this.f8681a = w92Var;
        this.f8682b = w92Var2;
        this.f8683c = w92Var3;
        this.f8684d = w92Var4;
        this.f8685e = w92Var5;
        this.f = w92Var6;
        this.g = w92Var7;
        this.h = w92Var8;
        this.i = w92Var9;
        this.j = w92Var10;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final y30 a() {
        bk1 bk1VarA = this.f8681a.a();
        tm tmVarB = ((pt) this.f8682b).b();
        ApplicationInfo applicationInfoA = ((iq0) this.f8683c).a();
        String strA = ((oq0) this.f8684d).a();
        List<String> listB = w2.b();
        PackageInfo packageInfoA = this.f.a();
        m92 m92VarC = p92.c(this.g);
        ((jh1) this.h).a();
        String strA2 = this.i.a();
        s81 s81Var = (s81) this.j;
        Objects.requireNonNull(s81Var);
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new y30(bk1VarA, tmVarB, applicationInfoA, strA, listB, packageInfoA, m92VarC, strA2, new r81(dt1Var, ((u92) s81Var.f7233b).a()));
    }
}
