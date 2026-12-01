package b.a0;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<a> f401a = new HashSet();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f403b;

        public a(Uri uri, boolean z) {
            this.f402a = uri;
            this.f403b = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f403b == aVar.f403b && this.f402a.equals(aVar.f402a);
        }

        public int hashCode() {
            return (this.f402a.hashCode() * 31) + (this.f403b ? 1 : 0);
        }
    }

    public int a() {
        return this.f401a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        return this.f401a.equals(((e) obj).f401a);
    }

    public int hashCode() {
        return this.f401a.hashCode();
    }
}
