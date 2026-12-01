package c.d.b.a.e.a;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class o32 extends p32 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6405b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x32 f6407d;

    public o32(x32 x32Var) {
        this.f6407d = x32Var;
        this.f6406c = x32Var.m();
    }

    @Override // c.d.b.a.e.a.p32
    public final byte a() {
        int i = this.f6405b;
        if (i >= this.f6406c) {
            throw new NoSuchElementException();
        }
        this.f6405b = i + 1;
        return this.f6407d.k(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6405b < this.f6406c;
    }
}
