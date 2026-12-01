.class public abstract Lc/d/b/a/e/a/z6;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/a7;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 1

    const/4 p4, 0x0

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return p1

    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/u0;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/v0;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/oi0;->I3(Lc/d/b/a/e/a/v0;)V

    goto/16 :goto_5

    :pswitch_1
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 1
    sget-object p2, Lc/d/b/a/e/a/w2;->i4:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->c:Lc/d/b/a/e/a/fe0;

    .line 4
    iget-object p4, p1, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    .line 5
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p4}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_a

    :pswitch_2
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->H3()Z

    move-result p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 6
    :goto_1
    sget-object p2, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    :goto_2
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_a

    .line 7
    :pswitch_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->x()Lc/d/b/a/e/a/j5;

    move-result-object p1

    goto/16 :goto_7

    :pswitch_4
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->G3()V

    goto/16 :goto_5

    :pswitch_5
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->F3()V

    goto/16 :goto_5

    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_3

    :cond_1
    const-string p2, "com.google.android.gms.ads.internal.client.IMuteThisAdListener"

    .line 8
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/j0;

    if-eqz p4, :cond_2

    move-object p4, p2

    check-cast p4, Lc/d/b/a/e/a/j0;

    goto :goto_3

    :cond_2
    new-instance p4, Lc/d/b/a/e/a/i0;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/i0;-><init>(Landroid/os/IBinder;)V

    .line 9
    :goto_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1, p4}, Lc/d/b/a/e/a/oi0;->E3(Lc/d/b/a/e/a/j0;)V

    goto/16 :goto_5

    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/m1;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/l0;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/oi0;->D3(Lc/d/b/a/e/a/l0;)V

    goto/16 :goto_5

    :pswitch_8
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->Q()Z

    move-result p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto :goto_1

    :pswitch_9
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->v()Ljava/util/List;

    move-result-object p1

    goto/16 :goto_8

    :pswitch_a
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 10
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->c:Lc/d/b/a/e/a/fe0;

    .line 11
    monitor-enter p1

    :try_start_0
    iget-object p2, p1, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    invoke-interface {p2}, Lc/d/b/a/e/a/se0;->n()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    goto/16 :goto_5

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2

    .line 12
    :pswitch_b
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_4

    :cond_3
    const-string p2, "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of p4, p2, Lc/d/b/a/e/a/w6;

    if-eqz p4, :cond_4

    move-object p4, p2

    check-cast p4, Lc/d/b/a/e/a/w6;

    goto :goto_4

    :cond_4
    new-instance p4, Lc/d/b/a/e/a/v6;

    invoke-direct {p4, p1}, Lc/d/b/a/e/a/v6;-><init>(Landroid/os/IBinder;)V

    :goto_4
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1, p4}, Lc/d/b/a/e/a/oi0;->J3(Lc/d/b/a/e/a/w6;)V

    goto/16 :goto_5

    :pswitch_c
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 13
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->d()Landroid/os/Bundle;

    move-result-object p1

    .line 14
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    goto/16 :goto_a

    :pswitch_d
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 15
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->g()Lc/d/b/a/c/a;

    move-result-object p1

    goto/16 :goto_7

    .line 16
    :pswitch_e
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 17
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->c:Lc/d/b/a/e/a/fe0;

    .line 18
    new-instance p2, Lc/d/b/a/c/b;

    invoke-direct {p2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 19
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_a

    :pswitch_f
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/oi0;

    .line 20
    iget-object p2, p2, Lc/d/b/a/e/a/oi0;->c:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/fe0;->i(Landroid/os/Bundle;)V

    goto :goto_5

    .line 21
    :pswitch_10
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/oi0;

    .line 22
    iget-object p2, p2, Lc/d/b/a/e/a/oi0;->c:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/fe0;->h(Landroid/os/Bundle;)Z

    move-result p1

    .line 23
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto/16 :goto_2

    :pswitch_11
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/oi0;

    .line 24
    iget-object p2, p2, Lc/d/b/a/e/a/oi0;->c:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/fe0;->g(Landroid/os/Bundle;)V

    goto :goto_5

    .line 25
    :pswitch_12
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->l()Lc/d/b/a/e/a/f5;

    move-result-object p1

    goto/16 :goto_7

    :pswitch_13
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 26
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->c:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/fe0;->b()V

    .line 27
    :goto_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto/16 :goto_a

    :pswitch_14
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 28
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->b:Ljava/lang/String;

    goto/16 :goto_9

    .line 29
    :pswitch_15
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->p()Lc/d/b/a/e/a/a1;

    move-result-object p1

    goto :goto_7

    :pswitch_16
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 30
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->d:Lc/d/b/a/e/a/ke0;

    .line 31
    monitor-enter p1

    :try_start_1
    const-string p2, "price"

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ke0;->q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p1

    goto :goto_6

    :catchall_1
    move-exception p2

    monitor-exit p1

    throw p2

    .line 32
    :pswitch_17
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 33
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->d:Lc/d/b/a/e/a/ke0;

    .line 34
    monitor-enter p1

    :try_start_2
    const-string p2, "store"

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ke0;->q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit p1

    goto :goto_6

    :catchall_2
    move-exception p2

    monitor-exit p1

    throw p2

    .line 35
    :pswitch_18
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->j()D

    move-result-wide p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1, p2}, Landroid/os/Parcel;->writeDouble(D)V

    goto :goto_a

    :pswitch_19
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    .line 36
    iget-object p1, p1, Lc/d/b/a/e/a/oi0;->d:Lc/d/b/a/e/a/ke0;

    .line 37
    monitor-enter p1

    :try_start_3
    const-string p2, "advertiser"

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ke0;->q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    monitor-exit p1

    .line 38
    :goto_6
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    goto :goto_a

    :catchall_3
    move-exception p2

    .line 39
    monitor-exit p1

    throw p2

    .line 40
    :pswitch_1a
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->i()Ljava/lang/String;

    move-result-object p1

    goto :goto_9

    :pswitch_1b
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->f()Lc/d/b/a/e/a/l5;

    move-result-object p1

    :goto_7
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto :goto_a

    :pswitch_1c
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->g()Ljava/lang/String;

    move-result-object p1

    goto :goto_9

    :pswitch_1d
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->d()Ljava/util/List;

    move-result-object p1

    :goto_8
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeList(Ljava/util/List;)V

    goto :goto_a

    :pswitch_1e
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/oi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/oi0;->c()Ljava/lang/String;

    move-result-object p1

    :goto_9
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    :goto_a
    const/4 p1, 0x1

    return p1

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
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
        :pswitch_0
    .end packed-switch
.end method
