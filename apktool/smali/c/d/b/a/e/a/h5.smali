.class public final Lc/d/b/a/e/a/h5;
.super Lc/d/b/a/e/a/tc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/j5;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.formats.client.IMediaContent"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/a/tc2;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final g()Lc/d/b/a/c/a;
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x4

    invoke-virtual {p0, v1, v0}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0}, Lc/a/a/a/a;->n(Landroid/os/Parcel;)Lc/d/b/a/c/a;

    move-result-object v0

    return-object v0
.end method

.method public final h()Lc/d/b/a/e/a/a1;
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x7

    invoke-virtual {p0, v1, v0}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v1

    invoke-static {v1}, Lc/d/b/a/e/a/z0;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/a1;

    move-result-object v1

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    return-object v1
.end method
