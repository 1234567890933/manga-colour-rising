.class public abstract Lc/d/b/a/e/a/ld;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/md;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 1

    const/4 p4, 0x0

    const/4 v0, 0x0

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return p1

    :pswitch_0
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 2
    :pswitch_1
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 4
    :pswitch_2
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 5
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p4}, Landroid/os/Parcel;->writeFloat(F)V

    goto/16 :goto_7

    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/ee;

    .line 7
    iget-object p2, p2, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 8
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 9
    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p4

    invoke-static {p4}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p4

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    invoke-static {p2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p2

    move-object v0, p0

    check-cast v0, Lc/d/b/a/e/a/ee;

    invoke-virtual {v0, p1, p4, p2}, Lc/d/b/a/e/a/ee;->l1(Lc/d/b/a/c/a;Lc/d/b/a/c/a;Lc/d/b/a/c/a;)V

    goto :goto_1

    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/e/a/ee;

    .line 10
    iget-object p2, p2, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    .line 11
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 12
    :pswitch_6
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 13
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 14
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    :goto_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto/16 :goto_7

    :pswitch_7
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 16
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 17
    iget-boolean p1, p1, Lc/d/a/d/h;->n:Z

    .line 18
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 19
    :goto_2
    sget-object p2, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_7

    .line 20
    :pswitch_8
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 21
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 22
    iget-boolean p1, p1, Lc/d/a/d/h;->m:Z

    .line 23
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto :goto_2

    :pswitch_9
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 24
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 25
    iget-object p1, p1, Lc/d/a/d/h;->l:Landroid/os/Bundle;

    .line 26
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    goto/16 :goto_7

    :pswitch_a
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 27
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 28
    iget-object p1, p1, Lc/d/a/d/h;->k:Ljava/lang/Object;

    if-nez p1, :cond_0

    goto :goto_3

    .line 29
    :cond_0
    new-instance v0, Lc/d/b/a/c/b;

    invoke-direct {v0, p1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    goto :goto_3

    .line 30
    :pswitch_b
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ee;->l()Lc/d/b/a/c/a;

    goto :goto_3

    :pswitch_c
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 31
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    :goto_3
    :pswitch_d
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, v0}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_7

    :pswitch_e
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ee;->p()Lc/d/b/a/e/a/a1;

    move-result-object p1

    goto :goto_5

    :pswitch_f
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 33
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 34
    iget-object p1, p1, Lc/d/a/d/h;->i:Ljava/lang/String;

    goto :goto_6

    .line 35
    :pswitch_10
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 36
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 37
    iget-object p1, p1, Lc/d/a/d/h;->h:Ljava/lang/String;

    goto :goto_6

    .line 38
    :pswitch_11
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 39
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 40
    iget-object p1, p1, Lc/d/a/d/h;->g:Ljava/lang/Double;

    if-eqz p1, :cond_1

    .line 41
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p1

    goto :goto_4

    :cond_1
    const-wide/high16 p1, -0x4010000000000000L    # -1.0

    .line 42
    :goto_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1, p2}, Landroid/os/Parcel;->writeDouble(D)V

    goto :goto_7

    :pswitch_12
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 43
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 44
    iget-object p1, p1, Lc/d/a/d/h;->f:Ljava/lang/String;

    goto :goto_6

    .line 45
    :pswitch_13
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 46
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 47
    iget-object p1, p1, Lc/d/a/d/h;->e:Ljava/lang/String;

    goto :goto_6

    .line 48
    :pswitch_14
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ee;->f()Lc/d/b/a/e/a/l5;

    move-result-object p1

    :goto_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto :goto_7

    :pswitch_15
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 49
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 50
    iget-object p1, p1, Lc/d/a/d/h;->c:Ljava/lang/String;

    goto :goto_6

    .line 51
    :pswitch_16
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ee;->d()Ljava/util/List;

    move-result-object p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeList(Ljava/util/List;)V

    goto :goto_7

    :pswitch_17
    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/ee;

    .line 52
    iget-object p1, p1, Lc/d/b/a/e/a/ee;->b:Lc/d/a/d/h;

    .line 53
    iget-object p1, p1, Lc/d/a/d/h;->a:Ljava/lang/String;

    .line 54
    :goto_6
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    :goto_7
    const/4 p1, 0x1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x2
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
