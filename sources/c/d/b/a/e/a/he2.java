package c.d.b.a.e.a;

import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class he2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f4973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ie2 f4974b;

    public he2(Handler handler, ie2 ie2Var) {
        Objects.requireNonNull(handler);
        this.f4973a = handler;
        this.f4974b = ie2Var;
    }

    public final void a(af2 af2Var) {
        this.f4973a.post(new fe2(this, af2Var));
    }
}
