package c.d.e.a0;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class v extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f10530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10531b;

    public v(Method method, int i) {
        this.f10530a = method;
        this.f10531b = i;
    }

    @Override // c.d.e.a0.y
    public <T> T b(Class<T> cls) {
        y.a(cls);
        return (T) this.f10530a.invoke(null, cls, Integer.valueOf(this.f10531b));
    }
}
