package b.q.a;

import b.f.i;
import b.i.b.e;
import b.p.g;
import b.p.m;
import b.p.n;
import b.p.r;
import b.p.s;
import b.p.t;
import b.p.u;
import b.p.v;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b extends b.q.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f1896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0039b f1897b;

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<D>] */
    public static class a<D> extends m<D> {
        @Override // androidx.lifecycle.LiveData
        public void d() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        public void e() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void f(n<? super D> nVar) {
            super.f(nVar);
        }

        @Override // b.p.m, androidx.lifecycle.LiveData
        public void g(D d2) {
            super.g(d2);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(0);
            sb.append(" : ");
            e.c(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: b.q.a.b$b, reason: collision with other inner class name */
    public static class C0039b extends r {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final s f1898c = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public i<a> f1899b = new i<>();

        /* JADX INFO: renamed from: b.q.a.b$b$a */
        public static class a implements s {
            public <T extends r> T a(Class<T> cls) {
                return new C0039b();
            }
        }

        @Override // b.p.r
        public void a() {
            if (this.f1899b.g() > 0) {
                Objects.requireNonNull(this.f1899b.h(0));
                throw null;
            }
            i<a> iVar = this.f1899b;
            int i = iVar.f1184d;
            Object[] objArr = iVar.f1183c;
            for (int i2 = 0; i2 < i; i2++) {
                objArr[i2] = null;
            }
            iVar.f1184d = 0;
        }
    }

    public b(g gVar, v vVar) {
        this.f1896a = gVar;
        Object obj = C0039b.f1898c;
        String canonicalName = C0039b.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strD = c.a.a.a.a.d("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
        r rVarA = vVar.f1895a.get(strD);
        if (!C0039b.class.isInstance(rVarA)) {
            rVarA = obj instanceof t ? ((t) obj).a(strD, C0039b.class) : ((C0039b.a) obj).a(C0039b.class);
            r rVarPut = vVar.f1895a.put(strD, rVarA);
            if (rVarPut != null) {
                rVarPut.a();
            }
        } else if (obj instanceof u) {
        }
        this.f1897b = (C0039b) rVarA;
    }

    @Override // b.q.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C0039b c0039b = this.f1897b;
        if (c0039b.f1899b.g() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (c0039b.f1899b.g() <= 0) {
                return;
            }
            a aVarH = c0039b.f1899b.h(0);
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(c0039b.f1899b.e(0));
            printWriter.print(": ");
            printWriter.println(aVarH.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            throw null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        e.c(this.f1896a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
