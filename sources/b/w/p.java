package b.w;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f2182b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f2181a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<h> f2183c = new ArrayList<>();

    @Deprecated
    public p() {
    }

    public p(View view) {
        this.f2182b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f2182b == pVar.f2182b && this.f2181a.equals(pVar.f2181a);
    }

    public int hashCode() {
        return this.f2181a.hashCode() + (this.f2182b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("TransitionValues@");
        sbJ.append(Integer.toHexString(hashCode()));
        sbJ.append(":\n");
        String strD = c.a.a.a.a.d(sbJ.toString() + "    view = " + this.f2182b + "\n", "    values:");
        for (String str : this.f2181a.keySet()) {
            strD = strD + "    " + str + ": " + this.f2181a.get(str) + "\n";
        }
        return strD;
    }
}
