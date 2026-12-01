.class public final Lc/d/b/a/e/a/zf;
.super Lc/d/b/a/e/a/tc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/bg;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.offline.IOfflineUtils"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/a/tc2;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final g()V
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x3

    invoke-virtual {p0, v1, v0}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    return-void
.end method

.method public final l0(Landroid/content/Intent;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lc/d/b/a/e/a/vc2;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    return-void
.end method

.method public final p0(Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-virtual {v0, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {v0, p3}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    const/4 p1, 0x2

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    return-void
.end method
