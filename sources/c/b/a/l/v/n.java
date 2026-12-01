package c.b.a.l.v;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public interface n<Model, Data> {

    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b.a.l.m f2616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<c.b.a.l.m> f2617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c.b.a.l.t.d<Data> f2618c;

        public a(c.b.a.l.m mVar, c.b.a.l.t.d<Data> dVar) {
            List<c.b.a.l.m> listEmptyList = Collections.emptyList();
            Objects.requireNonNull(mVar, "Argument must not be null");
            this.f2616a = mVar;
            Objects.requireNonNull(listEmptyList, "Argument must not be null");
            this.f2617b = listEmptyList;
            Objects.requireNonNull(dVar, "Argument must not be null");
            this.f2618c = dVar;
        }
    }

    a<Data> a(Model model, int i, int i2, c.b.a.l.o oVar);

    boolean b(Model model);
}
