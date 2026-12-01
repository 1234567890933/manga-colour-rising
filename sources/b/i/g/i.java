package b.i.g;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i implements b.i.i.a<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1450a;

    public i(String str) {
        this.f1450a = str;
    }

    @Override // b.i.i.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(j.a aVar) {
        synchronized (j.f1453c) {
            b.f.h<String, ArrayList<b.i.i.a<j.a>>> hVar = j.f1454d;
            ArrayList<b.i.i.a<j.a>> arrayList = hVar.get(this.f1450a);
            if (arrayList == null) {
                return;
            }
            hVar.remove(this.f1450a);
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList.get(i).a(aVar);
            }
        }
    }
}
