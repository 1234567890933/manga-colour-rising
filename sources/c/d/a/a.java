package c.d.a;

import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes.dex */
public enum a {
    INVALID_REQUEST("Invalid Ad request."),
    NO_FILL("Ad request successful, but no ad returned due to lack of ad inventory."),
    NETWORK_ERROR("A network error occurred."),
    INTERNAL_ERROR("There was an internal error.");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2927b;

    a(String str) {
        this.f2927b = str;
    }

    @Override // java.lang.Enum
    @RecentlyNonNull
    public String toString() {
        return this.f2927b;
    }
}
