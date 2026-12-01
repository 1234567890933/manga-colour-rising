package c.d.b.a.e.a;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class my0<AdT> implements hv0<AdT> {
    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        return !TextUtils.isEmpty(wf1Var.u.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, ""));
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<AdT> b(hg1 hg1Var, wf1 wf1Var) {
        String strOptString = wf1Var.u.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "");
        mg1 mg1Var = hg1Var.f4988a.f4324a;
        lg1 lg1Var = new lg1();
        lg1Var.o.f3884a = mg1Var.o.f4102a;
        ds2 ds2Var = mg1Var.f6045d;
        lg1Var.f5845a = ds2Var;
        lg1Var.f5846b = mg1Var.f6046e;
        lg1Var.r = mg1Var.q;
        lg1Var.f5847c = mg1Var.f;
        lg1Var.f5848d = mg1Var.f6042a;
        lg1Var.f = mg1Var.g;
        lg1Var.g = mg1Var.h;
        lg1Var.h = mg1Var.i;
        lg1Var.i = mg1Var.j;
        c.d.b.a.a.t.a aVar = mg1Var.l;
        lg1Var.j = aVar;
        if (aVar != null) {
            lg1Var.f5849e = aVar.f2986b;
        }
        c.d.b.a.a.t.f fVar = mg1Var.m;
        lg1Var.k = fVar;
        if (fVar != null) {
            lg1Var.f5849e = fVar.f2998b;
            lg1Var.l = fVar.f2999c;
        }
        lg1Var.p = mg1Var.p;
        lg1Var.q = mg1Var.f6044c;
        lg1Var.f5847c = strOptString;
        Bundle bundle = ds2Var.n;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        Bundle bundle3 = bundle2.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        Bundle bundle4 = bundle3 == null ? new Bundle() : new Bundle(bundle3);
        bundle4.putInt("gw", 1);
        String strOptString2 = wf1Var.u.optString("mad_hac", null);
        if (strOptString2 != null) {
            bundle4.putString("mad_hac", strOptString2);
        }
        String strOptString3 = wf1Var.u.optString("adJson", null);
        if (strOptString3 != null) {
            bundle4.putString("_ad", strOptString3);
        }
        bundle4.putBoolean("_noRefresh", true);
        Iterator<String> itKeys = wf1Var.C.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString4 = wf1Var.C.optString(next, null);
            if (next != null) {
                bundle4.putString(next, strOptString4);
            }
        }
        bundle2.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle4);
        ds2 ds2Var2 = mg1Var.f6045d;
        lg1Var.f5845a = new ds2(ds2Var2.f4172b, ds2Var2.f4173c, bundle4, ds2Var2.f4175e, ds2Var2.f, ds2Var2.g, ds2Var2.h, ds2Var2.i, ds2Var2.j, ds2Var2.k, ds2Var2.l, ds2Var2.m, bundle2, ds2Var2.o, ds2Var2.p, ds2Var2.q, ds2Var2.r, ds2Var2.s, ds2Var2.t, ds2Var2.u, ds2Var2.v, ds2Var2.w, ds2Var2.x);
        mg1 mg1VarA = lg1Var.a();
        Bundle bundle5 = new Bundle();
        zf1 zf1Var = hg1Var.f4989b.f4770b;
        Bundle bundle6 = new Bundle();
        bundle6.putStringArrayList("nofill_urls", new ArrayList<>(zf1Var.f8745a));
        bundle6.putInt("refresh_interval", zf1Var.f8747c);
        bundle6.putString("gws_query_id", zf1Var.f8746b);
        bundle5.putBundle("parent_common_config", bundle6);
        String str = hg1Var.f4988a.f4324a.f;
        Bundle bundle7 = new Bundle();
        bundle7.putString("initial_ad_unit_id", str);
        bundle7.putString("allocation_id", wf1Var.v);
        bundle7.putStringArrayList("click_urls", new ArrayList<>(wf1Var.f8145c));
        bundle7.putStringArrayList("imp_urls", new ArrayList<>(wf1Var.f8146d));
        bundle7.putStringArrayList("manual_tracking_urls", new ArrayList<>(wf1Var.o));
        bundle7.putStringArrayList("fill_urls", new ArrayList<>(wf1Var.m));
        bundle7.putStringArrayList("video_start_urls", new ArrayList<>(wf1Var.g));
        bundle7.putStringArrayList("video_reward_urls", new ArrayList<>(wf1Var.h));
        bundle7.putStringArrayList("video_complete_urls", new ArrayList<>(wf1Var.i));
        bundle7.putString("transaction_id", wf1Var.j);
        bundle7.putString("valid_from_timestamp", wf1Var.k);
        bundle7.putBoolean("is_closable_area_disabled", wf1Var.K);
        if (wf1Var.l != null) {
            Bundle bundle8 = new Bundle();
            bundle8.putInt("rb_amount", wf1Var.l.f8162c);
            bundle8.putString("rb_type", wf1Var.l.f8161b);
            bundle7.putParcelableArray("rewards", new Bundle[]{bundle8});
        }
        bundle5.putBundle("parent_ad_config", bundle7);
        return c(mg1VarA, bundle5);
    }

    public abstract ct1<AdT> c(mg1 mg1Var, Bundle bundle);
}
