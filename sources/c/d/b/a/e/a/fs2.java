package c.d.b.a.e.a;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fs2 implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f4634b = new fs2();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        List<String> list = c.d.b.a.a.o.f2975b;
        return list.indexOf((String) obj) - list.indexOf((String) obj2);
    }
}
