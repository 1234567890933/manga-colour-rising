package b.a0.y.s;

/* JADX INFO: loaded from: classes.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.s.f f584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.s.b<m> f585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.s.j f586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.s.j f587d;

    public class a extends b.s.b<m> {
        public a(o oVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // b.s.b
        public void d(b.u.a.f.f fVar, m mVar) throws Throwable {
            m mVar2 = mVar;
            String str = mVar2.f582a;
            if (str == null) {
                fVar.f2115b.bindNull(1);
            } else {
                fVar.f2115b.bindString(1, str);
            }
            byte[] bArrC = b.a0.f.c(mVar2.f583b);
            if (bArrC == null) {
                fVar.f2115b.bindNull(2);
            } else {
                fVar.f2115b.bindBlob(2, bArrC);
            }
        }
    }

    public class b extends b.s.j {
        public b(o oVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    public class c extends b.s.j {
        public c(o oVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "DELETE FROM WorkProgress";
        }
    }

    public o(b.s.f fVar) {
        this.f584a = fVar;
        this.f585b = new a(this, fVar);
        this.f586c = new b(this, fVar);
        this.f587d = new c(this, fVar);
    }

    public void a(String str) {
        this.f584a.b();
        b.u.a.f.f fVarA = this.f586c.a();
        if (str == null) {
            fVarA.f2115b.bindNull(1);
        } else {
            fVarA.f2115b.bindString(1, str);
        }
        this.f584a.c();
        try {
            fVarA.a();
            this.f584a.k();
            this.f584a.g();
            b.s.j jVar = this.f586c;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
        } catch (Throwable th) {
            this.f584a.g();
            this.f586c.c(fVarA);
            throw th;
        }
    }

    public void b() {
        this.f584a.b();
        b.u.a.f.f fVarA = this.f587d.a();
        this.f584a.c();
        try {
            fVarA.a();
            this.f584a.k();
            this.f584a.g();
            b.s.j jVar = this.f587d;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
        } catch (Throwable th) {
            this.f584a.g();
            this.f587d.c(fVarA);
            throw th;
        }
    }
}
