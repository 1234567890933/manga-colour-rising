.class public abstract Lc/d/b/a/e/a/ge;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/he;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 2

    const/4 p4, 0x1

    if-eq p1, p4, :cond_5

    const/4 v0, 0x2

    const/4 v1, 0x0

    if-eq p1, v0, :cond_4

    const/4 v0, 0x3

    if-eq p1, v0, :cond_3

    const/4 v0, 0x4

    if-eq p1, v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_1

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    const-string p2, "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd"

    .line 1
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/gd;

    if-eqz v0, :cond_2

    move-object p1, p2

    check-cast p1, Lc/d/b/a/e/a/gd;

    goto :goto_0

    :cond_2
    new-instance p2, Lc/d/b/a/e/a/fd;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/fd;-><init>(Landroid/os/IBinder;)V

    move-object p1, p2

    .line 2
    :goto_0
    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/rw0;

    .line 3
    iget-object v0, p2, Lc/d/b/a/e/a/rw0;->c:Lc/d/b/a/e/a/sw0;

    .line 4
    iput-object p1, v0, Lc/d/b/a/e/a/sw0;->d:Lc/d/b/a/e/a/gd;

    .line 5
    iget-object p1, p2, Lc/d/b/a/e/a/rw0;->b:Lc/d/b/a/e/a/kv0;

    iget-object p1, p1, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p1, Lc/d/b/a/e/a/ex0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ex0;->h()V

    goto :goto_1

    .line 6
    :cond_3
    sget-object p1, Lc/d/b/a/e/a/xr2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xr2;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/rw0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/rw0;->s(Lc/d/b/a/e/a/xr2;)V

    goto :goto_1

    :cond_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/rw0;

    .line 7
    iget-object p2, p2, Lc/d/b/a/e/a/rw0;->b:Lc/d/b/a/e/a/kv0;

    iget-object p2, p2, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p2, Lc/d/b/a/e/a/ex0;

    invoke-virtual {p2, v1, p1}, Lc/d/b/a/e/a/ex0;->u3(ILjava/lang/String;)V

    goto :goto_1

    .line 8
    :cond_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/rw0;

    .line 9
    iget-object v0, p2, Lc/d/b/a/e/a/rw0;->c:Lc/d/b/a/e/a/sw0;

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 10
    iput-object p1, v0, Lc/d/b/a/e/a/sw0;->c:Landroid/view/View;

    .line 11
    iget-object p1, p2, Lc/d/b/a/e/a/rw0;->b:Lc/d/b/a/e/a/kv0;

    iget-object p1, p1, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast p1, Lc/d/b/a/e/a/ex0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ex0;->h()V

    .line 12
    :goto_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    return p4
.end method
