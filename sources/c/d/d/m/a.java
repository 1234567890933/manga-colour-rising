package c.d.d.m;

import java.util.Objects;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10475b;

    public a(String str, String str2) {
        Objects.requireNonNull(str, "Null libraryName");
        this.f10474a = str;
        Objects.requireNonNull(str2, "Null version");
        this.f10475b = str2;
    }

    @Override // c.d.d.m.e
    @Nonnull
    public String a() {
        return this.f10474a;
    }

    @Override // c.d.d.m.e
    @Nonnull
    public String b() {
        return this.f10475b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f10474a.equals(eVar.a()) && this.f10475b.equals(eVar.b());
    }

    public int hashCode() {
        return ((this.f10474a.hashCode() ^ 1000003) * 1000003) ^ this.f10475b.hashCode();
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("LibraryVersion{libraryName=");
        sbJ.append(this.f10474a);
        sbJ.append(", version=");
        return c.a.a.a.a.f(sbJ, this.f10475b, "}");
    }
}
