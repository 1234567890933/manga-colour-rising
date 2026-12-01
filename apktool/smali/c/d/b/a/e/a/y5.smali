.class public abstract Lc/d/b/a/e/a/y5;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/z5;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 5

    const/4 p4, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x1

    packed-switch p1, :pswitch_data_0

    return p4

    :pswitch_0
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/mi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/mi0;->E3()V

    goto/16 :goto_3

    :pswitch_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/mi0;

    .line 1
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of p4, p1, Landroid/view/View;

    if-nez p4, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object p4, p2, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p4}, Lc/d/b/a/e/a/ke0;->k()Lc/d/b/a/c/a;

    move-result-object p4

    if-nez p4, :cond_1

    goto/16 :goto_3

    :cond_1
    iget-object p2, p2, Lc/d/b/a/e/a/mi0;->e:Lc/d/b/a/e/a/fe0;

    if-eqz p2, :cond_9

    check-cast p1, Landroid/view/View;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/fe0;->d(Landroid/view/View;)V

    goto/16 :goto_3

    .line 2
    :pswitch_2
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/mi0;

    .line 3
    iget-object p2, p1, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->k()Lc/d/b/a/c/a;

    move-result-object p2

    if-eqz p2, :cond_3

    .line 4
    sget-object p4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p4, p4, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 5
    invoke-interface {p4, p2}, Lc/d/b/a/e/a/ig;->Z(Lc/d/b/a/c/a;)V

    sget-object p2, Lc/d/b/a/e/a/w2;->U2:Lc/d/b/a/e/a/o2;

    .line 6
    sget-object p4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p4, p4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 7
    invoke-virtual {p4, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_2

    iget-object p2, p1, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->j()Lc/d/b/a/e/a/ir;

    move-result-object p2

    if-eqz p2, :cond_2

    iget-object p1, p1, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->j()Lc/d/b/a/e/a/ir;

    move-result-object p1

    new-instance p2, Lb/f/a;

    invoke-direct {p2}, Lb/f/a;-><init>()V

    const-string p4, "onSdkLoaded"

    invoke-interface {p1, p4, p2}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V

    :cond_2
    move p4, v1

    goto :goto_0

    :cond_3
    const-string p1, "Trying to start OMID session before creation."

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    .line 8
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 9
    :goto_1
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, p4}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_8

    .line 10
    :pswitch_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/mi0;

    .line 11
    iget-object p2, p1, Lc/d/b/a/e/a/mi0;->e:Lc/d/b/a/e/a/fe0;

    if-eqz p2, :cond_4

    .line 12
    iget-object p2, p2, Lc/d/b/a/e/a/fe0;->m:Lc/d/b/a/e/a/pe0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/pe0;->c()Z

    move-result p2

    if-eqz p2, :cond_7

    .line 13
    :cond_4
    iget-object p2, p1, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ke0;->j()Lc/d/b/a/e/a/ir;

    move-result-object p2

    if-nez p2, :cond_5

    goto :goto_2

    :cond_5
    iget-object p1, p1, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->i()Lc/d/b/a/e/a/ir;

    move-result-object p1

    if-eqz p1, :cond_6

    goto :goto_2

    :cond_6
    move p4, v1

    .line 14
    :cond_7
    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto :goto_1

    :pswitch_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, v0}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_8

    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/mi0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/mi0;->H(Lc/d/b/a/c/a;)Z

    move-result p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 15
    sget-object p2, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_8

    .line 16
    :pswitch_6
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/mi0;

    .line 17
    iget-object p1, p1, Lc/d/b/a/e/a/mi0;->b:Landroid/content/Context;

    .line 18
    new-instance p2, Lc/d/b/a/c/b;

    invoke-direct {p2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 19
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_8

    :pswitch_7
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/mi0;

    .line 20
    iget-object p2, p1, Lc/d/b/a/e/a/mi0;->e:Lc/d/b/a/e/a/fe0;

    if-eqz p2, :cond_8

    invoke-virtual {p2}, Lc/d/b/a/e/a/fe0;->b()V

    :cond_8
    iput-object v0, p1, Lc/d/b/a/e/a/mi0;->e:Lc/d/b/a/e/a/fe0;

    iput-object v0, p1, Lc/d/b/a/e/a/mi0;->d:Lc/d/b/a/e/a/jf0;

    goto :goto_3

    .line 21
    :pswitch_8
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/mi0;

    .line 22
    iget-object p1, p1, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p1

    goto/16 :goto_6

    .line 23
    :pswitch_9
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/mi0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/mi0;->h()V

    goto :goto_3

    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/mi0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/mi0;->D3(Ljava/lang/String;)V

    :cond_9
    :goto_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto/16 :goto_8

    :pswitch_b
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/mi0;

    .line 24
    iget-object p1, p1, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->h()Ljava/lang/String;

    move-result-object p1

    goto/16 :goto_7

    .line 25
    :pswitch_c
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/mi0;

    .line 26
    iget-object p2, p1, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    .line 27
    monitor-enter p2

    :try_start_0
    iget-object v0, p2, Lc/d/b/a/e/a/ke0;->r:Lb/f/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit p2

    .line 28
    iget-object p1, p1, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    .line 29
    monitor-enter p1

    :try_start_1
    iget-object p2, p1, Lc/d/b/a/e/a/ke0;->s:Lb/f/h;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p1

    .line 30
    iget p1, v0, Lb/f/h;->d:I

    iget v2, p2, Lb/f/h;->d:I

    add-int/2addr p1, v2

    .line 31
    new-array p1, p1, [Ljava/lang/String;

    move v2, p4

    move v3, v2

    .line 32
    :goto_4
    iget v4, v0, Lb/f/h;->d:I

    if-ge v2, v4, :cond_a

    .line 33
    invoke-virtual {v0, v2}, Lb/f/h;->h(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    aput-object v4, p1, v3

    add-int/lit8 v2, v2, 0x1

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    .line 34
    :cond_a
    :goto_5
    iget v0, p2, Lb/f/h;->d:I

    if-ge p4, v0, :cond_b

    .line 35
    invoke-virtual {p2, p4}, Lb/f/h;->h(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    aput-object v0, p1, v3

    add-int/lit8 p4, p4, 0x1

    add-int/2addr v3, v1

    goto :goto_5

    :cond_b
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 36
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeStringList(Ljava/util/List;)V

    goto :goto_8

    :catchall_0
    move-exception p2

    .line 37
    monitor-exit p1

    throw p2

    :catchall_1
    move-exception p1

    .line 38
    monitor-exit p2

    throw p1

    .line 39
    :pswitch_d
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/mi0;

    .line 40
    iget-object p2, p2, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    .line 41
    monitor-enter p2

    :try_start_2
    iget-object p4, p2, Lc/d/b/a/e/a/ke0;->r:Lb/f/h;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit p2

    .line 42
    invoke-virtual {p4, p1, v0}, Lb/f/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 43
    check-cast p1, Lc/d/b/a/e/a/l5;

    .line 44
    :goto_6
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto :goto_8

    :catchall_2
    move-exception p1

    .line 45
    monitor-exit p2

    throw p1

    .line 46
    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/mi0;

    .line 47
    iget-object p2, p2, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    .line 48
    monitor-enter p2

    :try_start_3
    iget-object p4, p2, Lc/d/b/a/e/a/ke0;->s:Lb/f/h;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    monitor-exit p2

    .line 49
    invoke-virtual {p4, p1, v0}, Lb/f/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 50
    check-cast p1, Ljava/lang/String;

    .line 51
    :goto_7
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    :goto_8
    return v1

    :catchall_3
    move-exception p1

    .line 52
    monitor-exit p2

    throw p1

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
