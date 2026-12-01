.class public abstract Lc/d/b/a/e/a/o;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/p;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 3

    const/4 p4, 0x0

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    const/4 p1, 0x0

    return p1

    :pswitch_1
    sget-object p1, Lc/d/b/a/a/t/a;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/a/t/a;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/p;->M2(Lc/d/b/a/a/t/a;)V

    goto/16 :goto_9

    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const-string p2, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback"

    .line 1
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/ca;

    if-eqz p4, :cond_1

    move-object p4, p2

    check-cast p4, Lc/d/b/a/e/a/ca;

    goto :goto_0

    :cond_1
    new-instance p4, Lc/d/b/a/e/a/ba;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/ba;-><init>(Landroid/os/IBinder;)V

    .line 2
    :goto_0
    invoke-interface {p0, p4}, Lc/d/b/a/e/a/p;->y2(Lc/d/b/a/e/a/ca;)V

    goto/16 :goto_9

    :pswitch_3
    sget-object p1, Lc/d/b/a/e/a/v9;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/v9;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/p;->m3(Lc/d/b/a/e/a/v9;)V

    goto/16 :goto_9

    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    const-string p2, "com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener"

    .line 3
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/r6;

    if-eqz p4, :cond_3

    move-object p4, p2

    check-cast p4, Lc/d/b/a/e/a/r6;

    goto :goto_1

    :cond_3
    new-instance p4, Lc/d/b/a/e/a/p6;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/p6;-><init>(Landroid/os/IBinder;)V

    .line 4
    :goto_1
    invoke-interface {p0, p4}, Lc/d/b/a/e/a/p;->O2(Lc/d/b/a/e/a/r6;)V

    goto/16 :goto_9

    :pswitch_5
    sget-object p1, Lc/d/b/a/a/t/f;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/a/t/f;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/p;->w3(Lc/d/b/a/a/t/f;)V

    goto/16 :goto_9

    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_2

    :cond_4
    const-string p4, "com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener"

    .line 5
    invoke-interface {p1, p4}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p4

    instance-of v0, p4, Lc/d/b/a/e/a/o6;

    if-eqz v0, :cond_5

    check-cast p4, Lc/d/b/a/e/a/o6;

    goto :goto_2

    :cond_5
    new-instance p4, Lc/d/b/a/e/a/n6;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/n6;-><init>(Landroid/os/IBinder;)V

    .line 6
    :goto_2
    sget-object p1, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/hs2;

    invoke-interface {p0, p4, p1}, Lc/d/b/a/e/a/p;->u1(Lc/d/b/a/e/a/o6;Lc/d/b/a/e/a/hs2;)V

    goto/16 :goto_9

    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_6

    goto :goto_3

    :cond_6
    const-string p2, "com.google.android.gms.ads.internal.client.ICorrelationIdProvider"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/c0;

    if-eqz p4, :cond_7

    move-object p4, p2

    check-cast p4, Lc/d/b/a/e/a/c0;

    goto :goto_3

    :cond_7
    new-instance p4, Lc/d/b/a/e/a/c0;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/c0;-><init>(Landroid/os/IBinder;)V

    :goto_3
    invoke-interface {p0, p4}, Lc/d/b/a/e/a/p;->c1(Lc/d/b/a/e/a/c0;)V

    goto/16 :goto_9

    :pswitch_8
    sget-object p1, Lc/d/b/a/e/a/b5;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/b5;

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/p;->r3(Lc/d/b/a/e/a/b5;)V

    goto/16 :goto_9

    :pswitch_9
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_8

    move-object v1, p4

    goto :goto_4

    :cond_8
    const-string v1, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener"

    .line 7
    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v2, v1, Lc/d/b/a/e/a/l6;

    if-eqz v2, :cond_9

    check-cast v1, Lc/d/b/a/e/a/l6;

    goto :goto_4

    :cond_9
    new-instance v1, Lc/d/b/a/e/a/j6;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/j6;-><init>(Landroid/os/IBinder;)V

    .line 8
    :goto_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    if-nez p2, :cond_a

    goto :goto_5

    :cond_a
    const-string p4, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener"

    .line 9
    invoke-interface {p2, p4}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p4

    instance-of v0, p4, Lc/d/b/a/e/a/i6;

    if-eqz v0, :cond_b

    check-cast p4, Lc/d/b/a/e/a/i6;

    goto :goto_5

    :cond_b
    new-instance p4, Lc/d/b/a/e/a/g6;

    invoke-direct {p4, p2}, Lc/d/b/a/e/a/g6;-><init>(Landroid/os/IBinder;)V

    .line 10
    :goto_5
    invoke-interface {p0, p1, v1, p4}, Lc/d/b/a/e/a/p;->X1(Ljava/lang/String;Lc/d/b/a/e/a/l6;Lc/d/b/a/e/a/i6;)V

    goto :goto_9

    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_c

    goto :goto_6

    :cond_c
    const-string p2, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener"

    .line 11
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/f6;

    if-eqz p4, :cond_d

    move-object p4, p2

    check-cast p4, Lc/d/b/a/e/a/f6;

    goto :goto_6

    :cond_d
    new-instance p4, Lc/d/b/a/e/a/e6;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/e6;-><init>(Landroid/os/IBinder;)V

    .line 12
    :goto_6
    invoke-interface {p0, p4}, Lc/d/b/a/e/a/p;->v3(Lc/d/b/a/e/a/f6;)V

    goto :goto_9

    :pswitch_b
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_e

    goto :goto_7

    :cond_e
    const-string p2, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener"

    .line 13
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/d6;

    if-eqz p4, :cond_f

    move-object p4, p2

    check-cast p4, Lc/d/b/a/e/a/d6;

    goto :goto_7

    :cond_f
    new-instance p4, Lc/d/b/a/e/a/c6;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/c6;-><init>(Landroid/os/IBinder;)V

    .line 14
    :goto_7
    invoke-interface {p0, p4}, Lc/d/b/a/e/a/p;->f2(Lc/d/b/a/e/a/d6;)V

    goto :goto_9

    :pswitch_c
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_10

    goto :goto_8

    :cond_10
    const-string p2, "com.google.android.gms.ads.internal.client.IAdListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/g;

    if-eqz p4, :cond_11

    move-object p4, p2

    check-cast p4, Lc/d/b/a/e/a/g;

    goto :goto_8

    :cond_11
    new-instance p4, Lc/d/b/a/e/a/e;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/e;-><init>(Landroid/os/IBinder;)V

    :goto_8
    invoke-interface {p0, p4}, Lc/d/b/a/e/a/p;->C1(Lc/d/b/a/e/a/g;)V

    :goto_9
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto :goto_a

    :pswitch_d
    invoke-interface {p0}, Lc/d/b/a/e/a/p;->c()Lc/d/b/a/e/a/m;

    move-result-object p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    :goto_a
    const/4 p1, 0x1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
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
        :pswitch_0
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
