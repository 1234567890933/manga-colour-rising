.class public abstract Lc/d/b/a/e/a/i5;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/j5;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.formats.client.IMediaContent"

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

    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const-string p2, "com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener"

    invoke-interface {p1, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/m6;

    if-eqz v0, :cond_1

    move-object p1, p2

    check-cast p1, Lc/d/b/a/e/a/m6;

    goto :goto_0

    :cond_1
    new-instance p2, Lc/d/b/a/e/a/m6;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/m6;-><init>(Landroid/os/IBinder;)V

    move-object p1, p2

    :goto_0
    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/wd0;

    .line 1
    sget-object v0, Lc/d/b/a/e/a/w2;->M3:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_3

    :cond_2
    iget-object v0, p2, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object v0

    instance-of v0, v0, Lc/d/b/a/e/a/es;

    if-eqz v0, :cond_7

    iget-object p2, p2, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/es;

    .line 4
    iget-object v0, p2, Lc/d/b/a/e/a/es;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p2, Lc/d/b/a/e/a/es;->o:Lc/d/b/a/e/a/m6;

    monitor-exit v0

    goto/16 :goto_3

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 5
    :pswitch_1
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/wd0;

    .line 6
    sget-object p2, Lc/d/b/a/e/a/w2;->M3:Lc/d/b/a/e/a/o2;

    .line 7
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v1, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_3

    goto :goto_1

    :cond_3
    iget-object p1, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p1

    if-eqz p1, :cond_4

    move v0, p4

    .line 9
    :cond_4
    :goto_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 10
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, v0}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_6

    .line 11
    :pswitch_2
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/wd0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/wd0;->h()Lc/d/b/a/e/a/a1;

    move-result-object p1

    goto :goto_2

    :pswitch_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/wd0;

    .line 12
    sget-object p2, Lc/d/b/a/e/a/w2;->M3:Lc/d/b/a/e/a/o2;

    .line 13
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 14
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_5

    goto/16 :goto_5

    :cond_5
    iget-object p2, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p2

    if-eqz p2, :cond_f

    iget-object p1, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p1

    invoke-interface {p1}, Lc/d/b/a/e/a/a1;->j()F

    move-result v1

    goto/16 :goto_5

    .line 15
    :pswitch_4
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/wd0;

    .line 16
    sget-object p2, Lc/d/b/a/e/a/w2;->M3:Lc/d/b/a/e/a/o2;

    .line 17
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 18
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_6

    goto/16 :goto_5

    :cond_6
    iget-object p2, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p2

    if-eqz p2, :cond_f

    iget-object p1, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p1

    invoke-interface {p1}, Lc/d/b/a/e/a/a1;->h()F

    move-result v1

    goto/16 :goto_5

    .line 19
    :pswitch_5
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/wd0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/wd0;->g()Lc/d/b/a/c/a;

    move-result-object p1

    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_6

    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/wd0;

    .line 20
    iput-object p1, p2, Lc/d/b/a/e/a/wd0;->c:Lc/d/b/a/c/a;

    .line 21
    :cond_7
    :goto_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto/16 :goto_6

    :pswitch_7
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/wd0;

    .line 22
    sget-object p2, Lc/d/b/a/e/a/w2;->L3:Lc/d/b/a/e/a/o2;

    .line 23
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 24
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_8

    goto/16 :goto_5

    :cond_8
    iget-object p2, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    .line 25
    monitor-enter p2

    :try_start_1
    iget v0, p2, Lc/d/b/a/e/a/ke0;->t:F
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    monitor-exit p2

    cmpl-float p2, v0, v1

    if-eqz p2, :cond_9

    .line 26
    iget-object p1, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    .line 27
    monitor-enter p1

    :try_start_2
    iget v1, p1, Lc/d/b/a/e/a/ke0;->t:F
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit p1

    goto :goto_5

    :catchall_1
    move-exception p2

    monitor-exit p1

    throw p2

    .line 28
    :cond_9
    iget-object p2, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p2

    if-eqz p2, :cond_a

    :try_start_3
    iget-object p1, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p1

    invoke-interface {p1}, Lc/d/b/a/e/a/a1;->m()F

    move-result v1
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_5

    :catch_0
    move-exception p1

    const-string p2, "Remote exception getting video controller aspect ratio."

    invoke-static {p2, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_5

    :cond_a
    iget-object p2, p1, Lc/d/b/a/e/a/wd0;->c:Lc/d/b/a/c/a;

    if-eqz p2, :cond_b

    invoke-static {p2}, Lc/d/b/a/e/a/wd0;->D3(Lc/d/b/a/c/a;)F

    move-result v1

    goto :goto_5

    :cond_b
    iget-object p1, p1, Lc/d/b/a/e/a/wd0;->b:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->w()Lc/d/b/a/e/a/l5;

    move-result-object p1

    if-nez p1, :cond_c

    goto :goto_5

    :cond_c
    invoke-interface {p1}, Lc/d/b/a/e/a/l5;->c()I

    move-result p2

    const/4 v0, -0x1

    if-eq p2, v0, :cond_d

    invoke-interface {p1}, Lc/d/b/a/e/a/l5;->d()I

    move-result p2

    if-eq p2, v0, :cond_d

    invoke-interface {p1}, Lc/d/b/a/e/a/l5;->c()I

    move-result p2

    int-to-float p2, p2

    invoke-interface {p1}, Lc/d/b/a/e/a/l5;->d()I

    move-result v0

    int-to-float v0, v0

    div-float/2addr p2, v0

    goto :goto_4

    :cond_d
    move p2, v1

    :goto_4
    cmpl-float v0, p2, v1

    if-nez v0, :cond_e

    invoke-interface {p1}, Lc/d/b/a/e/a/l5;->a()Lc/d/b/a/c/a;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/wd0;->D3(Lc/d/b/a/c/a;)F

    move-result v1

    goto :goto_5

    :cond_e
    move v1, p2

    .line 29
    :cond_f
    :goto_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, v1}, Landroid/os/Parcel;->writeFloat(F)V

    :goto_6
    return p4

    :catchall_2
    move-exception p1

    .line 30
    monitor-exit p2

    throw p1

    :pswitch_data_0
    .packed-switch 0x2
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
