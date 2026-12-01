package c.d.b.a.e.a;

import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hz implements q92<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fz f5100a;

    public hz(fz fzVar) {
        this.f5100a = fzVar;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        View view = this.f5100a.f4667b;
        Objects.requireNonNull(view, "Cannot return null from a non-@Nullable @Provides method");
        return view;
    }
}
