package b.t;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.savedstate.Recreator;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f2090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Recreator.a f2092d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b.c.a.b.b<String, b> f2089a = new b.c.a.b.b<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2093e = true;

    /* JADX INFO: renamed from: b.t.a$a, reason: collision with other inner class name */
    public interface InterfaceC0044a {
        void a(c cVar);
    }

    public interface b {
        Bundle a();
    }

    public Bundle a(String str) {
        if (!this.f2091c) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f2090b;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        this.f2090b.remove(str);
        if (this.f2090b.isEmpty()) {
            this.f2090b = null;
        }
        return bundle2;
    }

    public void b(String str, b bVar) {
        if (this.f2089a.k(str, bVar) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public void c(Class<? extends InterfaceC0044a> cls) {
        if (!this.f2093e) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f2092d == null) {
            this.f2092d = new Recreator.a(this);
        }
        try {
            cls.getDeclaredConstructor(new Class[0]);
            Recreator.a aVar = this.f2092d;
            aVar.f304a.add(cls.getName());
        } catch (NoSuchMethodException e2) {
            StringBuilder sbJ = c.a.a.a.a.j("Class");
            sbJ.append(cls.getSimpleName());
            sbJ.append(" must have default constructor in order to be automatically recreated");
            throw new IllegalArgumentException(sbJ.toString(), e2);
        }
    }
}
