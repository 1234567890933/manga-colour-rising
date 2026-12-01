package androidx.lifecycle;

import b.p.d;
import b.p.e;
import b.p.g;
import b.p.h;
import b.p.r;
import b.p.v;
import b.p.w;
import b.t.c;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleController implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f182a;

    /* JADX INFO: renamed from: androidx.lifecycle.SavedStateHandleController$1, reason: invalid class name */
    public class AnonymousClass1 implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b.t.a f184b;

        @Override // b.p.e
        public void d(g gVar, d.a aVar) {
            if (aVar == d.a.ON_START) {
                h hVar = (h) this.f183a;
                hVar.c("removeObserver");
                hVar.f1878a.m(this);
                this.f184b.c(a.class);
            }
        }
    }

    public static final class a implements b.t.a.InterfaceC0044a {
        @Override // b.t.a.InterfaceC0044a
        public void a(c cVar) {
            Object obj;
            boolean z;
            if (!(cVar instanceof w)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
            }
            v vVarJ = ((w) cVar).j();
            b.t.a aVarD = cVar.d();
            Objects.requireNonNull(vVarJ);
            Iterator it = new HashSet(vVarJ.f1895a.keySet()).iterator();
            while (it.hasNext()) {
                r rVar = vVarJ.f1895a.get((String) it.next());
                d dVarA = cVar.a();
                Map<String, Object> map = rVar.f1894a;
                if (map == null) {
                    obj = null;
                } else {
                    synchronized (map) {
                        obj = rVar.f1894a.get("androidx.lifecycle.savedstate.vm.tag");
                    }
                }
                SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                if (savedStateHandleController != null && !(z = savedStateHandleController.f182a)) {
                    if (z) {
                        throw new IllegalStateException("Already attached to lifecycleOwner");
                    }
                    savedStateHandleController.f182a = true;
                    dVarA.a(savedStateHandleController);
                    throw null;
                }
            }
            if (new HashSet(vVarJ.f1895a.keySet()).isEmpty()) {
                return;
            }
            aVarD.c(a.class);
        }
    }

    @Override // b.p.e
    public void d(g gVar, d.a aVar) {
        if (aVar == d.a.ON_DESTROY) {
            this.f182a = false;
            h hVar = (h) gVar.a();
            hVar.c("removeObserver");
            hVar.f1878a.m(this);
        }
    }
}
