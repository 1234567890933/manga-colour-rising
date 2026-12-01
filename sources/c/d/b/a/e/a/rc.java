package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class rc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f7054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f7055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f7056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<String> f7057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<String> f7058e;
    public final List<String> f;
    public final String g;
    public final List<String> h;
    public final List<String> i;
    public final List<String> j;
    public final List<String> k;
    public final String l;

    public rc(JSONObject jSONObject) throws JSONException {
        List<String> listA;
        jSONObject.optString("id");
        JSONArray jSONArray = jSONObject.getJSONArray("adapters");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        this.f7054a = Collections.unmodifiableList(arrayList);
        jSONObject.optString("allocation_id", null);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        tc tcVar = uVar.t;
        this.f7055b = tc.a(jSONObject, "clickurl");
        tc tcVar2 = uVar.t;
        this.f7056c = tc.a(jSONObject, "imp_urls");
        tc tcVar3 = uVar.t;
        this.f7057d = tc.a(jSONObject, "downloaded_imp_urls");
        tc tcVar4 = uVar.t;
        this.f = tc.a(jSONObject, "fill_urls");
        tc tcVar5 = uVar.t;
        this.h = tc.a(jSONObject, "video_start_urls");
        tc tcVar6 = uVar.t;
        this.j = tc.a(jSONObject, "video_complete_urls");
        tc tcVar7 = uVar.t;
        this.i = tc.a(jSONObject, "video_reward_urls");
        jSONObject.optString("transaction_id");
        jSONObject.optString("valid_from_timestamp");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad");
        if (jSONObjectOptJSONObject != null) {
            tc tcVar8 = uVar.t;
            listA = tc.a(jSONObjectOptJSONObject, "manual_impression_urls");
        } else {
            listA = null;
        }
        this.f7058e = listA;
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.toString();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        this.g = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.toString() : null;
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject2.optString("class_name");
        }
        jSONObject.optString("html_template", null);
        jSONObject.optString("ad_base_url", null);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("assets");
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject3.toString();
        }
        tc tcVar9 = uVar.t;
        this.k = tc.a(jSONObject, "template_ids");
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("ad_loader_options");
        if (jSONObjectOptJSONObject4 != null) {
            jSONObjectOptJSONObject4.toString();
        }
        this.l = jSONObject.optString("response_type", null);
        jSONObject.optLong("ad_network_timeout_millis", -1L);
    }
}
