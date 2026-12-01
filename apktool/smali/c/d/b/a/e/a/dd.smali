.class public abstract Lc/d/b/a/e/a/dd;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ed;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public static D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/ed;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    const-string v0, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener"

    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/ed;

    if-eqz v1, :cond_1

    check-cast v0, Lc/d/b/a/e/a/ed;

    return-object v0

    :cond_1
    new-instance v0, Lc/d/b/a/e/a/cd;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/cd;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return p1

    :pswitch_0
    sget-object p1, Lc/d/b/a/e/a/xr2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xr2;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ed;->t3(Lc/d/b/a/e/a/xr2;)V

    goto/16 :goto_2

    :pswitch_1
    sget-object p1, Lc/d/b/a/e/a/xr2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xr2;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ed;->K0(Lc/d/b/a/e/a/xr2;)V

    goto/16 :goto_2

    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p0, p1, p2}, Lc/d/b/a/e/a/ed;->u3(ILjava/lang/String;)V

    goto/16 :goto_2

    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ed;->q2(Ljava/lang/String;)V

    goto/16 :goto_2

    :pswitch_4
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->q()V

    goto/16 :goto_2

    :pswitch_5
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    goto/16 :goto_2

    :pswitch_6
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->o()V

    goto/16 :goto_2

    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ed;->i2(I)V

    goto/16 :goto_2

    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const-string p2, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem"

    .line 1
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/aj;

    if-eqz p4, :cond_1

    move-object p1, p2

    check-cast p1, Lc/d/b/a/e/a/aj;

    goto :goto_0

    :cond_1
    new-instance p2, Lc/d/b/a/e/a/zi;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/zi;-><init>(Landroid/os/IBinder;)V

    move-object p1, p2

    .line 2
    :goto_0
    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ed;->Z0(Lc/d/b/a/e/a/aj;)V

    goto/16 :goto_2

    :pswitch_9
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->l()V

    goto/16 :goto_2

    :pswitch_a
    sget-object p1, Lc/d/b/a/e/a/wi;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/wi;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ed;->H2(Lc/d/b/a/e/a/wi;)V

    goto :goto_2

    :pswitch_b
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->u()V

    goto :goto_2

    :pswitch_c
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->p()V

    goto :goto_2

    :pswitch_d
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    const-string p4, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd"

    .line 3
    invoke-interface {p1, p4}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p1

    instance-of p4, p1, Lc/d/b/a/e/a/z5;

    if-eqz p4, :cond_3

    check-cast p1, Lc/d/b/a/e/a/z5;

    .line 4
    :cond_3
    :goto_1
    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    goto :goto_2

    :pswitch_f
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p0, p1, p2}, Lc/d/b/a/e/a/ed;->D2(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :pswitch_10
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->j()V

    goto :goto_2

    :pswitch_11
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-eqz p1, :cond_4

    const-string p2, "com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p1

    instance-of p2, p1, Lc/d/b/a/e/a/hd;

    if-eqz p2, :cond_4

    check-cast p1, Lc/d/b/a/e/a/hd;

    goto :goto_2

    :pswitch_12
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->h()V

    goto :goto_2

    :pswitch_13
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->i()V

    goto :goto_2

    :pswitch_14
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->f()V

    goto :goto_2

    :pswitch_15
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ed;->e0(I)V

    goto :goto_2

    :pswitch_16
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->d()V

    goto :goto_2

    :pswitch_17
    invoke-interface {p0}, Lc/d/b/a/e/a/ed;->c()V

    :cond_4
    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    const/4 p1, 0x1

    return p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_d
        :pswitch_c
        :pswitch_e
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
        :pswitch_0
    .end packed-switch
.end method
