.class public abstract Lc/d/b/a/e/a/tm2;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/vm2;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 2

    const/4 p4, 0x0

    const/4 v0, 0x1

    const/4 v1, 0x0

    packed-switch p1, :pswitch_data_0

    return v1

    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/u0;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/v0;

    move-result-object p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/vm2;->S0(Lc/d/b/a/e/a/v0;)V

    goto :goto_0

    .line 1
    :pswitch_1
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    if-eqz p1, :cond_0

    move v1, v0

    .line 2
    :cond_0
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/vm2;->F0(Z)V

    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto :goto_4

    :pswitch_2
    invoke-interface {p0}, Lc/d/b/a/e/a/vm2;->g()Lc/d/b/a/e/a/x0;

    move-result-object p1

    goto :goto_3

    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    const-string p4, "com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback"

    invoke-interface {p2, p4}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p4

    instance-of v1, p4, Lc/d/b/a/e/a/an2;

    if-eqz v1, :cond_2

    check-cast p4, Lc/d/b/a/e/a/an2;

    goto :goto_1

    :cond_2
    new-instance p4, Lc/d/b/a/e/a/zm2;

    invoke-direct {p4, p2}, Lc/d/b/a/e/a/zm2;-><init>(Landroid/os/IBinder;)V

    :goto_1
    invoke-interface {p0, p1, p4}, Lc/d/b/a/e/a/vm2;->x1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/an2;)V

    goto :goto_0

    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    const-string p2, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/ym2;

    if-eqz p4, :cond_4

    move-object p4, p2

    check-cast p4, Lc/d/b/a/e/a/ym2;

    goto :goto_2

    :cond_4
    new-instance p4, Lc/d/b/a/e/a/ym2;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/ym2;-><init>(Landroid/os/IBinder;)V

    :goto_2
    invoke-interface {p0, p4}, Lc/d/b/a/e/a/vm2;->L2(Lc/d/b/a/e/a/ym2;)V

    goto :goto_0

    :pswitch_5
    invoke-interface {p0}, Lc/d/b/a/e/a/vm2;->c()Lc/d/b/a/e/a/t;

    move-result-object p1

    :goto_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    :goto_4
    return v0

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
