package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class jt implements q92<Set<la0<z90>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<gt0> f5485a;

    public jt(w92<gt0> w92Var, w92<Executor> w92Var2) {
        this.f5485a = w92Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x003b  */
    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Set setEmptySet;
        gt0 gt0VarA = this.f5485a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        o2<Boolean> o2Var = w2.g1;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            if (((Boolean) ct2Var.f.a(w2.Z4)).booleanValue()) {
                setEmptySet = Collections.singleton(new la0(gt0VarA, dt1Var));
            } else {
                setEmptySet = Collections.emptySet();
            }
        } else {
            setEmptySet = Collections.emptySet();
        }
        Objects.requireNonNull(setEmptySet, "Cannot return null from a non-@Nullable @Provides method");
        return setEmptySet;
    }
}
