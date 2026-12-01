.class public abstract Lc/d/b/a/e/a/te;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ue;


# static fields
.field public static final synthetic b:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 25

    move/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v0, v4, :cond_13

    const/4 v5, 0x2

    if-eq v0, v5, :cond_12

    const/4 v5, 0x3

    if-eq v0, v5, :cond_11

    const/4 v5, 0x5

    if-eq v0, v5, :cond_10

    const/16 v5, 0xa

    if-eq v0, v5, :cond_f

    const/16 v5, 0xb

    if-eq v0, v5, :cond_e

    const-string v5, "com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback"

    const-string v6, "com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback"

    const-string v7, "com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback"

    const/4 v8, 0x0

    packed-switch v0, :pswitch_data_0

    return v8

    :pswitch_0
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v11

    sget-object v0, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Lc/d/b/a/e/a/ds2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v13

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_0

    :goto_0
    move-object v14, v3

    goto :goto_1

    :cond_0
    invoke-interface {v0, v5}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v3

    instance-of v5, v3, Lc/d/b/a/e/a/ne;

    if-eqz v5, :cond_1

    check-cast v3, Lc/d/b/a/e/a/ne;

    goto :goto_0

    :cond_1
    new-instance v3, Lc/d/b/a/e/a/le;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/le;-><init>(Landroid/os/IBinder;)V

    goto :goto_0

    :goto_1
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/dd;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/ed;

    move-result-object v15

    sget-object v0, Lc/d/b/a/e/a/b5;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object/from16 v16, v0

    check-cast v16, Lc/d/b/a/e/a/b5;

    move-object/from16 v9, p0

    check-cast v9, Lc/d/b/a/e/a/ff;

    invoke-virtual/range {v9 .. v16}, Lc/d/b/a/e/a/ff;->E1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/ne;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/b5;)V

    goto/16 :goto_10

    :pswitch_1
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v18

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v19

    sget-object v0, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object/from16 v20, v0

    check-cast v20, Lc/d/b/a/e/a/ds2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v21

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_2

    :goto_2
    move-object/from16 v22, v3

    goto :goto_3

    :cond_2
    invoke-interface {v0, v7}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v3

    instance-of v5, v3, Lc/d/b/a/e/a/he;

    if-eqz v5, :cond_3

    check-cast v3, Lc/d/b/a/e/a/he;

    goto :goto_2

    :cond_3
    new-instance v3, Lc/d/b/a/e/a/fe;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/fe;-><init>(Landroid/os/IBinder;)V

    goto :goto_2

    :goto_3
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/dd;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/ed;

    move-result-object v23

    sget-object v0, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object/from16 v24, v0

    check-cast v24, Lc/d/b/a/e/a/hs2;

    move-object/from16 v17, p0

    check-cast v17, Lc/d/b/a/e/a/ff;

    invoke-virtual/range {v17 .. v24}, Lc/d/b/a/e/a/ff;->b1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/he;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/hs2;)V

    goto/16 :goto_10

    :pswitch_2
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v7

    sget-object v5, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v5}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v5

    move-object v8, v5

    check-cast v8, Lc/d/b/a/e/a/ds2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v5

    invoke-static {v5}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v9

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v5

    if-nez v5, :cond_4

    :goto_4
    move-object v10, v3

    goto :goto_5

    :cond_4
    invoke-interface {v5, v6}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v3

    instance-of v6, v3, Lc/d/b/a/e/a/re;

    if-eqz v6, :cond_5

    check-cast v3, Lc/d/b/a/e/a/re;

    goto :goto_4

    :cond_5
    new-instance v3, Lc/d/b/a/e/a/oe;

    invoke-direct {v3, v5}, Lc/d/b/a/e/a/oe;-><init>(Landroid/os/IBinder;)V

    goto :goto_4

    :goto_5
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v1

    invoke-static {v1}, Lc/d/b/a/e/a/dd;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/ed;

    move-result-object v11

    move-object/from16 v5, p0

    check-cast v5, Lc/d/b/a/e/a/ff;

    move-object v6, v0

    invoke-virtual/range {v5 .. v11}, Lc/d/b/a/e/a/ff;->p3(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/re;Lc/d/b/a/e/a/ed;)V

    goto/16 :goto_10

    :pswitch_3
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, p0

    check-cast v1, Lc/d/b/a/e/a/ff;

    .line 1
    iput-object v0, v1, Lc/d/b/a/e/a/ff;->d:Ljava/lang/String;

    goto/16 :goto_10

    .line 2
    :pswitch_4
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v7

    sget-object v0, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Lc/d/b/a/e/a/ds2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v9

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_6

    :goto_6
    move-object v10, v3

    goto :goto_7

    :cond_6
    invoke-interface {v0, v5}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v3

    instance-of v5, v3, Lc/d/b/a/e/a/ne;

    if-eqz v5, :cond_7

    check-cast v3, Lc/d/b/a/e/a/ne;

    goto :goto_6

    :cond_7
    new-instance v3, Lc/d/b/a/e/a/le;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/le;-><init>(Landroid/os/IBinder;)V

    goto :goto_6

    :goto_7
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/dd;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/ed;

    move-result-object v11

    move-object/from16 v5, p0

    check-cast v5, Lc/d/b/a/e/a/ff;

    const/4 v12, 0x0

    .line 3
    invoke-virtual/range {v5 .. v12}, Lc/d/b/a/e/a/ff;->E1(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/ne;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/b5;)V

    goto/16 :goto_10

    .line 4
    :pswitch_5
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v11

    sget-object v0, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Lc/d/b/a/e/a/ds2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v13

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_8

    :goto_8
    move-object v14, v3

    goto :goto_9

    :cond_8
    invoke-interface {v0, v6}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v3

    instance-of v5, v3, Lc/d/b/a/e/a/re;

    if-eqz v5, :cond_9

    check-cast v3, Lc/d/b/a/e/a/re;

    goto :goto_8

    :cond_9
    new-instance v3, Lc/d/b/a/e/a/oe;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/oe;-><init>(Landroid/os/IBinder;)V

    goto :goto_8

    :goto_9
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/dd;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/ed;

    move-result-object v15

    move-object/from16 v9, p0

    check-cast v9, Lc/d/b/a/e/a/ff;

    invoke-virtual/range {v9 .. v15}, Lc/d/b/a/e/a/ff;->m2(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/re;Lc/d/b/a/e/a/ed;)V

    goto/16 :goto_10

    :pswitch_6
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    invoke-virtual/range {p3 .. p3}, Landroid/os/Parcel;->writeNoException()V

    .line 5
    sget-object v0, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {v2, v8}, Landroid/os/Parcel;->writeInt(I)V

    goto/16 :goto_11

    .line 6
    :pswitch_7
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v11

    sget-object v0, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Lc/d/b/a/e/a/ds2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v13

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_a

    :goto_a
    move-object v14, v3

    goto :goto_b

    :cond_a
    const-string v3, "com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback"

    invoke-interface {v0, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v3

    instance-of v5, v3, Lc/d/b/a/e/a/ke;

    if-eqz v5, :cond_b

    check-cast v3, Lc/d/b/a/e/a/ke;

    goto :goto_a

    :cond_b
    new-instance v3, Lc/d/b/a/e/a/ie;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/ie;-><init>(Landroid/os/IBinder;)V

    goto :goto_a

    :goto_b
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/dd;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/ed;

    move-result-object v15

    move-object/from16 v9, p0

    check-cast v9, Lc/d/b/a/e/a/ff;

    invoke-virtual/range {v9 .. v15}, Lc/d/b/a/e/a/ff;->D0(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/ke;Lc/d/b/a/e/a/ed;)V

    goto/16 :goto_10

    :pswitch_8
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v17

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v18

    sget-object v0, Lc/d/b/a/e/a/ds2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object/from16 v19, v0

    check-cast v19, Lc/d/b/a/e/a/ds2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v20

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_c

    :goto_c
    move-object/from16 v21, v3

    goto :goto_d

    :cond_c
    invoke-interface {v0, v7}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v3

    instance-of v5, v3, Lc/d/b/a/e/a/he;

    if-eqz v5, :cond_d

    check-cast v3, Lc/d/b/a/e/a/he;

    goto :goto_c

    :cond_d
    new-instance v3, Lc/d/b/a/e/a/fe;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/fe;-><init>(Landroid/os/IBinder;)V

    goto :goto_c

    :goto_d
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/dd;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/ed;

    move-result-object v22

    sget-object v0, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object/from16 v23, v0

    check-cast v23, Lc/d/b/a/e/a/hs2;

    move-object/from16 v16, p0

    check-cast v16, Lc/d/b/a/e/a/ff;

    invoke-virtual/range {v16 .. v23}, Lc/d/b/a/e/a/ff;->E0(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ds2;Lc/d/b/a/c/a;Lc/d/b/a/e/a/he;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/hs2;)V

    goto/16 :goto_10

    :cond_e
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->createStringArray()[Ljava/lang/String;

    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-virtual {v1, v0}, Landroid/os/Parcel;->createTypedArray(Landroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroid/os/Bundle;

    goto/16 :goto_10

    :cond_f
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    goto :goto_10

    :cond_10
    move-object/from16 v0, p0

    check-cast v0, Lc/d/b/a/e/a/ff;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ff;->f()Lc/d/b/a/e/a/a1;

    move-result-object v0

    invoke-virtual/range {p3 .. p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {v2, v0}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto :goto_11

    :cond_11
    move-object/from16 v0, p0

    check-cast v0, Lc/d/b/a/e/a/ff;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ff;->g()Lc/d/b/a/e/a/gf;

    throw v3

    :cond_12
    move-object/from16 v0, p0

    check-cast v0, Lc/d/b/a/e/a/ff;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ff;->d()Lc/d/b/a/e/a/gf;

    throw v3

    :cond_13
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v6

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v7

    sget-object v0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v5

    move-object v8, v5

    check-cast v8, Landroid/os/Bundle;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Landroid/os/Bundle;

    sget-object v0, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Lc/d/b/a/e/a/hs2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_14

    :goto_e
    move-object v11, v3

    goto :goto_f

    :cond_14
    const-string v1, "com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback"

    invoke-interface {v0, v1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v1

    instance-of v3, v1, Lc/d/b/a/e/a/xe;

    if-eqz v3, :cond_15

    move-object v3, v1

    check-cast v3, Lc/d/b/a/e/a/xe;

    goto :goto_e

    :cond_15
    new-instance v3, Lc/d/b/a/e/a/ve;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/ve;-><init>(Landroid/os/IBinder;)V

    goto :goto_e

    :goto_f
    move-object/from16 v5, p0

    check-cast v5, Lc/d/b/a/e/a/ff;

    invoke-virtual/range {v5 .. v11}, Lc/d/b/a/e/a/ff;->C2(Lc/d/b/a/c/a;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/xe;)V

    :goto_10
    invoke-virtual/range {p3 .. p3}, Landroid/os/Parcel;->writeNoException()V

    :goto_11
    return v4

    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
