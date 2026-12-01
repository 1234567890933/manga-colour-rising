package b.b.i;

/* JADX INFO: loaded from: classes.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1048a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1049b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1050c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1051d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1052e = 0;
    public int f = 0;
    public boolean g = false;
    public boolean h = false;

    public void a(int i, int i2) {
        this.f1050c = i;
        this.f1051d = i2;
        this.h = true;
        if (this.g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f1048a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f1049b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f1048a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1049b = i2;
        }
    }
}
