package c.d.b.b.y;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l extends m.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f10290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f10291c;

    public l(m mVar, List list, Matrix matrix) {
        this.f10290b = list;
        this.f10291c = matrix;
    }

    @Override // c.d.b.b.y.m.f
    public void a(Matrix matrix, c.d.b.b.x.a aVar, int i, Canvas canvas) {
        Iterator it = this.f10290b.iterator();
        while (it.hasNext()) {
            ((m.f) it.next()).a(this.f10291c, aVar, i, canvas);
        }
    }
}
