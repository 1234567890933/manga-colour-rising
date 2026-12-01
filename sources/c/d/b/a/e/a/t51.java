package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class t51 implements o81<s51> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dt1 f7413b;

    public t51(Context context, dt1 dt1Var) {
        this.f7412a = context;
        this.f7413b = dt1Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<s51> zza() {
        return this.f7413b.d(new Callable(this) { // from class: c.d.b.a.e.a.r51

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final t51 f7015a;

            {
                this.f7015a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                t51 t51Var = this.f7015a;
                Objects.requireNonNull(t51Var);
                c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                Context context = t51Var.f7412a;
                o2<Boolean> o2Var = w2.B3;
                ct2 ct2Var = ct2.j;
                String string = !((Boolean) ct2Var.f.a(o2Var)).booleanValue() ? "" : context.getSharedPreferences("mobileads_consent", 0).getString("consent_string", "");
                String string2 = ((Boolean) ct2Var.f.a(w2.D3)).booleanValue() ? t51Var.f7412a.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", "") : "";
                Context context2 = t51Var.f7412a;
                boolean zBooleanValue = ((Boolean) ct2Var.f.a(w2.C3)).booleanValue();
                Bundle bundle = null;
                if (zBooleanValue) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context2);
                    Bundle bundle2 = new Bundle();
                    if (defaultSharedPreferences.contains("IABConsent_CMPPresent")) {
                        bundle2.putBoolean("IABConsent_CMPPresent", defaultSharedPreferences.getBoolean("IABConsent_CMPPresent", false));
                    }
                    String[] strArr = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
                    for (int i = 0; i < 4; i++) {
                        String str = strArr[i];
                        if (defaultSharedPreferences.contains(str)) {
                            bundle2.putString(str, defaultSharedPreferences.getString(str, null));
                        }
                    }
                    bundle = bundle2;
                }
                return new s51(string, string2, bundle);
            }
        });
    }
}
