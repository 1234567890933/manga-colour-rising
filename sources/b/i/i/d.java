package b.i.i;

/* JADX INFO: loaded from: classes.dex */
public class d<T> implements c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f1496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1497b;

    public d(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f1496a = new Object[i];
    }

    @Override // b.i.i.c
    public boolean a(T t) {
        int i;
        boolean z;
        int i2 = 0;
        while (true) {
            i = this.f1497b;
            if (i2 >= i) {
                z = false;
                break;
            }
            if (this.f1496a[i2] == t) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            throw new IllegalStateException("Already in the pool!");
        }
        Object[] objArr = this.f1496a;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.f1497b = i + 1;
        return true;
    }

    @Override // b.i.i.c
    public T b() {
        int i = this.f1497b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f1496a;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f1497b = i - 1;
        return t;
    }
}
