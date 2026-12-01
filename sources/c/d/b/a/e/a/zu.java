package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f8847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<hs2> f8848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<String> f8849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<m21> f8850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<bf1> f8851e;
    public final w92<de1> f;
    public final w92<u21> g;
    public final /* synthetic */ hv h;

    public zu(hv hvVar, Context context, String str, hs2 hs2Var) {
        this.h = hvVar;
        Objects.requireNonNull(context, "instance cannot be null");
        r92 r92Var = new r92(context);
        this.f8847a = r92Var;
        Objects.requireNonNull(hs2Var, "instance cannot be null");
        r92 r92Var2 = new r92(hs2Var);
        this.f8848b = r92Var2;
        Objects.requireNonNull(str, "instance cannot be null");
        r92 r92Var3 = new r92(str);
        this.f8849c = r92Var3;
        n21 n21Var = new n21(hvVar.n);
        Object obj = p92.f6633c;
        w92<m21> p92Var = n21Var instanceof p92 ? n21Var : new p92<>(n21Var);
        this.f8850d = p92Var;
        cf1 cf1Var = new cf1(hvVar.r0);
        w92<bf1> p92Var2 = cf1Var instanceof p92 ? cf1Var : new p92(cf1Var);
        this.f8851e = p92Var2;
        ee1 ee1Var = new ee1(r92Var, hvVar.o, hvVar.M, p92Var, p92Var2, ng1.f6258a);
        w92<de1> p92Var3 = ee1Var instanceof p92 ? ee1Var : new p92(ee1Var);
        this.f = p92Var3;
        w92<u21> v21Var = new v21(r92Var, r92Var2, r92Var3, p92Var3, p92Var, p92Var2);
        this.g = v21Var instanceof p92 ? v21Var : new p92(v21Var);
    }
}
