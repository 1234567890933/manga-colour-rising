package b.i.j.c0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1546a;

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputContentInfo f1547a;

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f1547a = new InputContentInfo(uri, clipDescription, uri2);
        }

        public a(Object obj) {
            this.f1547a = (InputContentInfo) obj;
        }

        @Override // b.i.j.c0.e.c
        public ClipDescription a() {
            return this.f1547a.getDescription();
        }

        @Override // b.i.j.c0.e.c
        public Object b() {
            return this.f1547a;
        }

        @Override // b.i.j.c0.e.c
        public Uri c() {
            return this.f1547a.getContentUri();
        }

        @Override // b.i.j.c0.e.c
        public void d() {
            this.f1547a.requestPermission();
        }

        @Override // b.i.j.c0.e.c
        public Uri e() {
            return this.f1547a.getLinkUri();
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f1548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ClipDescription f1549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f1550c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f1548a = uri;
            this.f1549b = clipDescription;
            this.f1550c = uri2;
        }

        @Override // b.i.j.c0.e.c
        public ClipDescription a() {
            return this.f1549b;
        }

        @Override // b.i.j.c0.e.c
        public Object b() {
            return null;
        }

        @Override // b.i.j.c0.e.c
        public Uri c() {
            return this.f1548a;
        }

        @Override // b.i.j.c0.e.c
        public void d() {
        }

        @Override // b.i.j.c0.e.c
        public Uri e() {
            return this.f1550c;
        }
    }

    public interface c {
        ClipDescription a();

        Object b();

        Uri c();

        void d();

        Uri e();
    }

    public e(c cVar) {
        this.f1546a = cVar;
    }
}
