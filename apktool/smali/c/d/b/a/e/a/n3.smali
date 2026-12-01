.class public final Lc/d/b/a/e/a/n3;
.super Lc/d/b/a/e/a/tc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o3;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/a/tc2;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final W1(Lc/d/b/a/e/a/m3;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    return-void
.end method
