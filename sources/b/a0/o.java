package b.a0;

import androidx.work.ListenableWorker;
import androidx.work.OverwritingInputMerger;

/* JADX INFO: loaded from: classes.dex */
public final class o extends v {

    public static final class a extends v.a<a, o> {
        public a(Class<? extends ListenableWorker> cls) {
            super(cls);
            this.f436b.f591d = OverwritingInputMerger.class.getName();
        }
    }

    public o(a aVar) {
        super(aVar.f435a, aVar.f436b, aVar.f437c);
    }
}
