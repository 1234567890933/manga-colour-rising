package androidx.work;

import android.content.Context;
import b.a0.c;
import b.a0.m;
import b.a0.u;
import b.a0.y.l;
import b.v.b;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements b<u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f332a = m.e("WrkMgrInitializer");

    @Override // b.v.b
    public List<Class<? extends b<?>>> a() {
        return Collections.emptyList();
    }

    @Override // b.v.b
    public u b(Context context) {
        m.c().a(f332a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        l.c(context, new c(new c.a()));
        return l.b(context);
    }
}
