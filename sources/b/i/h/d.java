package b.i.h;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.i.h.c f1486a = new C0028d(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b.i.h.c f1487b = new C0028d(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b.i.h.c f1488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b.i.h.c f1489d;

    public static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1490a = new a();

        /* JADX WARN: Code duplicated, block: B:11:0x001d  */
        /* JADX WARN: Code duplicated, block: B:12:0x001f  */
        @Override // b.i.h.d.b
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i));
                b.i.h.c cVar = d.f1486a;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i4 = 1;
                                break;
                            case 16:
                            case 17:
                                i4 = 0;
                                break;
                            default:
                                i4 = 2;
                                break;
                        }
                    } else {
                        i4 = 0;
                    }
                } else {
                    i4 = 1;
                }
                i++;
            }
            return i4;
        }
    }

    public interface b {
        int a(CharSequence charSequence, int i, int i2);
    }

    public static abstract class c implements b.i.h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f1491a;

        public c(b bVar) {
            this.f1491a = bVar;
        }

        public abstract boolean a();

        public boolean b(CharSequence charSequence, int i, int i2) {
            if (i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            b bVar = this.f1491a;
            if (bVar == null) {
                return a();
            }
            int iA = bVar.a(charSequence, i, i2);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: b.i.h.d$d, reason: collision with other inner class name */
    public static class C0028d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1492b;

        public C0028d(b bVar, boolean z) {
            super(bVar);
            this.f1492b = z;
        }

        @Override // b.i.h.d.c
        public boolean a() {
            return this.f1492b;
        }
    }

    static {
        a aVar = a.f1490a;
        f1488c = new C0028d(aVar, false);
        f1489d = new C0028d(aVar, true);
    }
}
