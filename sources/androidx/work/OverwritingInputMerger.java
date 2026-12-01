package androidx.work;

import b.a0.f;
import b.a0.j;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends j {
    @Override // b.a0.j
    public f a(List<f> list) {
        f.a aVar = new f.a();
        HashMap map = new HashMap();
        Iterator<f> it = list.iterator();
        while (it.hasNext()) {
            map.putAll(Collections.unmodifiableMap(it.next().f406a));
        }
        aVar.b(map);
        return aVar.a();
    }
}
