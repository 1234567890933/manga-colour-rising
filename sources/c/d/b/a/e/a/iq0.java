package c.d.b.a.e.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class iq0 implements q92<ApplicationInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f5252a;

    public iq0(w92<Context> w92Var) {
        this.f5252a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ApplicationInfo a() {
        ApplicationInfo applicationInfo = this.f5252a.a().getApplicationInfo();
        Objects.requireNonNull(applicationInfo, "Cannot return null from a non-@Nullable @Provides method");
        return applicationInfo;
    }
}
