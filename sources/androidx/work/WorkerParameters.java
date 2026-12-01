package androidx.work;

import android.net.Network;
import android.net.Uri;
import b.a0.f;
import b.a0.i;
import b.a0.r;
import b.a0.x;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UUID f334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set<String> f336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f338e;
    public Executor f;
    public b.a0.y.t.t.a g;
    public x h;
    public r i;
    public i j;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<String> f339a = Collections.emptyList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Uri> f340b = Collections.emptyList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f341c;
    }

    public WorkerParameters(UUID uuid, f fVar, Collection<String> collection, a aVar, int i, Executor executor, b.a0.y.t.t.a aVar2, x xVar, r rVar, i iVar) {
        this.f334a = uuid;
        this.f335b = fVar;
        this.f336c = new HashSet(collection);
        this.f337d = aVar;
        this.f338e = i;
        this.f = executor;
        this.g = aVar2;
        this.h = xVar;
        this.i = rVar;
        this.j = iVar;
    }
}
