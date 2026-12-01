package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class nw implements jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f6358a;

    public nw(c.d.b.a.a.v.b.v0 v0Var) {
        this.f6358a = v0Var;
    }

    @Override // c.d.b.a.e.a.jw
    public final void a(Map<String, String> map) {
        this.f6358a.N(Boolean.parseBoolean(map.get("content_vertical_opted_out")));
    }
}
