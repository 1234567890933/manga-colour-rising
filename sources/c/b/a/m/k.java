package c.b.a.m;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class k extends Fragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.m.a f2808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f2809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<k> f2810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c.b.a.h f2811e;
    public k f;
    public Fragment g;

    public class a implements m {
        public a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + k.this + "}";
        }
    }

    public k() {
        c.b.a.m.a aVar = new c.b.a.m.a();
        this.f2809c = new a();
        this.f2810d = new HashSet();
        this.f2808b = aVar;
    }

    public final void a(Activity activity) {
        b();
        l lVar = c.b.a.b.b(activity).g;
        Objects.requireNonNull(lVar);
        k kVarD = lVar.d(activity.getFragmentManager(), null, l.f(activity));
        this.f = kVarD;
        if (equals(kVarD)) {
            return;
        }
        this.f.f2810d.add(this);
    }

    public final void b() {
        k kVar = this.f;
        if (kVar != null) {
            kVar.f2810d.remove(this);
            this.f = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException e2) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e2);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f2808b.c();
        b();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        b();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f2808b.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f2808b.e();
    }

    @Override // android.app.Fragment
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.g;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }
}
