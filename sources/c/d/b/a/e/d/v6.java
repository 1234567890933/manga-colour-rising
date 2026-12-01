package c.d.b.a.e.d;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* JADX INFO: loaded from: classes.dex */
public final class v6<FieldDescriptorType> extends t6<FieldDescriptorType, Object> {
    public v6(int i) {
        super(i, null);
    }

    @Override // c.d.b.a.e.d.t6
    public final void c() {
        if (!this.f9185e) {
            for (int i = 0; i < e(); i++) {
                Map.Entry<FieldDescriptorType, Object> entryD = d(i);
                if (((p4) entryD.getKey()).e()) {
                    entryD.setValue(Collections.unmodifiableList((List) entryD.getValue()));
                }
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : g()) {
                if (((p4) entry.getKey()).e()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.c();
    }
}
