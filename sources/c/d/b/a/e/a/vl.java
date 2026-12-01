package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Objects;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class vl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.b.k.b f7960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final em f7961b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7964e;
    public final String f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7963d = new Object();

    @GuardedBy("lock")
    public long g = -1;

    @GuardedBy("lock")
    public long h = -1;

    @GuardedBy("lock")
    public long i = 0;

    @GuardedBy("lock")
    public long j = -1;

    @GuardedBy("lock")
    public long k = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public final LinkedList<ul> f7962c = new LinkedList<>();

    public vl(c.d.b.a.b.k.b bVar, em emVar, String str, String str2) {
        this.f7960a = bVar;
        this.f7961b = emVar;
        this.f7964e = str;
        this.f = str2;
    }

    public final Bundle a() {
        Bundle bundle;
        synchronized (this.f7963d) {
            try {
                bundle = new Bundle();
                bundle.putString("seq_num", this.f7964e);
                bundle.putString("slotid", this.f);
                bundle.putBoolean("ismediation", false);
                bundle.putLong("treq", this.j);
                bundle.putLong("tresponse", this.k);
                bundle.putLong("timp", this.g);
                bundle.putLong("tload", this.h);
                bundle.putLong("pcc", this.i);
                bundle.putLong("tfetch", -1L);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (ul ulVar : this.f7962c) {
                    Objects.requireNonNull(ulVar);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("topen", ulVar.f7726a);
                    bundle2.putLong("tclose", ulVar.f7727b);
                    arrayList.add(bundle2);
                }
                bundle.putParcelableArrayList("tclick", arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }
}
