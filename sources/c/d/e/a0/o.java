package c.d.e.a0;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o implements c.d.e.y, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f10503d = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<c.d.e.a> f10504b = Collections.emptyList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<c.d.e.a> f10505c = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends c.d.e.x<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c.d.e.x<T> f10506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f10507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f10508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.d.e.i f10509d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ c.d.e.b0.a f10510e;

        public a(boolean z, boolean z2, c.d.e.i iVar, c.d.e.b0.a aVar) {
            this.f10507b = z;
            this.f10508c = z2;
            this.f10509d = iVar;
            this.f10510e = aVar;
        }

        @Override // c.d.e.x
        public T a(c.d.e.c0.a aVar) throws IOException {
            if (this.f10507b) {
                aVar.C();
                return null;
            }
            c.d.e.x<T> xVarD = this.f10506a;
            if (xVarD == null) {
                xVarD = this.f10509d.d(o.this, this.f10510e);
                this.f10506a = xVarD;
            }
            return xVarD.a(aVar);
        }

        @Override // c.d.e.x
        public void b(c.d.e.c0.c cVar, T t) throws IOException {
            if (this.f10508c) {
                cVar.k();
                return;
            }
            c.d.e.x<T> xVarD = this.f10506a;
            if (xVarD == null) {
                xVarD = this.f10509d.d(o.this, this.f10510e);
                this.f10506a = xVarD;
            }
            xVarD.b(cVar, t);
        }
    }

    @Override // c.d.e.y
    public <T> c.d.e.x<T> a(c.d.e.i iVar, c.d.e.b0.a<T> aVar) {
        Class<? super T> cls = aVar.f10594a;
        boolean zC = c(cls);
        boolean z = zC || b(cls, true);
        boolean z2 = zC || b(cls, false);
        if (z || z2) {
            return new a(z2, z, iVar, aVar);
        }
        return null;
    }

    public final boolean b(Class<?> cls, boolean z) {
        Iterator<c.d.e.a> it = (z ? this.f10504b : this.f10505c).iterator();
        while (it.hasNext()) {
            if (it.next().a(cls)) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    public Object clone() {
        try {
            return (o) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }
}
