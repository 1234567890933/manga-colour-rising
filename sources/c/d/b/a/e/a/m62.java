package c.d.b.a.e.a;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class m62 extends p32 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o62 f5992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p32 f5993c = b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q62 f5994d;

    public m62(q62 q62Var) {
        this.f5994d = q62Var;
        this.f5992b = new o62(q62Var, null);
    }

    @Override // c.d.b.a.e.a.p32
    public final byte a() {
        p32 p32Var = this.f5993c;
        if (p32Var == null) {
            throw new NoSuchElementException();
        }
        byte bA = p32Var.a();
        if (!this.f5993c.hasNext()) {
            this.f5993c = b();
        }
        return bA;
    }

    public final p32 b() {
        if (this.f5992b.hasNext()) {
            return new o32(this.f5992b.next());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5993c != null;
    }
}
