package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class lw implements jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f5924a;

    public lw(c.d.b.a.a.v.b.v0 v0Var) {
        this.f5924a = v0Var;
    }

    @Override // c.d.b.a.e.a.jw
    public final void a(Map<String, String> map) {
        this.f5924a.l0(Boolean.parseBoolean(map.get("content_url_opted_out")));
    }
}
