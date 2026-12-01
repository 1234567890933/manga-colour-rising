.class public abstract Lc/d/b/a/e/a/oi;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Landroid/os/IInterface;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 5

    const/4 p4, 0x1

    const/4 v0, 0x0

    if-eq p1, p4, :cond_e

    const/4 v1, 0x2

    if-eq p1, v1, :cond_d

    const/4 v1, 0x3

    if-eq p1, v1, :cond_a

    const/16 v1, 0x22

    const/4 v2, 0x0

    if-eq p1, v1, :cond_8

    packed-switch p1, :pswitch_data_0

    return v2

    :pswitch_0
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/sf1;->o()Lc/d/b/a/e/a/x0;

    move-result-object p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_7

    :pswitch_1
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    if-eqz p1, :cond_1

    .line 2
    iget-object p1, p1, Lc/d/b/a/e/a/mj0;->j:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ir;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->L()Z

    move-result p1

    if-nez p1, :cond_0

    move p1, p4

    goto :goto_0

    :cond_0
    move p1, v2

    :goto_0
    if-eqz p1, :cond_1

    move v2, p4

    .line 3
    :cond_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 4
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, v2}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_7

    .line 5
    :pswitch_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/sf1;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/sf1;->G3(Ljava/lang/String;)V

    goto/16 :goto_6

    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/sf1;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/sf1;->F3(Lc/d/b/a/c/a;)V

    goto/16 :goto_6

    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    goto/16 :goto_6

    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    const-string p2, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/ni;

    if-eqz v0, :cond_3

    move-object v0, p2

    check-cast v0, Lc/d/b/a/e/a/ni;

    goto :goto_1

    :cond_3
    new-instance v0, Lc/d/b/a/e/a/ni;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/ni;-><init>(Landroid/os/IBinder;)V

    :goto_1
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    const-string p2, "#008 Must be called on the main UI thread.: setRewardedAdSkuListener"

    .line 6
    invoke-static {p2}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object p1, p1, Lc/d/b/a/e/a/sf1;->c:Lc/d/b/a/e/a/bf1;

    .line 7
    iget-object p1, p1, Lc/d/b/a/e/a/bf1;->h:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    goto/16 :goto_6

    .line 8
    :pswitch_6
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    invoke-virtual {p1}, Lc/d/b/a/e/a/sf1;->E3()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    goto/16 :goto_7

    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_4

    move-object p2, v0

    goto :goto_2

    :cond_4
    const-string p2, "com.google.android.gms.ads.internal.client.IAdMetadataListener"

    .line 9
    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v1, p2, Lc/d/b/a/e/a/w;

    if-eqz v1, :cond_5

    check-cast p2, Lc/d/b/a/e/a/w;

    goto :goto_2

    :cond_5
    new-instance p2, Lc/d/b/a/e/a/v;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/v;-><init>(Landroid/os/IBinder;)V

    .line 10
    :goto_2
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    const-string v1, "setAdMetadataListener can only be called from the UI thread."

    .line 11
    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    if-nez p2, :cond_6

    iget-object p1, p1, Lc/d/b/a/e/a/sf1;->c:Lc/d/b/a/e/a/bf1;

    .line 12
    iget-object p1, p1, Lc/d/b/a/e/a/bf1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    goto/16 :goto_6

    .line 13
    :cond_6
    iget-object v0, p1, Lc/d/b/a/e/a/sf1;->c:Lc/d/b/a/e/a/bf1;

    new-instance v1, Lc/d/b/a/e/a/rf1;

    invoke-direct {v1, p1, p2}, Lc/d/b/a/e/a/rf1;-><init>(Lc/d/b/a/e/a/sf1;Lc/d/b/a/e/a/w;)V

    .line 14
    iget-object p1, v0, Lc/d/b/a/e/a/bf1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    goto/16 :goto_6

    .line 15
    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/sf1;

    .line 16
    monitor-enter p2

    :try_start_0
    const-string v0, "setUserId must be called on the main UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p2, Lc/d/b/a/e/a/sf1;->d:Lc/d/b/a/e/a/ig1;

    iput-object p1, v0, Lc/d/b/a/e/a/ig1;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    goto/16 :goto_6

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1

    .line 17
    :pswitch_9
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    .line 18
    monitor-enter p1

    :try_start_1
    iget-object p2, p1, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    if-eqz p2, :cond_7

    .line 19
    iget-object p2, p2, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    if-eqz p2, :cond_7

    .line 20
    iget-object v0, p2, Lc/d/b/a/e/a/k40;->b:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 21
    :cond_7
    monitor-exit p1

    .line 22
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    goto/16 :goto_7

    :catchall_1
    move-exception p2

    .line 23
    monitor-exit p1

    throw p2

    .line 24
    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/sf1;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/sf1;->D3(Lc/d/b/a/c/a;)V

    goto/16 :goto_6

    :pswitch_b
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/sf1;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/sf1;->M1(Lc/d/b/a/c/a;)V

    goto/16 :goto_6

    :pswitch_c
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/sf1;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/sf1;->D(Lc/d/b/a/c/a;)V

    goto/16 :goto_6

    :pswitch_d
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    .line 25
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/sf1;->D3(Lc/d/b/a/c/a;)V

    goto/16 :goto_6

    .line 26
    :pswitch_e
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    .line 27
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/sf1;->M1(Lc/d/b/a/c/a;)V

    goto/16 :goto_6

    .line 28
    :pswitch_f
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    .line 29
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/sf1;->D(Lc/d/b/a/c/a;)V

    goto/16 :goto_6

    .line 30
    :pswitch_10
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    const-string p2, "isLoaded must be called on the main UI thread."

    .line 31
    invoke-static {p2}, Lb/v/c;->e(Ljava/lang/String;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/sf1;->P()Z

    move-result p1

    .line 32
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 33
    sget-object p2, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_7

    .line 34
    :cond_8
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    if-eqz p1, :cond_9

    move v2, p4

    .line 35
    :cond_9
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    invoke-virtual {p1, v2}, Lc/d/b/a/e/a/sf1;->H3(Z)V

    goto/16 :goto_6

    :cond_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_b

    goto :goto_3

    :cond_b
    const-string p2, "com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/qi;

    if-eqz v0, :cond_c

    move-object v0, p2

    check-cast v0, Lc/d/b/a/e/a/qi;

    goto :goto_3

    :cond_c
    new-instance v0, Lc/d/b/a/e/a/pi;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/pi;-><init>(Landroid/os/IBinder;)V

    :goto_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    const-string p2, "setRewardedVideoAdListener can only be called from the UI thread."

    .line 36
    invoke-static {p2}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object p1, p1, Lc/d/b/a/e/a/sf1;->c:Lc/d/b/a/e/a/bf1;

    .line 37
    iget-object p1, p1, Lc/d/b/a/e/a/bf1;->f:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    goto/16 :goto_6

    .line 38
    :cond_d
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/sf1;

    .line 39
    monitor-enter p1

    :try_start_2
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/sf1;->F3(Lc/d/b/a/c/a;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit p1

    goto/16 :goto_6

    :catchall_2
    move-exception p2

    monitor-exit p1

    throw p2

    .line 40
    :cond_e
    sget-object p1, Lc/d/b/a/e/a/ri;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ri;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/sf1;

    .line 41
    monitor-enter p2

    :try_start_3
    const-string v1, "loadAd must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v1, p1, Lc/d/b/a/e/a/ri;->c:Ljava/lang/String;

    sget-object v2, Lc/d/b/a/e/a/w2;->Y2:Lc/d/b/a/e/a/o2;

    .line 42
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 43
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    if-eqz v2, :cond_10

    if-nez v1, :cond_f

    goto :goto_4

    :cond_f
    :try_start_4
    invoke-static {v2, v1}, Ljava/util/regex/Pattern;->matches(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    move-result v1
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    if-eqz v1, :cond_10

    goto :goto_5

    :catch_0
    move-exception v1

    .line 44
    :try_start_5
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    const-string v3, "NonagonUtil.isPatternMatched"

    .line 45
    iget-object v4, v2, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v2, v2, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v4, v2}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v2

    invoke-interface {v2, v1, v3}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 46
    :cond_10
    :goto_4
    invoke-virtual {p2}, Lc/d/b/a/e/a/sf1;->P()Z

    move-result v1

    if-eqz v1, :cond_11

    sget-object v1, Lc/d/b/a/e/a/w2;->a3:Lc/d/b/a/e/a/o2;

    .line 47
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 48
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_5

    :cond_11
    new-instance v1, Lc/d/b/a/e/a/df1;

    invoke-direct {v1}, Lc/d/b/a/e/a/df1;-><init>()V

    iput-object v0, p2, Lc/d/b/a/e/a/sf1;->e:Lc/d/b/a/e/a/mj0;

    iget-object v0, p2, Lc/d/b/a/e/a/sf1;->b:Lc/d/b/a/e/a/kf1;

    .line 49
    iget-object v2, v0, Lc/d/b/a/e/a/kf1;->g:Lc/d/b/a/e/a/lg1;

    .line 50
    iget-object v2, v2, Lc/d/b/a/e/a/lg1;->o:Lc/d/b/a/e/a/cg1;

    .line 51
    iput p4, v2, Lc/d/b/a/e/a/cg1;->a:I

    .line 52
    iget-object v2, p1, Lc/d/b/a/e/a/ri;->b:Lc/d/b/a/e/a/ds2;

    iget-object p1, p1, Lc/d/b/a/e/a/ri;->c:Ljava/lang/String;

    new-instance v3, Lc/d/b/a/e/a/qf1;

    invoke-direct {v3, p2}, Lc/d/b/a/e/a/qf1;-><init>(Lc/d/b/a/e/a/sf1;)V

    invoke-virtual {v0, v2, p1, v1, v3}, Lc/d/b/a/e/a/kf1;->b(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/b31;Lc/d/b/a/e/a/c31;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :goto_5
    monitor-exit p2

    .line 53
    :goto_6
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    :goto_7
    return p4

    :catchall_3
    move-exception p1

    .line 54
    monitor-exit p2

    throw p1

    :pswitch_data_0
    .packed-switch 0x5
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
