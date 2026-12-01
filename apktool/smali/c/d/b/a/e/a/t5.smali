.class public abstract Lc/d/b/a/e/a/t5;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/u5;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 2

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return p1

    :pswitch_0
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->b:Ljava/lang/String;

    goto/16 :goto_3

    .line 2
    :pswitch_1
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->g()Lc/d/b/a/c/a;

    move-result-object p1

    goto :goto_0

    .line 4
    :pswitch_2
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 5
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->t()Lc/d/b/a/e/a/f5;

    move-result-object p1

    goto :goto_0

    .line 6
    :pswitch_3
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/hi0;

    .line 7
    iget-object p2, p2, Lc/d/b/a/e/a/hi0;->c:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/fe0;->i(Landroid/os/Bundle;)V

    goto :goto_1

    .line 8
    :pswitch_4
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/hi0;

    .line 9
    iget-object p2, p2, Lc/d/b/a/e/a/hi0;->c:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/fe0;->h(Landroid/os/Bundle;)Z

    move-result p1

    .line 10
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 11
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_5

    .line 12
    :pswitch_5
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/hi0;

    .line 13
    iget-object p2, p2, Lc/d/b/a/e/a/hi0;->c:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/fe0;->g(Landroid/os/Bundle;)V

    goto :goto_1

    .line 14
    :pswitch_6
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 15
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->s()Lc/d/b/a/e/a/a1;

    move-result-object p1

    .line 16
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_5

    :pswitch_7
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 17
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->c:Lc/d/b/a/e/a/fe0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/fe0;->b()V

    .line 18
    :goto_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto/16 :goto_5

    :pswitch_8
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 19
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->d()Landroid/os/Bundle;

    move-result-object p1

    .line 20
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    goto/16 :goto_5

    :pswitch_9
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 21
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    .line 22
    monitor-enter p1

    :try_start_0
    const-string p2, "price"

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ke0;->q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    goto :goto_2

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2

    .line 23
    :pswitch_a
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 24
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    .line 25
    monitor-enter p1

    :try_start_1
    const-string p2, "store"

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ke0;->q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p1

    .line 26
    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    goto :goto_5

    :catchall_1
    move-exception p2

    .line 27
    monitor-exit p1

    throw p2

    .line 28
    :pswitch_b
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 29
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    .line 30
    monitor-enter p1

    :try_start_2
    iget-wide v0, p1, Lc/d/b/a/e/a/ke0;->n:D
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit p1

    .line 31
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, v0, v1}, Landroid/os/Parcel;->writeDouble(D)V

    goto :goto_5

    :catchall_2
    move-exception p2

    .line 32
    monitor-exit p1

    throw p2

    .line 33
    :pswitch_c
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 34
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->e()Ljava/lang/String;

    move-result-object p1

    goto :goto_3

    .line 35
    :pswitch_d
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 36
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    .line 37
    monitor-enter p1

    :try_start_3
    iget-object p2, p1, Lc/d/b/a/e/a/ke0;->o:Lc/d/b/a/e/a/l5;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    monitor-exit p1

    goto :goto_4

    :catchall_3
    move-exception p2

    monitor-exit p1

    throw p2

    .line 38
    :pswitch_e
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 39
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->c()Ljava/lang/String;

    move-result-object p1

    goto :goto_3

    .line 40
    :pswitch_f
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 41
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->v()Ljava/util/List;

    move-result-object p1

    .line 42
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeList(Ljava/util/List;)V

    goto :goto_5

    :pswitch_10
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 43
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->d:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->u()Ljava/lang/String;

    move-result-object p1

    .line 44
    :goto_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    goto :goto_5

    :pswitch_11
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/hi0;

    .line 45
    iget-object p1, p1, Lc/d/b/a/e/a/hi0;->c:Lc/d/b/a/e/a/fe0;

    .line 46
    new-instance p2, Lc/d/b/a/c/b;

    invoke-direct {p2, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 47
    :goto_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    :goto_5
    const/4 p1, 0x1

    return p1

    :pswitch_data_0
    .packed-switch 0x2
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
