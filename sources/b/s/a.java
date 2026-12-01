package b.s;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.u.a.c.InterfaceC0045c f2009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f.d f2012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<f.b> f2013e;
    public final boolean f;
    public final f.c g;
    public final Executor h;
    public final Executor i;
    public final boolean j;
    public final boolean k;

    public a(Context context, String str, b.u.a.c.InterfaceC0045c interfaceC0045c, f.d dVar, List<f.b> list, boolean z, f.c cVar, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set<Integer> set, String str2, File file) {
        this.f2009a = interfaceC0045c;
        this.f2010b = context;
        this.f2011c = str;
        this.f2012d = dVar;
        this.f2013e = list;
        this.f = z;
        this.g = cVar;
        this.h = executor;
        this.i = executor2;
        this.j = z3;
        this.k = z4;
    }

    public boolean a(int i, int i2) {
        return !((i > i2) && this.k) && this.j;
    }
}
