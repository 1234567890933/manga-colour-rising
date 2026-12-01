package c.d.d.g;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class p extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<d<?>> f10389b;

    /* JADX WARN: Illegal instructions before constructor call */
    public p(List<d<?>> list) {
        StringBuilder sbJ = c.a.a.a.a.j("Dependency cycle detected: ");
        sbJ.append(Arrays.toString(list.toArray()));
        super(sbJ.toString());
        this.f10389b = list;
    }
}
