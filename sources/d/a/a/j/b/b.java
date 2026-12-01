package d.a.a.j.b;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d.a.a.a f10845e = d.a.a.a.FLOAT32;

    public b() {
    }

    public b(int[] iArr) {
        super(iArr);
    }

    @Override // d.a.a.j.b.a
    public d.a.a.a e() {
        return f10845e;
    }

    @Override // d.a.a.j.b.a
    public int[] f() {
        this.f10841a.rewind();
        float[] fArr = new float[this.f10843c];
        this.f10841a.asFloatBuffer().get(fArr);
        int[] iArr = new int[this.f10843c];
        for (int i = 0; i < this.f10843c; i++) {
            iArr[i] = (int) fArr[i];
        }
        return iArr;
    }

    @Override // d.a.a.j.b.a
    public int g() {
        return f10845e.d();
    }

    @Override // d.a.a.j.b.a
    public void i(float[] fArr, int[] iArr) {
        c.d.b.b.a.c(fArr, "The array to be loaded cannot be null.");
        c.d.b.b.a.b(fArr.length == a.b(iArr), "The size of the array to be loaded does not match the specified shape.");
        c();
        j(iArr);
        this.f10841a.rewind();
        this.f10841a.asFloatBuffer().put(fArr);
    }
}
