package c.d.e.a0;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class w extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f10532a;

    public w(Method method) {
        this.f10532a = method;
    }

    @Override // c.d.e.a0.y
    public <T> T b(Class<T> cls) {
        y.a(cls);
        return (T) this.f10532a.invoke(null, cls, Object.class);
    }
}
