package b.m.b;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends b.p.r {
    public static final b.p.s h = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1706e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, m> f1703b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, f0> f1704c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, b.p.v> f1705d = new HashMap<>();
    public boolean f = false;
    public boolean g = false;

    public class a implements b.p.s {
        public <T extends b.p.r> T a(Class<T> cls) {
            return new f0(true);
        }
    }

    public f0(boolean z) {
        this.f1706e = z;
    }

    @Override // b.p.r
    public void a() {
        if (c0.N(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public void b(m mVar) {
        if (this.g) {
            if (c0.N(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.f1703b.remove(mVar.f) != null) && c0.N(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + mVar);
        }
    }

    public boolean c(m mVar) {
        if (this.f1703b.containsKey(mVar.f) && this.f1706e) {
            return this.f;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f0.class != obj.getClass()) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f1703b.equals(f0Var.f1703b) && this.f1704c.equals(f0Var.f1704c) && this.f1705d.equals(f0Var.f1705d);
    }

    public int hashCode() {
        return this.f1705d.hashCode() + ((this.f1704c.hashCode() + (this.f1703b.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<m> it = this.f1703b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f1704c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f1705d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
