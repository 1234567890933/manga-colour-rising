package b.i.c.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f1394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f1395b;

    public g(int i, int i2) {
        this.f1394a = new int[]{i, i2};
        this.f1395b = new float[]{0.0f, 1.0f};
    }

    public g(int i, int i2, int i3) {
        this.f1394a = new int[]{i, i2, i3};
        this.f1395b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public g(List<Integer> list, List<Float> list2) {
        int size = list.size();
        this.f1394a = new int[size];
        this.f1395b = new float[size];
        for (int i = 0; i < size; i++) {
            this.f1394a[i] = list.get(i).intValue();
            this.f1395b[i] = list2.get(i).floatValue();
        }
    }
}
