package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class bm1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bm1 f3751c = new bm1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<ql1> f3752a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<ql1> f3753b = new ArrayList<>();

    public final Collection<ql1> a() {
        return Collections.unmodifiableCollection(this.f3752a);
    }

    public final Collection<ql1> b() {
        return Collections.unmodifiableCollection(this.f3753b);
    }

    public final boolean c() {
        return this.f3753b.size() > 0;
    }
}
