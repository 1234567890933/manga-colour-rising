package c.d.b.a.e.a;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class x61 implements o81<y61> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f8309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mg1 f8310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PackageInfo f8311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f8312d;

    public x61(dt1 dt1Var, mg1 mg1Var, PackageInfo packageInfo, c.d.b.a.a.v.b.v0 v0Var) {
        this.f8309a = dt1Var;
        this.f8310b = mg1Var;
        this.f8311c = packageInfo;
        this.f8312d = v0Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<y61> zza() {
        return this.f8309a.d(new Callable(this) { // from class: c.d.b.a.e.a.t61

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final x61 f7417a;

            {
                this.f7417a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                final x61 x61Var = this.f7417a;
                final ArrayList<String> arrayList = x61Var.f8310b.g;
                if (arrayList == null) {
                    return u61.f7633a;
                }
                return arrayList.isEmpty() ? v61.f7864a : new y61(x61Var, arrayList) { // from class: c.d.b.a.e.a.w61

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final x61 f8092a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ArrayList f8093b;

                    {
                        this.f8092a = x61Var;
                        this.f8093b = arrayList;
                    }

                    /* JADX WARN: Code duplicated, block: B:60:0x010c  */
                    @Override // c.d.b.a.e.a.n81
                    public final void c(Bundle bundle) {
                        String str;
                        String str2;
                        JSONArray jSONArrayOptJSONArray;
                        String str3;
                        x61 x61Var2 = this.f8092a;
                        ArrayList<String> arrayList2 = this.f8093b;
                        Bundle bundle2 = bundle;
                        Objects.requireNonNull(x61Var2);
                        bundle2.putInt("native_version", 3);
                        bundle2.putStringArrayList("native_templates", arrayList2);
                        bundle2.putStringArrayList("native_custom_templates", x61Var2.f8310b.h);
                        String str4 = "landscape";
                        if (x61Var2.f8310b.i.f3635b > 3) {
                            bundle2.putBoolean("enable_native_media_orientation", true);
                            int i = x61Var2.f8310b.i.i;
                            if (i == 1) {
                                str3 = "any";
                            } else if (i == 2) {
                                str3 = "landscape";
                            } else if (i != 3) {
                                str3 = i != 4 ? "unknown" : "square";
                            } else {
                                str3 = "portrait";
                            }
                            if (!"unknown".equals(str3)) {
                                bundle2.putString("native_media_orientation", str3);
                            }
                        }
                        int i2 = x61Var2.f8310b.i.f3637d;
                        if (i2 == 0) {
                            str4 = "any";
                        } else if (i2 == 1) {
                            str4 = "portrait";
                        } else if (i2 != 2) {
                            str4 = "unknown";
                        }
                        if (!"unknown".equals(str4)) {
                            bundle2.putString("native_image_orientation", str4);
                        }
                        bundle2.putBoolean("native_multiple_images", x61Var2.f8310b.i.f3638e);
                        bundle2.putBoolean("use_custom_mute", x61Var2.f8310b.i.h);
                        PackageInfo packageInfo = x61Var2.f8311c;
                        int i3 = packageInfo == null ? 0 : packageInfo.versionCode;
                        if (i3 > x61Var2.f8312d.k()) {
                            x61Var2.f8312d.P();
                            x61Var2.f8312d.c0(i3);
                        }
                        JSONObject jSONObjectA = x61Var2.f8312d.A();
                        String string = null;
                        if (jSONObjectA != null && (jSONArrayOptJSONArray = jSONObjectA.optJSONArray(x61Var2.f8310b.f)) != null) {
                            string = jSONArrayOptJSONArray.toString();
                        }
                        if (!TextUtils.isEmpty(string)) {
                            bundle2.putString("native_advanced_settings", string);
                        }
                        int i4 = x61Var2.f8310b.k;
                        if (i4 > 1) {
                            bundle2.putInt("max_num_ads", i4);
                        }
                        v9 v9Var = x61Var2.f8310b.f6043b;
                        if (v9Var != null) {
                            if (TextUtils.isEmpty(v9Var.f7873d)) {
                                if (v9Var.f7871b >= 2) {
                                    int i5 = v9Var.f7874e;
                                    if (i5 == 2 || i5 != 3) {
                                        str = "l";
                                    } else {
                                        str = "p";
                                    }
                                } else {
                                    int i6 = v9Var.f7872c;
                                    if (i6 != 1) {
                                        if (i6 != 2) {
                                            StringBuilder sb = new StringBuilder(52);
                                            sb.append("Instream ad video aspect ratio ");
                                            sb.append(i6);
                                            sb.append(" is wrong.");
                                            b.v.c.n1(sb.toString());
                                        } else {
                                            str = "p";
                                        }
                                    }
                                    str = "l";
                                }
                                str2 = "ia_var";
                            } else {
                                str = v9Var.f7873d;
                                str2 = "ad_tag";
                            }
                            bundle2.putString(str2, str);
                            bundle2.putBoolean("instr", true);
                        }
                        if (x61Var2.f8310b.a() != null) {
                            bundle2.putBoolean("has_delayed_banner_listener", true);
                        }
                    }
                };
            }
        });
    }
}
