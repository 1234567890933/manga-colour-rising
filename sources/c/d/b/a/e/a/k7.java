package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k7 implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l7 f5570a;

    public k7(l7 l7Var) {
        this.f5570a = l7Var;
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        String str = map.get("name");
        if (str == null) {
            b.v.c.t1("App event with no name parameter.");
        } else {
            this.f5570a.Z(str, map.get("info"));
        }
    }
}
