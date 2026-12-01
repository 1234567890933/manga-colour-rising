package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class pq implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f6740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f6741e;
    public final /* synthetic */ qq f;

    public pq(qq qqVar, String str, String str2, String str3, String str4) {
        this.f = qqVar;
        this.f6738b = str;
        this.f6739c = str2;
        this.f6740d = str3;
        this.f6741e = str4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    @Override // java.lang.Runnable
    public final void run() {
        byte b2;
        HashMap map = new HashMap();
        map.put("event", "precacheCanceled");
        map.put("src", this.f6738b);
        if (!TextUtils.isEmpty(this.f6739c)) {
            map.put("cachedSrc", this.f6739c);
        }
        switch (this.f6740d) {
            case "interrupted":
                b2 = 3;
                break;
            case "badUrl":
                b2 = 8;
                break;
            case "inProgress":
                b2 = 2;
                break;
            case "downloadTimeout":
                b2 = 9;
                break;
            case "contentLengthMissing":
                b2 = 0;
                break;
            case "playerFailed":
                b2 = 5;
                break;
            case "sizeExceeded":
                b2 = 11;
                break;
            case "externalAbort":
                b2 = 10;
                break;
            case "noop":
                b2 = 4;
                break;
            case "error":
                b2 = 1;
                break;
            case "expireFailed":
                b2 = 6;
                break;
            case "noCacheDir":
                b2 = 7;
                break;
            default:
                b2 = -1;
                break;
        }
        String str = "internal";
        switch (b2) {
            case 6:
            case 7:
                str = "io";
                break;
            case 8:
            case 9:
                str = "network";
                break;
            case 10:
            case 11:
                str = "policy";
                break;
        }
        map.put("type", str);
        map.put("reason", this.f6740d);
        if (!TextUtils.isEmpty(this.f6741e)) {
            map.put("message", this.f6741e);
        }
        qq.q(this.f, map);
    }
}
