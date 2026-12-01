.class public abstract Lc/d/b/a/f/b/n3;
.super Lc/d/b/a/e/d/s0;
.source ""

# interfaces
.implements Lc/d/b/a/f/b/k3;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.measurement.internal.IMeasurementService"

    invoke-direct {p0, v0}, Lc/d/b/a/e/d/s0;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final X(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 7

    const-string p4, "null reference"

    const/4 v0, 0x1

    const/4 v1, 0x0

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    return v1

    :pswitch_1
    sget-object p1, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/ba;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/f/b/b5;

    invoke-virtual {p2, p1}, Lc/d/b/a/f/b/b5;->C0(Lc/d/b/a/f/b/ba;)V

    goto/16 :goto_3

    :pswitch_2
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    sget-object p4, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p4}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lc/d/b/a/f/b/ba;

    move-object p4, p0

    check-cast p4, Lc/d/b/a/f/b/b5;

    invoke-virtual {p4, p1, p2}, Lc/d/b/a/f/b/b5;->s2(Landroid/os/Bundle;Lc/d/b/a/f/b/ba;)V

    goto/16 :goto_3

    :pswitch_3
    sget-object p1, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/ba;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/f/b/b5;

    .line 1
    iget-object p4, p1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-virtual {p2, p4, v1}, Lc/d/b/a/f/b/b5;->P1(Ljava/lang/String;Z)V

    new-instance p4, Lc/d/b/a/f/b/j5;

    invoke-direct {p4, p2, p1}, Lc/d/b/a/f/b/j5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p2, p4}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    goto/16 :goto_3

    .line 2
    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p2

    move-object v1, p0

    check-cast v1, Lc/d/b/a/f/b/b5;

    invoke-virtual {v1, p1, p4, p2}, Lc/d/b/a/f/b/b5;->e3(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p4

    sget-object v1, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, v1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lc/d/b/a/f/b/ba;

    move-object v1, p0

    check-cast v1, Lc/d/b/a/f/b/b5;

    invoke-virtual {v1, p1, p4, p2}, Lc/d/b/a/f/b/b5;->j3(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/f/b/ba;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v2

    .line 3
    sget-object v3, Lc/d/b/a/e/d/v;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p2

    if-eqz p2, :cond_0

    move v1, v0

    .line 4
    :cond_0
    move-object p2, p0

    check-cast p2, Lc/d/b/a/f/b/b5;

    invoke-virtual {p2, p1, p4, v2, v1}, Lc/d/b/a/f/b/b5;->r1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p4

    .line 5
    sget-object v2, Lc/d/b/a/e/d/v;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result v2

    if-eqz v2, :cond_1

    move v1, v0

    .line 6
    :cond_1
    sget-object v2, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, v2}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lc/d/b/a/f/b/ba;

    move-object v2, p0

    check-cast v2, Lc/d/b/a/f/b/b5;

    invoke-virtual {v2, p1, p4, v1, p2}, Lc/d/b/a/f/b/b5;->n0(Ljava/lang/String;Ljava/lang/String;ZLc/d/b/a/f/b/ba;)Ljava/util/List;

    move-result-object p1

    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    goto/16 :goto_4

    :pswitch_8
    sget-object p1, Lc/d/b/a/f/b/na;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/na;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/f/b/b5;

    invoke-virtual {p2, p1}, Lc/d/b/a/f/b/b5;->h0(Lc/d/b/a/f/b/na;)V

    goto/16 :goto_3

    :pswitch_9
    sget-object p1, Lc/d/b/a/f/b/na;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/na;

    sget-object p4, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p4}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lc/d/b/a/f/b/ba;

    move-object p4, p0

    check-cast p4, Lc/d/b/a/f/b/b5;

    invoke-virtual {p4, p1, p2}, Lc/d/b/a/f/b/b5;->h3(Lc/d/b/a/f/b/na;Lc/d/b/a/f/b/ba;)V

    goto/16 :goto_3

    :pswitch_a
    sget-object p1, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/ba;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/f/b/b5;

    invoke-virtual {p2, p1}, Lc/d/b/a/f/b/b5;->k2(Lc/d/b/a/f/b/ba;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    goto/16 :goto_4

    :pswitch_b
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    move-result-wide v2

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v6

    move-object v1, p0

    check-cast v1, Lc/d/b/a/f/b/b5;

    invoke-virtual/range {v1 .. v6}, Lc/d/b/a/f/b/b5;->W2(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_c
    sget-object p1, Lc/d/b/a/f/b/p;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/p;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p2

    move-object p4, p0

    check-cast p4, Lc/d/b/a/f/b/b5;

    invoke-virtual {p4, p1, p2}, Lc/d/b/a/f/b/b5;->B0(Lc/d/b/a/f/b/p;Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeByteArray([B)V

    goto/16 :goto_4

    :pswitch_d
    sget-object p1, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/ba;

    .line 7
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p2

    if-eqz p2, :cond_2

    move v1, v0

    .line 8
    :cond_2
    move-object p2, p0

    check-cast p2, Lc/d/b/a/f/b/b5;

    .line 9
    invoke-virtual {p2, p1}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    iget-object p4, p2, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {p4}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object p4

    new-instance v2, Lc/d/b/a/f/b/p5;

    invoke-direct {v2, p2, p1}, Lc/d/b/a/f/b/p5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p4, v2}, Lc/d/b/a/f/b/t4;->t(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object p4

    check-cast p4, Ljava/util/concurrent/FutureTask;

    :try_start_0
    invoke-virtual {p4}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {p4}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p4

    :cond_3
    :goto_1
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/f/b/x9;

    if-nez v1, :cond_4

    iget-object v4, v3, Lc/d/b/a/f/b/x9;->c:Ljava/lang/String;

    invoke-static {v4}, Lc/d/b/a/f/b/w9;->r0(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_3

    :cond_4
    new-instance v4, Lc/d/b/a/f/b/v9;

    invoke-direct {v4, v3}, Lc/d/b/a/f/b/v9;-><init>(Lc/d/b/a/f/b/x9;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p4

    goto :goto_2

    :catch_1
    move-exception p4

    :goto_2
    iget-object p2, p2, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {p2}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object p2

    .line 10
    iget-object p2, p2, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    .line 11
    iget-object p1, p1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-static {p1}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string v1, "Failed to get user properties. appId"

    invoke-virtual {p2, v1, p1, p4}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v2, 0x0

    .line 12
    :cond_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-virtual {p3, v2}, Landroid/os/Parcel;->writeTypedList(Ljava/util/List;)V

    goto/16 :goto_4

    :pswitch_e
    sget-object p1, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/ba;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/f/b/b5;

    .line 13
    invoke-virtual {p2, p1}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    new-instance p4, Lc/d/b/a/f/b/e5;

    invoke-direct {p4, p2, p1}, Lc/d/b/a/f/b/e5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p2, p4}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    goto :goto_3

    .line 14
    :pswitch_f
    sget-object p1, Lc/d/b/a/f/b/p;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/p;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/f/b/b5;

    .line 15
    invoke-static {p1, p4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    invoke-static {v1}, Lb/v/c;->f(Ljava/lang/String;)Ljava/lang/String;

    invoke-virtual {p2, v1, v0}, Lc/d/b/a/f/b/b5;->P1(Ljava/lang/String;Z)V

    new-instance p4, Lc/d/b/a/f/b/o5;

    invoke-direct {p4, p2, p1, v1}, Lc/d/b/a/f/b/o5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/p;Ljava/lang/String;)V

    invoke-virtual {p2, p4}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    goto :goto_3

    .line 17
    :pswitch_10
    sget-object p1, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/ba;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/f/b/b5;

    .line 18
    invoke-virtual {p2, p1}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    new-instance p4, Lc/d/b/a/f/b/s5;

    invoke-direct {p4, p2, p1}, Lc/d/b/a/f/b/s5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {p2, p4}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    goto :goto_3

    .line 19
    :pswitch_11
    sget-object p1, Lc/d/b/a/f/b/v9;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/v9;

    sget-object v1, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, v1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lc/d/b/a/f/b/ba;

    move-object v1, p0

    check-cast v1, Lc/d/b/a/f/b/b5;

    .line 20
    invoke-static {p1, p4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    invoke-virtual {v1, p2}, Lc/d/b/a/f/b/b5;->T1(Lc/d/b/a/f/b/ba;)V

    new-instance p4, Lc/d/b/a/f/b/q5;

    invoke-direct {p4, v1, p1, p2}, Lc/d/b/a/f/b/q5;-><init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/v9;Lc/d/b/a/f/b/ba;)V

    invoke-virtual {v1, p4}, Lc/d/b/a/f/b/b5;->J1(Ljava/lang/Runnable;)V

    goto :goto_3

    .line 22
    :pswitch_12
    sget-object p1, Lc/d/b/a/f/b/p;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/f/b/p;

    sget-object p4, Lc/d/b/a/f/b/ba;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p4}, Lc/d/b/a/e/d/v;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lc/d/b/a/f/b/ba;

    move-object p4, p0

    check-cast p4, Lc/d/b/a/f/b/b5;

    invoke-virtual {p4, p1, p2}, Lc/d/b/a/f/b/b5;->j2(Lc/d/b/a/f/b/p;Lc/d/b/a/f/b/ba;)V

    :goto_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    :goto_4
    return v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_12
        :pswitch_11
        :pswitch_0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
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
    .end packed-switch
.end method
