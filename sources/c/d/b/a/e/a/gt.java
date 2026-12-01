package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class gt implements q92<Context> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final et f4852a;

    public gt(et etVar) {
        this.f4852a = etVar;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Context context = this.f4852a.f4406b;
        Objects.requireNonNull(context, "Cannot return null from a non-@Nullable @Provides method");
        return context;
    }

    public final Context b() {
        Context context = this.f4852a.f4406b;
        Objects.requireNonNull(context, "Cannot return null from a non-@Nullable @Provides method");
        return context;
    }
}
