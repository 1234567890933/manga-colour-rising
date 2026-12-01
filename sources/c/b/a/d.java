package c.b.a;

import android.content.Context;
import android.content.ContextWrapper;
import c.b.a.l.u.l;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {
    public static final i<?, ?> k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.l.u.c0.b f2258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f2259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.p.h.f f2260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.a f2261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<c.b.a.p.d<Object>> f2262e;
    public final Map<Class<?>, i<?, ?>> f;
    public final l g;
    public final boolean h;
    public final int i;
    public c.b.a.p.e j;

    public d(Context context, c.b.a.l.u.c0.b bVar, f fVar, c.b.a.p.h.f fVar2, b.a aVar, Map<Class<?>, i<?, ?>> map, List<c.b.a.p.d<Object>> list, l lVar, boolean z, int i) {
        super(context.getApplicationContext());
        this.f2258a = bVar;
        this.f2259b = fVar;
        this.f2260c = fVar2;
        this.f2261d = aVar;
        this.f2262e = list;
        this.f = map;
        this.g = lVar;
        this.h = z;
        this.i = i;
    }
}
