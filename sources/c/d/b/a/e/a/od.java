package c.d.b.a.e.a;

import android.location.Location;
import java.util.Date;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class od implements c.d.b.a.a.x.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Date f6448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<String> f6450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Location f6452e;
    public final int f;
    public final boolean g;

    public od(Date date, int i, Set set, Location location, boolean z, int i2, boolean z2, String str) {
        this.f6448a = date;
        this.f6449b = i;
        this.f6450c = set;
        this.f6452e = location;
        this.f6451d = z;
        this.f = i2;
        this.g = z2;
    }

    @Override // c.d.b.a.a.x.e
    @Deprecated
    public final boolean a() {
        return this.g;
    }

    @Override // c.d.b.a.a.x.e
    @Deprecated
    public final Date b() {
        return this.f6448a;
    }

    @Override // c.d.b.a.a.x.e
    public final boolean c() {
        return this.f6451d;
    }

    @Override // c.d.b.a.a.x.e
    public final Set<String> d() {
        return this.f6450c;
    }

    @Override // c.d.b.a.a.x.e
    public final int e() {
        return this.f;
    }

    @Override // c.d.b.a.a.x.e
    public final Location f() {
        return this.f6452e;
    }

    @Override // c.d.b.a.a.x.e
    @Deprecated
    public final int g() {
        return this.f6449b;
    }
}
