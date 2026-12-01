.class public final Lc/d/b/a/b/i/j0;
.super Lc/d/b/a/e/c/a;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/k0;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.common.internal.ICertData"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/c/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final c()I
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/c/a;->h0()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {p0, v1, v0}, Lc/d/b/a/e/c/a;->X(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    return v1
.end method

.method public final e()Lc/d/b/a/c/a;
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/c/a;->h0()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v1, v0}, Lc/d/b/a/e/c/a;->X(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0}, Lc/a/a/a/a;->n(Landroid/os/Parcel;)Lc/d/b/a/c/a;

    move-result-object v0

    return-object v0
.end method
