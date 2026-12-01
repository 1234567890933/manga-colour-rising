.class public abstract Lc/d/b/a/e/a/zc;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ad;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 11

    const/4 p4, 0x1

    const/4 v0, 0x0

    const-string v1, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener"

    const/4 v2, 0x0

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    return v0

    :pswitch_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ad;->L1(Lc/d/b/a/c/a;)V

    goto/16 :goto_c

    :pswitch_2
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->F()Lc/d/b/a/e/a/gd;

    move-result-object p1

    goto/16 :goto_e

    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v4

    sget-object p1, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Lc/d/b/a/e/a/hs2;

    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v6, p1

    check-cast v6, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_0

    :goto_0
    move-object v9, v2

    goto :goto_1

    :cond_0
    invoke-interface {p1, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/ed;

    if-eqz v0, :cond_1

    move-object v2, p2

    check-cast v2, Lc/d/b/a/e/a/ed;

    goto :goto_0

    :cond_1
    new-instance v2, Lc/d/b/a/e/a/cd;

    invoke-direct {v2, p1}, Lc/d/b/a/e/a/cd;-><init>(Landroid/os/IBinder;)V

    goto :goto_0

    :goto_1
    move-object v3, p0

    invoke-interface/range {v3 .. v9}, Lc/d/b/a/e/a/ad;->u2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V

    goto/16 :goto_c

    :pswitch_4
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->j0()Lc/d/b/a/e/a/gf;

    move-result-object p1

    goto/16 :goto_5

    :pswitch_5
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->J()Lc/d/b/a/e/a/gf;

    move-result-object p1

    goto/16 :goto_5

    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    sget-object v0, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    if-nez p2, :cond_2

    goto :goto_2

    :cond_2
    invoke-interface {p2, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v2, v1, Lc/d/b/a/e/a/ed;

    if-eqz v2, :cond_3

    move-object v2, v1

    check-cast v2, Lc/d/b/a/e/a/ed;

    goto :goto_2

    :cond_3
    new-instance v2, Lc/d/b/a/e/a/cd;

    invoke-direct {v2, p2}, Lc/d/b/a/e/a/cd;-><init>(Landroid/os/IBinder;)V

    :goto_2
    invoke-interface {p0, p1, v0, v3, v2}, Lc/d/b/a/e/a/ad;->Y2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V

    goto/16 :goto_c

    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    const-string v1, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback"

    .line 1
    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v2, v1, Lc/d/b/a/e/a/p9;

    if-eqz v2, :cond_5

    move-object v2, v1

    check-cast v2, Lc/d/b/a/e/a/p9;

    goto :goto_3

    :cond_5
    new-instance v2, Lc/d/b/a/e/a/o9;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/o9;-><init>(Landroid/os/IBinder;)V

    .line 2
    :goto_3
    sget-object v0, Lc/d/b/a/e/a/t9;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-virtual {p2, v0}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-interface {p0, p1, v2, p2}, Lc/d/b/a/e/a/ad;->G0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/p9;Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ad;->k3(Lc/d/b/a/c/a;)V

    goto/16 :goto_c

    :pswitch_9
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    sget-object v0, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    if-nez p2, :cond_6

    goto :goto_4

    :cond_6
    invoke-interface {p2, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v2, v1, Lc/d/b/a/e/a/ed;

    if-eqz v2, :cond_7

    move-object v2, v1

    check-cast v2, Lc/d/b/a/e/a/ed;

    goto :goto_4

    :cond_7
    new-instance v2, Lc/d/b/a/e/a/cd;

    invoke-direct {v2, p2}, Lc/d/b/a/e/a/cd;-><init>(Landroid/os/IBinder;)V

    :goto_4
    invoke-interface {p0, p1, v0, v3, v2}, Lc/d/b/a/e/a/ad;->N1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V

    goto/16 :goto_c

    :pswitch_a
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->a2()Lc/d/b/a/e/a/md;

    move-result-object p1

    goto/16 :goto_e

    :pswitch_b
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->C()Lc/d/b/a/e/a/a1;

    move-result-object p1

    goto/16 :goto_e

    .line 3
    :pswitch_c
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result p1

    if-eqz p1, :cond_8

    move v0, p4

    .line 4
    :cond_8
    invoke-interface {p0, v0}, Lc/d/b/a/e/a/ad;->k0(Z)V

    goto/16 :goto_c

    :pswitch_d
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->v()Lc/d/b/a/e/a/z5;

    move-result-object p1

    goto/16 :goto_e

    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/ui;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/vi;

    move-result-object v0

    invoke-virtual {p2}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    move-result-object p2

    invoke-interface {p0, p1, v0, p2}, Lc/d/b/a/e/a/ad;->R0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/vi;Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_f
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 5
    sget-object p1, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, v0}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_11

    .line 6
    :pswitch_10
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    invoke-interface {p0, p1}, Lc/d/b/a/e/a/ad;->R(Lc/d/b/a/c/a;)V

    goto/16 :goto_c

    :pswitch_11
    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p0, p1, v0, p2}, Lc/d/b/a/e/a/ad;->d2(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_c

    :pswitch_12
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->q()Landroid/os/Bundle;

    move-result-object p1

    goto :goto_5

    :pswitch_13
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->o()Landroid/os/Bundle;

    move-result-object p1

    goto :goto_5

    :pswitch_14
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->r()Landroid/os/Bundle;

    move-result-object p1

    :goto_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    goto/16 :goto_11

    :pswitch_15
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, v2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_11

    :pswitch_16
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v4

    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_9

    :goto_6
    move-object v8, v2

    goto :goto_7

    :cond_9
    invoke-interface {p1, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/ed;

    if-eqz v1, :cond_a

    move-object v2, v0

    check-cast v2, Lc/d/b/a/e/a/ed;

    goto :goto_6

    :cond_a
    new-instance v2, Lc/d/b/a/e/a/cd;

    invoke-direct {v2, p1}, Lc/d/b/a/e/a/cd;-><init>(Landroid/os/IBinder;)V

    goto :goto_6

    :goto_7
    sget-object p1, Lc/d/b/a/e/a/b5;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v9, p1

    check-cast v9, Lc/d/b/a/e/a/b5;

    invoke-virtual {p2}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    move-result-object v10

    move-object v3, p0

    invoke-interface/range {v3 .. v10}, Lc/d/b/a/e/a/ad;->S2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/b5;Ljava/util/List;)V

    goto/16 :goto_c

    :pswitch_17
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->l()Z

    move-result p1

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 7
    sget-object p2, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_11

    .line 8
    :pswitch_18
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->n()V

    goto/16 :goto_c

    :pswitch_19
    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p0, p1, p2}, Lc/d/b/a/e/a/ad;->y3(Lc/d/b/a/e/a/ds2;Ljava/lang/String;)V

    goto/16 :goto_c

    :pswitch_1a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v1

    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/ui;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/vi;

    move-result-object v4

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v5

    move-object v0, p0

    invoke-interface/range {v0 .. v5}, Lc/d/b/a/e/a/ad;->K1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/vi;Ljava/lang/String;)V

    goto/16 :goto_c

    :pswitch_1b
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->m()V

    goto/16 :goto_c

    :pswitch_1c
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->k()V

    goto/16 :goto_c

    :pswitch_1d
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v4

    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_b

    :goto_8
    move-object v8, v2

    goto :goto_9

    :cond_b
    invoke-interface {p1, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/ed;

    if-eqz v0, :cond_c

    move-object v2, p2

    check-cast v2, Lc/d/b/a/e/a/ed;

    goto :goto_8

    :cond_c
    new-instance v2, Lc/d/b/a/e/a/cd;

    invoke-direct {v2, p1}, Lc/d/b/a/e/a/cd;-><init>(Landroid/os/IBinder;)V

    goto :goto_8

    :goto_9
    move-object v3, p0

    invoke-interface/range {v3 .. v8}, Lc/d/b/a/e/a/ad;->m1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V

    goto :goto_c

    :pswitch_1e
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v4

    sget-object p1, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Lc/d/b/a/e/a/hs2;

    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v6, p1

    check-cast v6, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_d

    :goto_a
    move-object v9, v2

    goto :goto_b

    :cond_d
    invoke-interface {p1, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/ed;

    if-eqz v0, :cond_e

    move-object v2, p2

    check-cast v2, Lc/d/b/a/e/a/ed;

    goto :goto_a

    :cond_e
    new-instance v2, Lc/d/b/a/e/a/cd;

    invoke-direct {v2, p1}, Lc/d/b/a/e/a/cd;-><init>(Landroid/os/IBinder;)V

    goto :goto_a

    :goto_b
    move-object v3, p0

    invoke-interface/range {v3 .. v9}, Lc/d/b/a/e/a/ad;->I0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V

    goto :goto_c

    :pswitch_1f
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->i()V

    goto :goto_c

    :pswitch_20
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->f()V

    :goto_c
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto/16 :goto_11

    :pswitch_21
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    sget-object v0, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    if-nez p2, :cond_f

    goto :goto_d

    :cond_f
    invoke-interface {p2, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v2, v1, Lc/d/b/a/e/a/ed;

    if-eqz v2, :cond_10

    move-object v2, v1

    check-cast v2, Lc/d/b/a/e/a/ed;

    goto :goto_d

    :cond_10
    new-instance v2, Lc/d/b/a/e/a/cd;

    invoke-direct {v2, p2}, Lc/d/b/a/e/a/cd;-><init>(Landroid/os/IBinder;)V

    :goto_d
    invoke-interface {p0, p1, v0, v3, v2}, Lc/d/b/a/e/a/ad;->t1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V

    goto :goto_c

    :pswitch_22
    invoke-interface {p0}, Lc/d/b/a/e/a/ad;->d()Lc/d/b/a/c/a;

    move-result-object p1

    :goto_e
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, p1}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto :goto_11

    :pswitch_23
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v4

    sget-object p1, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Lc/d/b/a/e/a/hs2;

    sget-object p1, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v6, p1

    check-cast v6, Lc/d/b/a/e/a/ds2;

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    if-nez p1, :cond_11

    :goto_f
    move-object v8, v2

    goto :goto_10

    :cond_11
    invoke-interface {p1, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p2

    instance-of v0, p2, Lc/d/b/a/e/a/ed;

    if-eqz v0, :cond_12

    move-object v2, p2

    check-cast v2, Lc/d/b/a/e/a/ed;

    goto :goto_f

    :cond_12
    new-instance v2, Lc/d/b/a/e/a/cd;

    invoke-direct {v2, p1}, Lc/d/b/a/e/a/cd;-><init>(Landroid/os/IBinder;)V

    goto :goto_f

    :goto_10
    move-object v3, p0

    invoke-interface/range {v3 .. v8}, Lc/d/b/a/e/a/ad;->Q1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/ed;)V

    goto :goto_c

    :goto_11
    return p4

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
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
        :pswitch_0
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
