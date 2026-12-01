package b.a0;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f414c;

    public h(int i, Notification notification, int i2) {
        this.f412a = i;
        this.f414c = notification;
        this.f413b = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f412a == hVar.f412a && this.f413b == hVar.f413b) {
            return this.f414c.equals(hVar.f414c);
        }
        return false;
    }

    public int hashCode() {
        return this.f414c.hashCode() + (((this.f412a * 31) + this.f413b) * 31);
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f412a + ", mForegroundServiceType=" + this.f413b + ", mNotification=" + this.f414c + '}';
    }
}
