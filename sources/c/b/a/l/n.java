package c.b.a.l;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b<Object> f2341e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f2342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b<T> f2343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile byte[] f2345d;

    public class a implements b<Object> {
        @Override // c.b.a.l.n.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    public n(String str, T t, b<T> bVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f2344c = str;
        this.f2342a = t;
        Objects.requireNonNull(bVar, "Argument must not be null");
        this.f2343b = bVar;
    }

    public static <T> n<T> a(String str, T t) {
        return new n<>(str, t, f2341e);
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f2344c.equals(((n) obj).f2344c);
        }
        return false;
    }

    public int hashCode() {
        return this.f2344c.hashCode();
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("Option{key='");
        sbJ.append(this.f2344c);
        sbJ.append('\'');
        sbJ.append('}');
        return sbJ.toString();
    }
}
