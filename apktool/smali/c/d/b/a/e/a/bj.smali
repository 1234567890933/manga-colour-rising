.class public abstract Lc/d/b/a/e/a/bj;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Landroid/os/IInterface;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd"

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

    return v0

    .line 1
    :pswitch_0
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    if-eqz p1, :cond_0

    move v0, p4

    .line 2
    :cond_0
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/of1;

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/of1;->G3(Z)V

    goto/16 :goto_8

    :pswitch_1
    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    const-string v0, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback"

    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/hj;

    if-eqz v1, :cond_2

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/a/hj;

    goto :goto_0

    :cond_2
    new-instance v1, Lc/d/b/a/e/a/fj;

    invoke-direct {v1, p2}, Lc/d/b/a/e/a/fj;-><init>(Landroid/os/IBinder;)V

    :goto_0
    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/of1;

    invoke-virtual {p2, p1, v1}, Lc/d/b/a/e/a/of1;->E3(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/hj;)V

    goto/16 :goto_8

    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/u0;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/v0;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/of1;

    const-string v0, "setOnPaidEventListener must be called on the main UI thread."

    .line 3
    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object p2, p2, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    .line 4
    iget-object p2, p2, Lc/d/b/a/e/a/bf1;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    goto/16 :goto_8

    .line 5
    :pswitch_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/of1;

    .line 6
    sget-object p2, Lc/d/b/a/e/a/w2;->i4:Lc/d/b/a/e/a/o2;

    .line 7
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_3

    goto :goto_1

    :cond_3
    iget-object p1, p1, Lc/d/b/a/e/a/of1;->g:Lc/d/b/a/e/a/mj0;

    if-eqz p1, :cond_4

    .line 9
    iget-object v1, p1, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    goto :goto_1

    .line 10
    :pswitch_4
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/of1;

    const-string p2, "#008 Must be called on the main UI thread."

    .line 11
    invoke-static {p2}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object p1, p1, Lc/d/b/a/e/a/of1;->g:Lc/d/b/a/e/a/mj0;

    if-eqz p1, :cond_4

    .line 12
    iget-object v1, p1, Lc/d/b/a/e/a/mj0;->p:Lc/d/b/a/e/a/aj;

    .line 13
    :cond_4
    :goto_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, v1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_9

    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    .line 14
    sget-object v1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p2

    if-eqz p2, :cond_5

    move v0, p4

    .line 15
    :cond_5
    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/of1;

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/of1;->F3(Lc/d/b/a/c/a;Z)V

    goto/16 :goto_8

    :pswitch_6
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/of1;

    const-string p2, "#008 Must be called on the main UI thread."

    .line 16
    invoke-static {p2}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object p1, p1, Lc/d/b/a/e/a/of1;->g:Lc/d/b/a/e/a/mj0;

    if-eqz p1, :cond_6

    .line 17
    iget-object p1, p1, Lc/d/b/a/e/a/mj0;->n:Lc/d/b/a/e/a/k60;

    .line 18
    monitor-enter p1

    :try_start_0
    new-instance p2, Landroid/os/Bundle;

    iget-object v0, p1, Lc/d/b/a/e/a/k60;->c:Landroid/os/Bundle;

    invoke-direct {p2, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    goto :goto_2

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2

    .line 19
    :cond_6
    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 20
    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p2}, Lc/d/b/a/e/a/vc2;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    goto/16 :goto_9

    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_7

    move-object p2, v1

    goto :goto_3

    :cond_7
    const-string p2, "com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener"

    .line 21
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/r0;

    if-eqz v0, :cond_8

    check-cast p2, Lc/d/b/a/e/a/r0;

    goto :goto_3

    :cond_8
    new-instance p2, Lc/d/b/a/e/a/q0;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/q0;-><init>(Landroid/os/IBinder;)V

    .line 22
    :goto_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/of1;

    if-nez p2, :cond_9

    .line 23
    iget-object p1, p1, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    .line 24
    iget-object p1, p1, Lc/d/b/a/e/a/bf1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    goto :goto_4

    .line 25
    :cond_9
    iget-object v0, p1, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    new-instance v1, Lc/d/b/a/e/a/mf1;

    invoke-direct {v1, p1, p2}, Lc/d/b/a/e/a/mf1;-><init>(Lc/d/b/a/e/a/of1;Lc/d/b/a/e/a/r0;)V

    .line 26
    iget-object p1, v0, Lc/d/b/a/e/a/bf1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_4
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    goto/16 :goto_8

    .line 27
    :pswitch_8
    sget-object p1, Lc/d/b/a/e/a/kj;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/kj;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/of1;

    .line 28
    monitor-enter p2

    :try_start_1
    const-string v0, "#008 Must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p2, Lc/d/b/a/e/a/of1;->e:Lc/d/b/a/e/a/ig1;

    iget-object v1, p1, Lc/d/b/a/e/a/kj;->b:Ljava/lang/String;

    iput-object v1, v0, Lc/d/b/a/e/a/ig1;->a:Ljava/lang/String;

    iget-object p1, p1, Lc/d/b/a/e/a/kj;->c:Ljava/lang/String;

    iput-object p1, v0, Lc/d/b/a/e/a/ig1;->b:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p2

    goto/16 :goto_8

    :catchall_1
    move-exception p1

    monitor-exit p2

    throw p1

    .line 29
    :pswitch_9
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_a

    goto :goto_5

    :cond_a
    const-string p2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/ij;

    if-eqz v0, :cond_b

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/ij;

    goto :goto_5

    :cond_b
    new-instance v1, Lc/d/b/a/e/a/ij;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/ij;-><init>(Landroid/os/IBinder;)V

    :goto_5
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/of1;

    const-string p2, "#008 Must be called on the main UI thread."

    .line 30
    invoke-static {p2}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object p1, p1, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    .line 31
    iget-object p1, p1, Lc/d/b/a/e/a/bf1;->g:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    goto/16 :goto_8

    .line 32
    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/of1;

    .line 33
    monitor-enter p2

    :try_start_2
    iget-boolean v0, p2, Lc/d/b/a/e/a/of1;->h:Z

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/a/of1;->F3(Lc/d/b/a/c/a;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit p2

    goto/16 :goto_8

    :catchall_2
    move-exception p1

    monitor-exit p2

    throw p1

    .line 34
    :pswitch_b
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/of1;

    .line 35
    monitor-enter p1

    :try_start_3
    iget-object p2, p1, Lc/d/b/a/e/a/of1;->g:Lc/d/b/a/e/a/mj0;

    if-eqz p2, :cond_c

    .line 36
    iget-object p2, p2, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    if-eqz p2, :cond_c

    .line 37
    iget-object v1, p2, Lc/d/b/a/e/a/k40;->b:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 38
    :cond_c
    monitor-exit p1

    .line 39
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    goto/16 :goto_9

    :catchall_3
    move-exception p2

    .line 40
    monitor-exit p1

    throw p2

    .line 41
    :pswitch_c
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/of1;

    const-string p2, "#008 Must be called on the main UI thread."

    .line 42
    invoke-static {p2}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object p1, p1, Lc/d/b/a/e/a/of1;->g:Lc/d/b/a/e/a/mj0;

    if-eqz p1, :cond_d

    .line 43
    iget-boolean p1, p1, Lc/d/b/a/e/a/mj0;->r:Z

    if-nez p1, :cond_d

    move v0, p4

    .line 44
    :cond_d
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 45
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, v0}, Landroid/os/Parcel;->writeInt(I)V

    goto :goto_9

    .line 46
    :pswitch_d
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_e

    goto :goto_6

    :cond_e
    const-string p2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/ej;

    if-eqz v0, :cond_f

    move-object v1, p2

    check-cast v1, Lc/d/b/a/e/a/ej;

    goto :goto_6

    :cond_f
    new-instance v1, Lc/d/b/a/e/a/cj;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/cj;-><init>(Landroid/os/IBinder;)V

    :goto_6
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/of1;

    const-string p2, "#008 Must be called on the main UI thread."

    .line 47
    invoke-static {p2}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object p1, p1, Lc/d/b/a/e/a/of1;->c:Lc/d/b/a/e/a/bf1;

    .line 48
    iget-object p1, p1, Lc/d/b/a/e/a/bf1;->e:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    goto :goto_8

    .line 49
    :pswitch_e
    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    if-nez p2, :cond_10

    goto :goto_7

    :cond_10
    const-string v0, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback"

    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/hj;

    if-eqz v1, :cond_11

    move-object v1, v0

    check-cast v1, Lc/d/b/a/e/a/hj;

    goto :goto_7

    :cond_11
    new-instance v1, Lc/d/b/a/e/a/fj;

    invoke-direct {v1, p2}, Lc/d/b/a/e/a/fj;-><init>(Landroid/os/IBinder;)V

    :goto_7
    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/of1;

    invoke-virtual {p2, p1, v1}, Lc/d/b/a/e/a/of1;->D3(Lc/d/b/a/e/a/ds2;Lc/d/b/a/e/a/hj;)V

    :goto_8
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    :goto_9
    return p4

    :pswitch_data_0
    .packed-switch 0x1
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
