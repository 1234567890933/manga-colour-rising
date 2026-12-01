package c.d.d.g;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {
    @Override // c.d.d.g.e
    public <T> T a(Class<T> cls) {
        c.d.d.j.a<T> aVarC = c(cls);
        if (aVarC == null) {
            return null;
        }
        return aVarC.get();
    }

    @Override // c.d.d.g.e
    public <T> Set<T> b(Class<T> cls) {
        return d(cls).get();
    }
}
