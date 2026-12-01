.class public abstract Lc/d/b/a/e/a/s;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/t;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.client.IAdManager"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 2

    const/4 p4, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x0

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    return v0

    :pswitch_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const-string p2, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/f0;

    if-eqz v0, :cond_1

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/f0;

    goto :goto_0

    :cond_1
    new-instance v1, Lc/d/b/a/e/a/d0;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/d0;-><init>(Landroid/os/IBinder;)V

    :goto_0
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->F2(Lc/d/b/a/e/a/f0;)V

    goto/16 :goto_11

    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/t;->X0(Lc/d/b/a/c/a;)V

    goto/16 :goto_11

    :pswitch_3
    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    if-nez p2, :cond_2

    goto :goto_1

    :cond_2
    const-string v0, "com.google.android.gms.ads.internal.client.IAdLoadCallback"

    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/j;

    if-eqz v1, :cond_3

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/a/j;

    goto :goto_1

    :cond_3
    new-instance v1, Lc/d/b/a/e/a/h;

    invoke-direct {v1, p2}, Lc/d/b/a/e/a/h;-><init>(Landroid/os/IBinder;)V

    :goto_1
    invoke-interface {p0, p1, v1}, Lc/d/b/a/e/a/t;->H1(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/j;)V

    goto/16 :goto_11

    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_2

    :cond_4
    const-string p2, "com.google.android.gms.ads.internal.client.IOnPaidEventListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/v0;

    if-eqz v0, :cond_5

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/v0;

    goto :goto_2

    :cond_5
    new-instance v1, Lc/d/b/a/e/a/t0;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/t0;-><init>(Landroid/os/IBinder;)V

    :goto_2
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->o0(Lc/d/b/a/e/a/v0;)V

    goto/16 :goto_11

    :pswitch_5
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->o()Lc/d/b/a/e/a/x0;

    move-result-object p1

    goto/16 :goto_12

    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_6

    goto :goto_3

    :cond_6
    const-string p2, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback"

    .line 1
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/xm2;

    if-eqz v0, :cond_7

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/xm2;

    goto :goto_3

    :cond_7
    new-instance v1, Lc/d/b/a/e/a/wm2;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/wm2;-><init>(Landroid/os/IBinder;)V

    .line 2
    :goto_3
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->x2(Lc/d/b/a/e/a/xm2;)V

    goto/16 :goto_11

    :pswitch_7
    sget-object p1, Lc/d/b/a/e/a/os2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/os2;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/t;->a1(Lc/d/b/a/e/a/os2;)V

    goto/16 :goto_11

    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/t;->D1(Ljava/lang/String;)V

    goto/16 :goto_11

    :pswitch_9
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->j()Landroid/os/Bundle;

    move-result-object p1

    goto/16 :goto_c

    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_8

    goto :goto_4

    :cond_8
    const-string p2, "com.google.android.gms.ads.internal.client.IAdMetadataListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/w;

    if-eqz v0, :cond_9

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/w;

    goto :goto_4

    :cond_9
    new-instance v1, Lc/d/b/a/e/a/v;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/v;-><init>(Landroid/os/IBinder;)V

    :goto_4
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->p1(Lc/d/b/a/e/a/w;)V

    goto/16 :goto_11

    :pswitch_b
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->r()Ljava/lang/String;

    move-result-object p1

    goto/16 :goto_9

    .line 3
    :pswitch_c
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    if-eqz p1, :cond_a

    move v0, p4

    .line 4
    :cond_a
    invoke-interface {p0, v0}, Lc/d/b/a/e/a/t;->m0(Z)V

    goto/16 :goto_11

    :pswitch_d
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->A()Lc/d/b/a/e/a/g;

    move-result-object p1

    goto/16 :goto_12

    :pswitch_e
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->y()Lc/d/b/a/e/a/y;

    move-result-object p1

    goto/16 :goto_12

    :pswitch_f
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->q()Ljava/lang/String;

    move-result-object p1

    goto/16 :goto_9

    :pswitch_10
    sget-object p1, Lc/d/b/a/e/a/e1;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/e1;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/t;->h2(Lc/d/b/a/e/a/e1;)V

    goto/16 :goto_11

    :pswitch_11
    sget-object p1, Lc/d/b/a/e/a/d2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/d2;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/t;->T0(Lc/d/b/a/e/a/d2;)V

    goto/16 :goto_11

    :pswitch_12
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->O()Lc/d/b/a/e/a/a1;

    move-result-object p1

    goto/16 :goto_12

    :pswitch_13
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/t;->l2(Ljava/lang/String;)V

    goto/16 :goto_11

    :pswitch_14
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_b

    goto :goto_5

    :cond_b
    const-string p2, "com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener"

    .line 5
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/qi;

    if-eqz v0, :cond_c

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/qi;

    goto :goto_5

    :cond_c
    new-instance v1, Lc/d/b/a/e/a/pi;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/pi;-><init>(Landroid/os/IBinder;)V

    .line 6
    :goto_5
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->B3(Lc/d/b/a/e/a/qi;)V

    goto/16 :goto_11

    :pswitch_15
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->Q()Z

    move-result p1

    goto/16 :goto_f

    .line 7
    :pswitch_16
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    if-eqz p1, :cond_d

    move v0, p4

    .line 8
    :cond_d
    invoke-interface {p0, v0}, Lc/d/b/a/e/a/t;->f1(Z)V

    goto/16 :goto_11

    :pswitch_17
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_e

    goto :goto_6

    :cond_e
    const-string p2, "com.google.android.gms.ads.internal.client.ICorrelationIdProvider"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/c0;

    if-eqz v0, :cond_f

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/c0;

    goto :goto_6

    :cond_f
    new-instance v1, Lc/d/b/a/e/a/c0;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/c0;-><init>(Landroid/os/IBinder;)V

    :goto_6
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->n2(Lc/d/b/a/e/a/c0;)V

    goto/16 :goto_11

    :pswitch_18
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_10

    goto :goto_7

    :cond_10
    const-string p2, "com.google.android.gms.ads.internal.client.IAdClickListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/d;

    if-eqz v0, :cond_11

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/d;

    goto :goto_7

    :cond_11
    new-instance v1, Lc/d/b/a/e/a/c;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/c;-><init>(Landroid/os/IBinder;)V

    :goto_7
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->r2(Lc/d/b/a/e/a/d;)V

    goto/16 :goto_11

    :pswitch_19
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_12

    goto :goto_8

    :cond_12
    const-string p2, "com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener"

    .line 9
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/o3;

    if-eqz v0, :cond_13

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/o3;

    goto :goto_8

    :cond_13
    new-instance v1, Lc/d/b/a/e/a/n3;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/n3;-><init>(Landroid/os/IBinder;)V

    .line 10
    :goto_8
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->y0(Lc/d/b/a/e/a/o3;)V

    goto/16 :goto_11

    :pswitch_1a
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->z()Ljava/lang/String;

    move-result-object p1

    :goto_9
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    goto/16 :goto_13

    :pswitch_1b
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_14

    goto :goto_a

    :cond_14
    const-string v0, "com.google.android.gms.ads.internal.purchase.client.IPlayStorePurchaseListener"

    .line 11
    invoke-interface {p1, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/wg;

    if-eqz v1, :cond_15

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/a/wg;

    goto :goto_a

    :cond_15
    new-instance v1, Lc/d/b/a/e/a/vg;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/vg;-><init>(Landroid/os/IBinder;)V

    .line 12
    :goto_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, v1, p1}, Lc/d/b/a/e/a/t;->J2(Lc/d/b/a/e/a/wg;Ljava/lang/String;)V

    goto/16 :goto_11

    :pswitch_1c
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_16

    goto :goto_b

    :cond_16
    const-string p2, "com.google.android.gms.ads.internal.purchase.client.IInAppPurchaseListener"

    .line 13
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/ug;

    if-eqz v0, :cond_17

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/ug;

    goto :goto_b

    :cond_17
    new-instance v1, Lc/d/b/a/e/a/tg;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/tg;-><init>(Landroid/os/IBinder;)V

    .line 14
    :goto_b
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->V2(Lc/d/b/a/e/a/ug;)V

    goto/16 :goto_11

    :pswitch_1d
    sget-object p1, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/hs2;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/t;->E2(Lc/d/b/a/e/a/hs2;)V

    goto/16 :goto_11

    :pswitch_1e
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->p()Lc/d/b/a/e/a/hs2;

    move-result-object p1

    :goto_c
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    goto/16 :goto_13

    :pswitch_1f
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->m()V

    goto/16 :goto_11

    :pswitch_20
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->k()V

    goto :goto_11

    :pswitch_21
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_18

    goto :goto_d

    :cond_18
    const-string p2, "com.google.android.gms.ads.internal.client.IAppEventListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/y;

    if-eqz v0, :cond_19

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/y;

    goto :goto_d

    :cond_19
    new-instance v1, Lc/d/b/a/e/a/x;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/x;-><init>(Landroid/os/IBinder;)V

    :goto_d
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->s3(Lc/d/b/a/e/a/y;)V

    goto :goto_11

    :pswitch_22
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_1a

    goto :goto_e

    :cond_1a
    const-string p2, "com.google.android.gms.ads.internal.client.IAdListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/g;

    if-eqz v0, :cond_1b

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/g;

    goto :goto_e

    :cond_1b
    new-instance v1, Lc/d/b/a/e/a/e;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/e;-><init>(Landroid/os/IBinder;)V

    :goto_e
    invoke-interface {p0, v1}, Lc/d/b/a/e/a/t;->U2(Lc/d/b/a/e/a/g;)V

    goto :goto_11

    :pswitch_23
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->g()V

    goto :goto_11

    :pswitch_24
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->d()V

    goto :goto_11

    :pswitch_25
    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ds2;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/t;->T(Lc/d/b/a/e/a/ds2;)Z

    move-result p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto :goto_10

    :pswitch_26
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->Y1()Z

    move-result p1

    :goto_f
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 15
    sget-object p2, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    :goto_10
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto :goto_13

    .line 16
    :pswitch_27
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->b()V

    :goto_11
    :pswitch_28
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto :goto_13

    :pswitch_29
    invoke-interface {p0}, Lc/d/b/a/e/a/t;->a()Lc/d/b/a/c/a;

    move-result-object p1

    :goto_12
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    :goto_13
    return p4

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_29
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_28
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_0
        :pswitch_0
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_0
        :pswitch_0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
