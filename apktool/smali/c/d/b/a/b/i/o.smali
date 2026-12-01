.class public final Lc/d/b/a/b/i/o;
.super Lc/d/b/a/e/c/a;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/q;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.common.internal.IGoogleCertificatesApi"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/c/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final c3(Lc/d/b/a/b/y;)Lc/d/b/a/b/a0;
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/c/a;->h0()Landroid/os/Parcel;

    move-result-object v0

    .line 1
    sget v1, Lc/d/b/a/e/c/c;->a:I

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lc/d/b/a/b/y;->writeToParcel(Landroid/os/Parcel;I)V

    const/4 p1, 0x6

    .line 2
    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/c/a;->X(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object p1

    sget-object v0, Lc/d/b/a/b/a0;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p1, v0}, Lc/d/b/a/e/c/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/b/a/b/a0;

    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    return-object v0
.end method

.method public final g()Z
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/c/a;->h0()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x7

    invoke-virtual {p0, v1, v0}, Lc/d/b/a/e/c/a;->X(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    .line 1
    sget v1, Lc/d/b/a/e/c/c;->a:I

    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 2
    :goto_0
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    return v1
.end method

.method public final u0(Lc/d/b/a/b/c0;Lc/d/b/a/c/a;)Z
    .locals 3

    invoke-virtual {p0}, Lc/d/b/a/e/c/a;->h0()Landroid/os/Parcel;

    move-result-object v0

    .line 1
    sget v1, Lc/d/b/a/e/c/c;->a:I

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v2, 0x0

    invoke-virtual {p1, v0, v2}, Lc/d/b/a/b/c0;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    invoke-static {v0, p2}, Lc/d/b/a/e/c/c;->b(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 p1, 0x5

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/c/a;->X(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object p1

    .line 3
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    move v1, v2

    .line 4
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    return v1
.end method
