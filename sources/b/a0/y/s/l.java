package b.a0.y.s;

/* JADX INFO: loaded from: classes.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.s.f f580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.s.b<j> f581b;

    public class a extends b.s.b<j> {
        public a(l lVar, b.s.f fVar) {
            super(fVar);
        }

        @Override // b.s.j
        public String b() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // b.s.b
        public void d(b.u.a.f.f fVar, j jVar) {
            j jVar2 = jVar;
            String str = jVar2.f578a;
            if (str == null) {
                fVar.f2115b.bindNull(1);
            } else {
                fVar.f2115b.bindString(1, str);
            }
            String str2 = jVar2.f579b;
            if (str2 == null) {
                fVar.f2115b.bindNull(2);
            } else {
                fVar.f2115b.bindString(2, str2);
            }
        }
    }

    public l(b.s.f fVar) {
        this.f580a = fVar;
        this.f581b = new a(this, fVar);
    }
}
