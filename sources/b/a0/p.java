package b.a0;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes.dex */
public interface p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.c f422a = new b.c(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.C0006b f423b = new b.C0006b(null);

    public static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f424a;

            public a(Throwable th) {
                this.f424a = th;
            }

            public String toString() {
                return String.format("FAILURE (%s)", this.f424a.getMessage());
            }
        }

        /* JADX INFO: renamed from: b.a0.p$b$b, reason: collision with other inner class name */
        public static final class C0006b extends b {
            public C0006b(a aVar) {
            }

            public String toString() {
                return "IN_PROGRESS";
            }
        }

        public static final class c extends b {
            public c() {
            }

            public c(a aVar) {
            }

            public String toString() {
                return "SUCCESS";
            }
        }
    }
}
