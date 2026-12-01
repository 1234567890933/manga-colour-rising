package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n10 implements q92<wf1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m10 f6173a;

    public n10(m10 m10Var) {
        this.f6173a = m10Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        wf1 wf1Var = this.f6173a.f5958b;
        Objects.requireNonNull(wf1Var, "Cannot return null from a non-@Nullable @Provides method");
        return wf1Var;
    }

    public final wf1 b() {
        wf1 wf1Var = this.f6173a.f5958b;
        Objects.requireNonNull(wf1Var, "Cannot return null from a non-@Nullable @Provides method");
        return wf1Var;
    }
}
