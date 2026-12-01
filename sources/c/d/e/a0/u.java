package c.d.e.a0;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class u extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f10528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10529b;

    public u(Method method, Object obj) {
        this.f10528a = method;
        this.f10529b = obj;
    }

    @Override // c.d.e.a0.y
    public <T> T b(Class<T> cls) {
        y.a(cls);
        return (T) this.f10528a.invoke(this.f10529b, cls);
    }
}
