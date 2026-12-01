package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o8 implements c.d.b.a.a.v.a.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6423a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f6424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f6425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tr2 f6426d;

    public o8(Map map, Map map2, tr2 tr2Var) {
        this.f6424b = map;
        this.f6425c = map2;
        this.f6426d = tr2Var;
    }

    @Override // c.d.b.a.a.v.a.w
    public final void a(boolean z) {
        if (this.f6423a) {
            return;
        }
        this.f6423a = true;
        this.f6424b.put((String) this.f6425c.get("event_id"), Boolean.valueOf(z));
        ((fa) this.f6426d).c("openIntentAsync", this.f6424b);
    }

    @Override // c.d.b.a.a.v.a.w
    public final void c(int i) {
    }
}
