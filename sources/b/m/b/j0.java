package b.m.b;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<m> f1728a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, i0> f1729b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f0 f1730c;

    public void a(m mVar) {
        if (this.f1728a.contains(mVar)) {
            throw new IllegalStateException("Fragment already added: " + mVar);
        }
        synchronized (this.f1728a) {
            this.f1728a.add(mVar);
        }
        mVar.l = true;
    }

    public void b() {
        this.f1729b.values().removeAll(Collections.singleton(null));
    }

    public boolean c(String str) {
        return this.f1729b.get(str) != null;
    }

    public m d(String str) {
        i0 i0Var = this.f1729b.get(str);
        if (i0Var != null) {
            return i0Var.f1723c;
        }
        return null;
    }

    public m e(String str) {
        for (i0 i0Var : this.f1729b.values()) {
            if (i0Var != null) {
                m mVarE = i0Var.f1723c;
                if (!str.equals(mVarE.f)) {
                    mVarE = mVarE.u.f1670c.e(str);
                }
                if (mVarE != null) {
                    return mVarE;
                }
            }
        }
        return null;
    }

    public List<i0> f() {
        ArrayList arrayList = new ArrayList();
        for (i0 i0Var : this.f1729b.values()) {
            if (i0Var != null) {
                arrayList.add(i0Var);
            }
        }
        return arrayList;
    }

    public List<m> g() {
        ArrayList arrayList = new ArrayList();
        Iterator<i0> it = this.f1729b.values().iterator();
        while (it.hasNext()) {
            i0 next = it.next();
            arrayList.add(next != null ? next.f1723c : null);
        }
        return arrayList;
    }

    public i0 h(String str) {
        return this.f1729b.get(str);
    }

    public List<m> i() {
        ArrayList arrayList;
        if (this.f1728a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f1728a) {
            arrayList = new ArrayList(this.f1728a);
        }
        return arrayList;
    }

    public void j(i0 i0Var) {
        m mVar = i0Var.f1723c;
        if (c(mVar.f)) {
            return;
        }
        this.f1729b.put(mVar.f, i0Var);
        if (c0.N(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + mVar);
        }
    }

    public void k(i0 i0Var) {
        m mVar = i0Var.f1723c;
        if (mVar.B) {
            this.f1730c.b(mVar);
        }
        if (this.f1729b.put(mVar.f, null) != null && c0.N(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + mVar);
        }
    }

    public void l(m mVar) {
        synchronized (this.f1728a) {
            this.f1728a.remove(mVar);
        }
        mVar.l = false;
    }
}
