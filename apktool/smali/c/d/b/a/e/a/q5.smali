.class public final Lc/d/b/a/e/a/q5;
.super Lc/d/b/a/e/a/tc2;
.source ""

# interfaces
.implements Landroid/os/IInterface;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/a/tc2;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final P1(Lc/d/b/a/c/a;Lc/d/b/a/c/a;Lc/d/b/a/c/a;I)Landroid/os/IBinder;
    .locals 0

    invoke-virtual {p0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object p4

    invoke-static {p4, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-static {p4, p2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-static {p4, p3}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const p1, 0xc8a7ad0

    invoke-virtual {p4, p1}, Landroid/os/Parcel;->writeInt(I)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1, p4}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    return-object p2
.end method
