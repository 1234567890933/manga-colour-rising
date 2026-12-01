package c.d.b.a.e.a;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class pq1 extends cr1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6744c;

    public pq1(Object obj) {
        this.f6744c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f6743b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6743b) {
            throw new NoSuchElementException();
        }
        this.f6743b = true;
        return this.f6744c;
    }
}
