package b.a0.y.t;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkDatabase f615a;

    public f(WorkDatabase workDatabase) {
        this.f615a = workDatabase;
    }

    public final int a(String str) {
        this.f615a.c();
        try {
            Long lA = ((b.a0.y.s.f) this.f615a.m()).a(str);
            int i = 0;
            int iIntValue = lA != null ? lA.intValue() : 0;
            if (iIntValue != Integer.MAX_VALUE) {
                i = iIntValue + 1;
            }
            ((b.a0.y.s.f) this.f615a.m()).b(new b.a0.y.s.d(str, i));
            this.f615a.k();
            return iIntValue;
        } finally {
            this.f615a.g();
        }
    }

    public int b(int i, int i2) {
        synchronized (f.class) {
            int iA = a("next_job_scheduler_id");
            if (iA < i || iA > i2) {
                ((b.a0.y.s.f) this.f615a.m()).b(new b.a0.y.s.d("next_job_scheduler_id", i + 1));
            } else {
                i = iA;
            }
        }
        return i;
    }
}
