package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.Keep;
import b.a0.f;
import b.a0.h;
import b.a0.r;
import b.a0.x;
import b.a0.y.t.o;
import b.a0.y.t.p;
import b.a0.y.t.q;
import b.a0.y.t.s.c;
import b.a0.y.t.t.b;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WorkerParameters f327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f329e;
    public boolean f;

    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a, reason: collision with other inner class name */
        public static final class C0004a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final f f330a = f.f405c;

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0004a.class != obj.getClass()) {
                    return false;
                }
                return this.f330a.equals(((C0004a) obj).f330a);
            }

            public int hashCode() {
                return this.f330a.hashCode() + (C0004a.class.getName().hashCode() * 31);
            }

            public String toString() {
                StringBuilder sbJ = c.a.a.a.a.j("Failure {mOutputData=");
                sbJ.append(this.f330a);
                sbJ.append('}');
                return sbJ.toString();
            }
        }

        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final f f331a;

            public c() {
                this.f331a = f.f405c;
            }

            public c(f fVar) {
                this.f331a = fVar;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f331a.equals(((c) obj).f331a);
            }

            public int hashCode() {
                return this.f331a.hashCode() + (c.class.getName().hashCode() * 31);
            }

            public String toString() {
                StringBuilder sbJ = c.a.a.a.a.j("Success {mOutputData=");
                sbJ.append(this.f331a);
                sbJ.append('}');
                return sbJ.toString();
            }
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f326b = context;
        this.f327c = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.f326b;
    }

    public Executor getBackgroundExecutor() {
        return this.f327c.f;
    }

    public c.d.c.a.a.a<h> getForegroundInfoAsync() {
        c cVar = new c();
        cVar.l(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return cVar;
    }

    public final UUID getId() {
        return this.f327c.f334a;
    }

    public final f getInputData() {
        return this.f327c.f335b;
    }

    public final Network getNetwork() {
        return this.f327c.f337d.f341c;
    }

    public final int getRunAttemptCount() {
        return this.f327c.f338e;
    }

    public final Set<String> getTags() {
        return this.f327c.f336c;
    }

    public b.a0.y.t.t.a getTaskExecutor() {
        return this.f327c.g;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.f327c.f337d.f339a;
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.f327c.f337d.f340b;
    }

    public x getWorkerFactory() {
        return this.f327c.h;
    }

    public boolean isRunInForeground() {
        return this.f;
    }

    public final boolean isStopped() {
        return this.f328d;
    }

    public final boolean isUsed() {
        return this.f329e;
    }

    public void onStopped() {
    }

    public final c.d.c.a.a.a<Void> setForegroundAsync(h hVar) {
        this.f = true;
        return ((o) this.f327c.j).a(getApplicationContext(), getId(), hVar);
    }

    public c.d.c.a.a.a<Void> setProgressAsync(f fVar) {
        r rVar = this.f327c.i;
        getApplicationContext();
        UUID id = getId();
        q qVar = (q) rVar;
        Objects.requireNonNull(qVar);
        c cVar = new c();
        b.a0.y.t.t.a aVar = qVar.f655b;
        ((b) aVar).f690a.execute(new p(qVar, id, fVar, cVar));
        return cVar;
    }

    public void setRunInForeground(boolean z) {
        this.f = z;
    }

    public final void setUsed() {
        this.f329e = true;
    }

    public abstract c.d.c.a.a.a<a> startWork();

    public final void stop() {
        this.f328d = true;
        onStopped();
    }
}
