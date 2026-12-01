package c.d.a;

import androidx.annotation.RecentlyNonNull;
import c.d.b.a.a.f;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @RecentlyNonNull
    public static final c f2932b = new c(-1, -2, "mb");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @RecentlyNonNull
    public static final c f2933c = new c(320, 50, "mb");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @RecentlyNonNull
    public static final c f2934d = new c(300, 250, "as");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @RecentlyNonNull
    public static final c f2935e = new c(468, 60, "as");

    @RecentlyNonNull
    public static final c f = new c(728, 90, "as");

    @RecentlyNonNull
    public static final c g = new c(160, 600, "as");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f2936a;

    public c(int i, int i2, String str) {
        this.f2936a = new f(i, i2);
    }

    public c(@RecentlyNonNull f fVar) {
        this.f2936a = fVar;
    }

    public boolean equals(@RecentlyNonNull Object obj) {
        if (obj instanceof c) {
            return this.f2936a.equals(((c) obj).f2936a);
        }
        return false;
    }

    public int hashCode() {
        return this.f2936a.hashCode();
    }

    @RecentlyNonNull
    public String toString() {
        return this.f2936a.f2968c;
    }
}
