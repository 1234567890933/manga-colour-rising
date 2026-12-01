.class public abstract Lc/d/b/a/e/a/xs;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ys;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.measurement.IAppMeasurementProxy"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 6

    const/4 p4, 0x1

    const/4 v0, 0x0

    packed-switch p1, :pswitch_data_0

    return v0

    :pswitch_0
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/nc;

    .line 1
    iget-object p2, p2, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 2
    iget-object p2, p2, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    .line 3
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lc/d/b/a/e/d/n;

    invoke-direct {v0, p2, p1}, Lc/d/b/a/e/d/n;-><init>(Lc/d/b/a/e/d/g;Landroid/os/Bundle;)V

    .line 4
    iget-object p1, p2, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    goto/16 :goto_2

    .line 5
    :pswitch_1
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/nc;

    .line 6
    iget-object p1, p1, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 7
    iget-object p1, p1, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    .line 8
    iget-object p1, p1, Lc/d/b/a/e/d/g;->g:Ljava/lang/String;

    goto/16 :goto_0

    .line 9
    :pswitch_2
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/nc;

    invoke-virtual {p1}, Lc/d/b/a/e/a/nc;->r()Ljava/lang/String;

    move-result-object p1

    goto/16 :goto_0

    :pswitch_3
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/nc;

    invoke-virtual {p1}, Lc/d/b/a/e/a/nc;->z()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p2

    move-object v1, p0

    check-cast v1, Lc/d/b/a/e/a/nc;

    invoke-virtual {v1, p1, v0, p2}, Lc/d/b/a/e/a/nc;->P2(Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2

    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/nc;

    .line 10
    iget-object p2, p2, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 11
    iget-object p2, p2, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    .line 12
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lc/d/b/a/e/d/p;

    invoke-direct {v0, p2, p1}, Lc/d/b/a/e/d/p;-><init>(Lc/d/b/a/e/d/g;Ljava/lang/String;)V

    .line 13
    iget-object p1, p2, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    goto/16 :goto_2

    .line 14
    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/nc;

    .line 15
    iget-object p2, p2, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 16
    iget-object p2, p2, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    .line 17
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lc/d/b/a/e/d/q;

    invoke-direct {v0, p2, p1}, Lc/d/b/a/e/d/q;-><init>(Lc/d/b/a/e/d/g;Ljava/lang/String;)V

    .line 18
    iget-object p1, p2, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    goto/16 :goto_2

    .line 19
    :pswitch_7
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/nc;

    .line 20
    iget-object p1, p1, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 21
    iget-object p1, p1, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    invoke-virtual {p1}, Lc/d/b/a/e/d/g;->j()J

    move-result-wide p1

    .line 22
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1, p2}, Landroid/os/Parcel;->writeLong(J)V

    goto/16 :goto_3

    :pswitch_8
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/nc;

    invoke-virtual {p1}, Lc/d/b/a/e/a/nc;->k()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :pswitch_9
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/nc;

    invoke-virtual {p1}, Lc/d/b/a/e/a/nc;->j()Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p2

    move-object v0, p0

    check-cast v0, Lc/d/b/a/e/a/nc;

    .line 23
    iget-object v0, v0, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 24
    iget-object v0, v0, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/d/g;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    .line 25
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeList(Ljava/util/List;)V

    goto/16 :goto_3

    :pswitch_b
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, v1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Landroid/os/Bundle;

    move-object v1, p0

    check-cast v1, Lc/d/b/a/e/a/nc;

    .line 26
    iget-object v1, v1, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 27
    iget-object v1, v1, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    .line 28
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lc/d/b/a/e/d/l;

    invoke-direct {v2, v1, p1, v0, p2}, Lc/d/b/a/e/d/l;-><init>(Lc/d/b/a/e/d/g;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 29
    iget-object p1, v1, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    goto/16 :goto_2

    .line 30
    :pswitch_c
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/nc;

    .line 31
    iget-object p2, p2, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 32
    iget-object p2, p2, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    .line 33
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lc/d/b/a/e/d/i;

    invoke-direct {v0, p2, p1}, Lc/d/b/a/e/d/i;-><init>(Lc/d/b/a/e/d/g;Landroid/os/Bundle;)V

    .line 34
    iget-object p1, p2, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    goto/16 :goto_2

    .line 35
    :pswitch_d
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/nc;

    .line 36
    iget-object p2, p2, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 37
    iget-object p2, p2, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/d/g;->i(Ljava/lang/String;)I

    move-result p1

    .line 38
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_3

    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    .line 39
    sget-object v2, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p2

    if-eqz p2, :cond_0

    move v0, p4

    .line 40
    :cond_0
    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/nc;

    .line 41
    iget-object p2, p2, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 42
    iget-object p2, p2, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    invoke-virtual {p2, p1, v1, v0}, Lc/d/b/a/e/d/g;->c(Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/Map;

    move-result-object p1

    .line 43
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeMap(Ljava/util/Map;)V

    goto/16 :goto_3

    :pswitch_f
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/nc;

    .line 44
    iget-object p2, p2, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    if-eqz p1, :cond_1

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    move-object v4, p1

    .line 45
    iget-object p1, p2, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    .line 46
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p2, Lc/d/b/a/e/d/b0;

    const/4 v5, 0x1

    move-object v0, p2

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/d/b0;-><init>(Lc/d/b/a/e/d/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 47
    iget-object p1, p1, Lc/d/b/a/e/d/g;->c:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, p2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    goto :goto_2

    .line 48
    :pswitch_10
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, v1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Landroid/os/Bundle;

    move-object v1, p0

    check-cast v1, Lc/d/b/a/e/a/nc;

    .line 49
    iget-object v1, v1, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 50
    iget-object v1, v1, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    invoke-virtual {v1, p1, v0, p2}, Lc/d/b/a/e/d/g;->e(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_2

    .line 51
    :pswitch_11
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/nc;

    .line 52
    iget-object p2, p2, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 53
    iget-object p2, p2, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    invoke-virtual {p2, p1, p4}, Lc/d/b/a/e/d/g;->a(Landroid/os/Bundle;Z)Landroid/os/Bundle;

    move-result-object p1

    .line 54
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    goto :goto_3

    :pswitch_12
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/nc;

    .line 55
    iget-object p2, p2, Lc/d/b/a/e/a/nc;->b:Lc/d/b/a/f/a/a;

    .line 56
    iget-object p2, p2, Lc/d/b/a/f/a/a;->a:Lc/d/b/a/e/d/g;

    invoke-virtual {p2, p1, v0}, Lc/d/b/a/e/d/g;->a(Landroid/os/Bundle;Z)Landroid/os/Bundle;

    .line 57
    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    :goto_3
    return p4

    :pswitch_data_0
    .packed-switch 0x1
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
