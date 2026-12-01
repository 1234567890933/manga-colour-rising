package c.b.a.l.w.f;

import c.b.a.l.u.w;
import java.io.File;
import java.util.Objects;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* JADX INFO: loaded from: classes.dex */
public class b implements w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f2761b;

    /* JADX WARN: Multi-variable type inference failed */
    public b(File file) {
        Objects.requireNonNull(file, "Argument must not be null");
        this.f2761b = file;
    }

    @Override // c.b.a.l.u.w
    public final /* bridge */ /* synthetic */ int b() {
        return 1;
    }

    @Override // c.b.a.l.u.w
    public Class c() {
        return this.f2761b.getClass();
    }

    @Override // c.b.a.l.u.w
    public void d() {
    }

    @Override // c.b.a.l.u.w
    public final Object get() {
        return this.f2761b;
    }
}
