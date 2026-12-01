package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class th1 implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7493c;

    public final th1 a() {
        try {
            return (th1) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public final Object clone() {
        try {
            return (th1) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
