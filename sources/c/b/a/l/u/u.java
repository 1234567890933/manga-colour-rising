package c.b.a.l.u;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class u<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.i.i.c<List<Throwable>> f2560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends j<Data, ResourceType, Transcode>> f2561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2562c;

    public u(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<j<Data, ResourceType, Transcode>> list, b.i.i.c<List<Throwable>> cVar) {
        this.f2560a = cVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f2561b = list;
        StringBuilder sbJ = c.a.a.a.a.j("Failed LoadPath{");
        sbJ.append(cls.getSimpleName());
        sbJ.append("->");
        sbJ.append(cls2.getSimpleName());
        sbJ.append("->");
        sbJ.append(cls3.getSimpleName());
        sbJ.append("}");
        this.f2562c = sbJ.toString();
    }

    public w<Transcode> a(c.b.a.l.t.e<Data> eVar, c.b.a.l.o oVar, int i, int i2, j.a<ResourceType> aVar) {
        List<Throwable> listB = this.f2560a.b();
        Objects.requireNonNull(listB, "Argument must not be null");
        List<Throwable> list = listB;
        try {
            int size = this.f2561b.size();
            w<Transcode> wVarA = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    wVarA = this.f2561b.get(i3).a(eVar, i, i2, oVar, aVar);
                } catch (r e2) {
                    list.add(e2);
                }
                if (wVarA != null) {
                    break;
                }
            }
            if (wVarA == null) {
                throw new r(this.f2562c, new ArrayList(list));
            }
            this.f2560a.a(list);
            return wVarA;
        } catch (Throwable th) {
            this.f2560a.a(list);
            throw th;
        }
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("LoadPath{decodePaths=");
        sbJ.append(Arrays.toString(this.f2561b.toArray()));
        sbJ.append('}');
        return sbJ.toString();
    }
}
