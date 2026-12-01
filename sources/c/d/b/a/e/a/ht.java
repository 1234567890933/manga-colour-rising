package c.d.b.a.e.a;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ht implements q92<WeakReference<Context>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final et f5077a;

    public ht(et etVar) {
        this.f5077a = etVar;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        WeakReference<Context> weakReference = this.f5077a.f4407c;
        Objects.requireNonNull(weakReference, "Cannot return null from a non-@Nullable @Provides method");
        return weakReference;
    }
}
