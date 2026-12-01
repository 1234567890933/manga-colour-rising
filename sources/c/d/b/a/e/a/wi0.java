package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class wi0 implements us1<ir> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f8163a;

    public wi0(Map map) {
        this.f8163a = map;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
    }

    @Override // c.d.b.a.e.a.us1
    public final /* bridge */ /* synthetic */ void b(ir irVar) {
        irVar.c("sendMessageToNativeJs", this.f8163a);
    }
}
