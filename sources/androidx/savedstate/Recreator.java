package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import b.p.d;
import b.p.e;
import b.p.g;
import b.p.h;
import b.t.c;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class Recreator implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f303a;

    public static final class a implements b.t.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<String> f304a = new HashSet();

        public a(b.t.a aVar) {
            aVar.b("androidx.savedstate.Restarter", this);
        }

        @Override // b.t.a.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f304a));
            return bundle;
        }
    }

    public Recreator(c cVar) {
        this.f303a = cVar;
    }

    @Override // b.p.e
    public void d(g gVar, d.a aVar) {
        if (aVar != d.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        h hVar = (h) gVar.a();
        hVar.c("removeObserver");
        hVar.f1878a.m(this);
        Bundle bundleA = this.f303a.d().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(b.t.a.InterfaceC0044a.class);
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        ((b.t.a.InterfaceC0044a) declaredConstructor.newInstance(new Object[0])).a(this.f303a);
                    } catch (Exception e2) {
                        throw new RuntimeException(c.a.a.a.a.d("Failed to instantiate ", str), e2);
                    }
                } catch (NoSuchMethodException e3) {
                    StringBuilder sbJ = c.a.a.a.a.j("Class");
                    sbJ.append(clsAsSubclass.getSimpleName());
                    sbJ.append(" must have default constructor in order to be automatically recreated");
                    throw new IllegalStateException(sbJ.toString(), e3);
                }
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException(c.a.a.a.a.e("Class ", str, " wasn't found"), e4);
            }
        }
    }
}
