package androidx.activity;

import b.a.b;
import b.p.d;
import b.p.e;
import b.p.g;
import b.p.h;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f15a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<b> f16b = new ArrayDeque<>();

    public class LifecycleOnBackPressedCancellable implements e, b.a.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f17a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f18b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b.a.a f19c;

        public LifecycleOnBackPressedCancellable(d dVar, b bVar) {
            this.f17a = dVar;
            this.f18b = bVar;
            dVar.a(this);
        }

        @Override // b.a.a
        public void cancel() {
            h hVar = (h) this.f17a;
            hVar.c("removeObserver");
            hVar.f1878a.m(this);
            this.f18b.f370b.remove(this);
            b.a.a aVar = this.f19c;
            if (aVar != null) {
                aVar.cancel();
                this.f19c = null;
            }
        }

        @Override // b.p.e
        public void d(g gVar, d.a aVar) {
            if (aVar == d.a.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                b bVar = this.f18b;
                onBackPressedDispatcher.f16b.add(bVar);
                a aVar2 = onBackPressedDispatcher.new a(bVar);
                bVar.f370b.add(aVar2);
                this.f19c = aVar2;
                return;
            }
            if (aVar != d.a.ON_STOP) {
                if (aVar == d.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                b.a.a aVar3 = this.f19c;
                if (aVar3 != null) {
                    aVar3.cancel();
                }
            }
        }
    }

    public class a implements b.a.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f21a;

        public a(b bVar) {
            this.f21a = bVar;
        }

        @Override // b.a.a
        public void cancel() {
            OnBackPressedDispatcher.this.f16b.remove(this.f21a);
            this.f21a.f370b.remove(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f15a = runnable;
    }

    public void a() {
        Iterator<b> itDescendingIterator = this.f16b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            b next = itDescendingIterator.next();
            if (next.f369a) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.f15a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
