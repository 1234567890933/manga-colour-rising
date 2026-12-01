package c.d.b.a.e.a;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ao0 extends uc2 implements IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final co0 f3536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yn0 f3537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<Long, vn0> f3538d;

    public ao0(co0 co0Var, yn0 yn0Var) {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
        this.f3538d = new HashMap();
        this.f3536b = co0Var;
        this.f3537c = yn0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    public static ds2 D3(Map<String, String> map) {
        int i;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        ArrayList arrayList = new ArrayList();
        Bundle bundle3 = new Bundle();
        Bundle bundle4 = new Bundle();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str = map.get("ad_request");
        boolean zNextBoolean = false;
        int i2 = -1;
        String str2 = null;
        int iNextInt = 60000;
        if (str == null) {
            return new ds2(8, -1L, bundle2, -1, arrayList, false, -1, false, null, null, null, null, bundle3, bundle4, arrayList2, null, null, false, null, -1, null, arrayList3, 60000);
        }
        JsonReader jsonReader = new JsonReader(new StringReader(Uri.decode(str)));
        try {
            jsonReader.beginObject();
            i = -1;
            while (jsonReader.hasNext()) {
                try {
                    switch (jsonReader.nextName()) {
                        case "extras":
                            jsonReader.beginObject();
                            Bundle bundle5 = new Bundle();
                            while (jsonReader.hasNext()) {
                                bundle5.putString(jsonReader.nextName(), jsonReader.nextString());
                            }
                            jsonReader.endObject();
                            bundle2 = bundle5;
                            break;
                        case "keywords":
                            jsonReader.beginArray();
                            ArrayList arrayList4 = new ArrayList();
                            while (jsonReader.hasNext()) {
                                arrayList4.add(jsonReader.nextString());
                            }
                            jsonReader.endArray();
                            arrayList = arrayList4;
                            break;
                        case "isTestDevice":
                            zNextBoolean = jsonReader.nextBoolean();
                            break;
                        case "tagForChildDirectedTreatment":
                            if (!jsonReader.nextBoolean()) {
                                i = 0;
                                break;
                            } else {
                                i = 1;
                                break;
                            }
                            break;
                        case "tagForUnderAgeOfConsent":
                            if (!jsonReader.nextBoolean()) {
                                i2 = 0;
                                break;
                            } else {
                                i2 = 1;
                                break;
                            }
                            break;
                        case "maxAdContentRating":
                            String strNextString = jsonReader.nextString();
                            if (!c.d.b.a.a.o.f2975b.contains(strNextString)) {
                                break;
                            } else {
                                str2 = strNextString;
                                break;
                            }
                            break;
                        case "httpTimeoutMillis":
                            iNextInt = jsonReader.nextInt();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                } catch (IOException unused) {
                    b.v.c.h1("Ad Request json was malformed, parsing ended early.");
                }
            }
            jsonReader.endObject();
        } catch (IOException unused2) {
            i = -1;
        }
        ArrayList arrayList5 = arrayList;
        boolean z = zNextBoolean;
        int i3 = i2;
        String str3 = str2;
        int i4 = iNextInt;
        Bundle bundle6 = bundle3.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle6 == null) {
            bundle3.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle2);
            bundle = bundle2;
        } else {
            bundle = bundle6;
        }
        return new ds2(8, -1L, bundle, -1, arrayList5, z, i, false, null, null, null, null, bundle3, bundle4, arrayList2, null, null, false, null, i3, str3, arrayList3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0213 A[PHI: r1
      0x0213: PHI (r1v32 c.d.b.a.e.a.vn0) = (r1v19 c.d.b.a.e.a.vn0), (r1v36 c.d.b.a.e.a.vn0) binds: [B:75:0x0203, B:58:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x0240 A[PHI: r2
      0x0240: PHI (r2v66 c.d.b.a.e.a.vn0) = (r2v45 c.d.b.a.e.a.vn0), (r2v69 c.d.b.a.e.a.vn0) binds: [B:79:0x0224, B:61:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x025f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0271  */
    /* JADX WARN: Failed to find 'out' block for switch in B:49:0x00e4. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        String strConcat;
        String str;
        StringBuilder sb;
        String str2;
        vn0 vn0Var;
        yn0 yn0Var;
        xn0 xn0Var;
        vn0 vn0Var2;
        String str3;
        String string;
        yn0 yn0Var2;
        xn0 xn0Var2;
        byte b2 = 0;
        if (i == 1) {
            String string2 = parcel.readString();
            o2<Boolean> o2Var = w2.w5;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                String strValueOf = String.valueOf(string2);
                b.v.c.w0(strValueOf.length() != 0 ? "Received H5 gmsg: ".concat(strValueOf) : new String("Received H5 gmsg: "));
                Uri uri = Uri.parse(string2);
                c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                Map<String, String> mapM = c.d.b.a.a.v.b.g1.m(uri);
                String str4 = mapM.get("action");
                if (TextUtils.isEmpty(str4)) {
                    strConcat = "H5 gmsg did not contain an action";
                } else {
                    str4.hashCode();
                    String str5 = "initialize";
                    if (str4.equals("initialize")) {
                        this.f3538d.clear();
                        this.f3537c.e(new xn0(str5));
                    } else if (str4.equals("dispose_all")) {
                        Iterator<vn0> it = this.f3538d.values().iterator();
                        while (it.hasNext()) {
                            it.next().b();
                        }
                        this.f3538d.clear();
                    } else {
                        String str6 = mapM.get("obj_id");
                        try {
                            str6.getClass();
                            long j = Long.parseLong(str6);
                            switch (str4.hashCode()) {
                                case -1790951212:
                                    b2 = !str4.equals("show_interstitial_ad") ? (byte) -1 : (byte) 2;
                                    break;
                                case -1266374734:
                                    b2 = !str4.equals("show_rewarded_ad") ? (byte) -1 : (byte) 5;
                                    break;
                                case -257098725:
                                    b2 = !str4.equals("load_rewarded_ad") ? (byte) -1 : (byte) 4;
                                    break;
                                case 393881811:
                                    if (!str4.equals("create_interstitial_ad")) {
                                        b2 = -1;
                                    }
                                    break;
                                case 585513149:
                                    b2 = !str4.equals("load_interstitial_ad") ? (byte) -1 : (byte) 1;
                                    break;
                                case 1671767583:
                                    b2 = !str4.equals("dispose") ? (byte) -1 : (byte) 6;
                                    break;
                                case 2109237041:
                                    b2 = !str4.equals("create_rewarded_ad") ? (byte) -1 : (byte) 3;
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            String str7 = "creation";
                            String str8 = "rewarded";
                            String str9 = "interstitial";
                            switch (b2) {
                                case 0:
                                    if (this.f3538d.size() < ((Integer) ct2Var.f.a(w2.x5)).intValue()) {
                                        Map<Long, vn0> map = this.f3538d;
                                        Long lValueOf = Long.valueOf(j);
                                        if (map.containsKey(lValueOf)) {
                                            b.v.c.h1("Could not create H5 ad, object ID already exists");
                                        } else {
                                            str = mapM.get("ad_unit");
                                            if (!TextUtils.isEmpty(str)) {
                                                su suVarA = this.f3536b.a();
                                                suVarA.f7359a = Long.valueOf(j);
                                                Objects.requireNonNull(str);
                                                suVarA.f7360b = str;
                                                tu tuVarA = suVarA.a();
                                                long jLongValue = tuVarA.f7569a.longValue();
                                                uu uuVar = tuVarA.f7571c;
                                                this.f3538d.put(lValueOf, new eo0(jLongValue, uuVar.f7787a, new yn0(uuVar.f7788b), uuVar.g, tuVarA.f7570b));
                                                yn0 yn0Var3 = this.f3537c;
                                                Objects.requireNonNull(yn0Var3);
                                                xn0 xn0Var3 = new xn0(str7);
                                                xn0Var3.f8400a = Long.valueOf(j);
                                                xn0Var3.f8402c = "nativeObjectCreated";
                                                yn0Var3.e(xn0Var3);
                                                sb = new StringBuilder(str.length() + 59);
                                                str2 = "Created H5 interstitial #";
                                                sb.append(str2);
                                                sb.append(j);
                                                sb.append(" with ad unit ");
                                                sb.append(str);
                                                string = sb.toString();
                                                b.v.c.w0(string);
                                            }
                                            str3 = "Could not create H5 ad, missing ad unit id";
                                        }
                                        this.f3537c.a(j);
                                    } else {
                                        str3 = "Could not create H5 ad, too many existing objects";
                                    }
                                    b.v.c.t1(str3);
                                    this.f3537c.a(j);
                                    break;
                                case 1:
                                    vn0Var = this.f3538d.get(Long.valueOf(j));
                                    if (vn0Var != null) {
                                        vn0Var.c(D3(mapM));
                                    } else {
                                        b.v.c.h1("Could not load H5 ad, object ID does not exist");
                                        yn0Var = this.f3537c;
                                        Objects.requireNonNull(yn0Var);
                                        xn0Var = new xn0(str9);
                                        xn0Var.f8400a = Long.valueOf(j);
                                        xn0Var.f8402c = "onNativeAdObjectNotAvailable";
                                        yn0Var.e(xn0Var);
                                    }
                                    break;
                                case 2:
                                    vn0Var2 = this.f3538d.get(Long.valueOf(j));
                                    if (vn0Var2 != null) {
                                        vn0Var2.a();
                                    } else {
                                        b.v.c.h1("Could not show H5 ad, object ID does not exist");
                                        yn0Var = this.f3537c;
                                        Objects.requireNonNull(yn0Var);
                                        xn0Var = new xn0(str9);
                                        xn0Var.f8400a = Long.valueOf(j);
                                        xn0Var.f8402c = "onNativeAdObjectNotAvailable";
                                        yn0Var.e(xn0Var);
                                    }
                                    break;
                                case 3:
                                    if (this.f3538d.size() < ((Integer) ct2Var.f.a(w2.x5)).intValue()) {
                                        Map<Long, vn0> map2 = this.f3538d;
                                        Long lValueOf2 = Long.valueOf(j);
                                        if (map2.containsKey(lValueOf2)) {
                                            b.v.c.h1("Could not create H5 ad, object ID already exists");
                                        } else {
                                            str = mapM.get("ad_unit");
                                            if (!TextUtils.isEmpty(str)) {
                                                su suVarA2 = this.f3536b.a();
                                                suVarA2.f7359a = Long.valueOf(j);
                                                Objects.requireNonNull(str);
                                                suVarA2.f7360b = str;
                                                tu tuVarA2 = suVarA2.a();
                                                long jLongValue2 = tuVarA2.f7569a.longValue();
                                                uu uuVar2 = tuVarA2.f7571c;
                                                this.f3538d.put(lValueOf2, new ho0(jLongValue2, uuVar2.f7787a, new yn0(uuVar2.f7788b), uuVar2.g, tuVarA2.f7570b));
                                                yn0 yn0Var4 = this.f3537c;
                                                Objects.requireNonNull(yn0Var4);
                                                xn0 xn0Var4 = new xn0(str7);
                                                xn0Var4.f8400a = Long.valueOf(j);
                                                xn0Var4.f8402c = "nativeObjectCreated";
                                                yn0Var4.e(xn0Var4);
                                                sb = new StringBuilder(str.length() + 55);
                                                str2 = "Created H5 rewarded #";
                                                sb.append(str2);
                                                sb.append(j);
                                                sb.append(" with ad unit ");
                                                sb.append(str);
                                                string = sb.toString();
                                                b.v.c.w0(string);
                                            }
                                            str3 = "Could not create H5 ad, missing ad unit id";
                                        }
                                        this.f3537c.a(j);
                                    } else {
                                        str3 = "Could not create H5 ad, too many existing objects";
                                    }
                                    b.v.c.t1(str3);
                                    this.f3537c.a(j);
                                    break;
                                case 4:
                                    vn0Var = this.f3538d.get(Long.valueOf(j));
                                    if (vn0Var != null) {
                                        vn0Var.c(D3(mapM));
                                    } else {
                                        b.v.c.h1("Could not load H5 ad, object ID does not exist");
                                        yn0Var2 = this.f3537c;
                                        Objects.requireNonNull(yn0Var2);
                                        xn0Var2 = new xn0(str8);
                                        xn0Var2.f8400a = Long.valueOf(j);
                                        xn0Var2.f8402c = "onNativeAdObjectNotAvailable";
                                        yn0Var2.e(xn0Var2);
                                    }
                                    break;
                                case 5:
                                    vn0Var2 = this.f3538d.get(Long.valueOf(j));
                                    if (vn0Var2 != null) {
                                        vn0Var2.a();
                                    } else {
                                        b.v.c.h1("Could not show H5 ad, object ID does not exist");
                                        yn0Var2 = this.f3537c;
                                        Objects.requireNonNull(yn0Var2);
                                        xn0Var2 = new xn0(str8);
                                        xn0Var2.f8400a = Long.valueOf(j);
                                        xn0Var2.f8402c = "onNativeAdObjectNotAvailable";
                                        yn0Var2.e(xn0Var2);
                                    }
                                    break;
                                case 6:
                                    Map<Long, vn0> map3 = this.f3538d;
                                    Long lValueOf3 = Long.valueOf(j);
                                    vn0 vn0Var3 = map3.get(lValueOf3);
                                    if (vn0Var3 != null) {
                                        vn0Var3.b();
                                        this.f3538d.remove(lValueOf3);
                                        StringBuilder sb2 = new StringBuilder(36);
                                        sb2.append("Disposed H5 ad #");
                                        sb2.append(j);
                                        string = sb2.toString();
                                        b.v.c.w0(string);
                                    } else {
                                        strConcat = "Could not dispose H5 ad, object ID does not exist";
                                    }
                                    break;
                                default:
                                    strConcat = str4.length() == 0 ? new String("H5 gmsg contained invalid action: ") : "H5 gmsg contained invalid action: ".concat(str4);
                                    break;
                            }
                        } catch (NullPointerException | NumberFormatException unused) {
                            String strValueOf2 = String.valueOf(str6);
                            strConcat = strValueOf2.length() != 0 ? "H5 gmsg did not contain a valid object id: ".concat(strValueOf2) : new String("H5 gmsg did not contain a valid object id: ");
                        }
                    }
                }
                b.v.c.h1(strConcat);
            }
        } else {
            if (i != 2) {
                return false;
            }
            this.f3538d.clear();
        }
        parcel2.writeNoException();
        return true;
    }
}
