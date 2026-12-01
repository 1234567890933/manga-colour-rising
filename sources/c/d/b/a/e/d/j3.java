package c.d.b.a.e.d;

import java.lang.ref.Reference;
import java.util.List;
import java.util.Objects;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class j3 extends f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i3 f9020a = new i3();

    @Override // c.d.b.a.e.d.f3
    public final void a(Throwable th, Throwable th2) {
        List<Throwable> listPutIfAbsent;
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        Objects.requireNonNull(th2, "The suppressed exception cannot be null.");
        i3 i3Var = this.f9020a;
        while (true) {
            Reference<? extends Throwable> referencePoll = i3Var.f9002b.poll();
            if (referencePoll == null) {
                break;
            } else {
                i3Var.f9001a.remove(referencePoll);
            }
        }
        List<Throwable> vector = i3Var.f9001a.get(new h3(th, null));
        if (vector == null && (listPutIfAbsent = i3Var.f9001a.putIfAbsent(new h3(th, i3Var.f9002b), (vector = new Vector<>(2)))) != null) {
            vector = listPutIfAbsent;
        }
        vector.add(th2);
    }
}
