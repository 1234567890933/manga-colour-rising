package c.d.b.a.e.a;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class om1 implements km1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f6508a = new int[2];

    @Override // c.d.b.a.e.a.km1
    public final void a(View view, JSONObject jSONObject, jm1 jm1Var, boolean z) {
        int i;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!z) {
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    ((cn1) jm1Var).a(viewGroup.getChildAt(i2), this, jSONObject);
                }
                return;
            }
            HashMap map = new HashMap();
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                ArrayList arrayList = (ArrayList) map.get(Float.valueOf(childAt.getZ()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Float.valueOf(childAt.getZ()), arrayList);
                }
                arrayList.add(childAt);
            }
            ArrayList arrayList2 = new ArrayList(map.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                ArrayList arrayList3 = (ArrayList) map.get((Float) arrayList2.get(i4));
                int size2 = arrayList3.size();
                int i5 = 0;
                while (true) {
                    i = i4 + 1;
                    if (i5 < size2) {
                        ((cn1) jm1Var).a((View) arrayList3.get(i5), this, jSONObject);
                        i5++;
                    }
                }
                i4 = i;
            }
        }
    }

    @Override // c.d.b.a.e.a.km1
    public final JSONObject c(View view) {
        if (view == null) {
            return tm1.a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f6508a);
        int[] iArr = this.f6508a;
        return tm1.a(iArr[0], iArr[1], width, height);
    }
}
