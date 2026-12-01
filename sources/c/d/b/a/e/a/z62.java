package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z62 implements Iterator<Map.Entry> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8695b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator<Map.Entry> f8697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b72 f8698e;

    public final Iterator<Map.Entry> a() {
        if (this.f8697d == null) {
            this.f8697d = this.f8698e.f3653d.entrySet().iterator();
        }
        return this.f8697d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f8695b + 1 >= this.f8698e.f3652c.size()) {
            return !this.f8698e.f3653d.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Map.Entry next() {
        this.f8696c = true;
        int i = this.f8695b + 1;
        this.f8695b = i;
        return (Map.Entry) (i < this.f8698e.f3652c.size() ? this.f8698e.f3652c.get(this.f8695b) : a().next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f8696c) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f8696c = false;
        b72 b72Var = this.f8698e;
        int i = b72.h;
        b72Var.g();
        if (this.f8695b >= this.f8698e.f3652c.size()) {
            a().remove();
            return;
        }
        b72 b72Var2 = this.f8698e;
        int i2 = this.f8695b;
        this.f8695b = i2 - 1;
        b72Var2.e(i2);
    }
}
