package c.d.b.a.e.a;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u62 extends b72 {
    public u62(int i) {
        super(i);
    }

    @Override // c.d.b.a.e.a.b72
    public final void a() {
        if (!this.f3654e) {
            for (int i = 0; i < b(); i++) {
                Map.Entry entryC = c(i);
                if (((o42) entryC.getKey()).b()) {
                    entryC.setValue(Collections.unmodifiableList((List) entryC.getValue()));
                }
            }
            for (Map.Entry entry : this.f3653d.isEmpty() ? x62.f8314b : this.f3653d.entrySet()) {
                if (((o42) entry.getKey()).b()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
