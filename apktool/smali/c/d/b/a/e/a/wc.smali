.class public abstract Lc/d/b/a/e/a/wc;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/xc;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public static D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    const-string v0, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator"

    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/xc;

    if-eqz v1, :cond_1

    check-cast v0, Lc/d/b/a/e/a/xc;

    return-object v0

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/vc;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/vc;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 1

    const/4 p4, 0x1

    if-eq p1, p4, :cond_3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_2

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    const/4 v0, 0x4

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/uc;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/uc;->i0(Ljava/lang/String;)Z

    move-result p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 1
    :goto_0
    sget-object p2, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto :goto_2

    .line 2
    :cond_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/uc;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/uc;->E(Ljava/lang/String;)Lc/d/b/a/e/a/ue;

    move-result-object p1

    goto :goto_1

    :cond_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/uc;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/uc;->w(Ljava/lang/String;)Z

    move-result p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto :goto_0

    :cond_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/uc;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/uc;->t(Ljava/lang/String;)Lc/d/b/a/e/a/ad;

    move-result-object p1

    :goto_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    :goto_2
    return p4
.end method
