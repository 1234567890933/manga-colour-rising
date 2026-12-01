.class public abstract Lc/d/b/a/e/a/a0;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/b0;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.client.IClientApi"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 16

    move-object/from16 v0, p2

    move-object/from16 v1, p3

    const/4 v2, 0x0

    packed-switch p1, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v3

    invoke-static {v3}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v3

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v4

    invoke-static {v4}, Lc/d/b/a/e/a/wc;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;

    move-result-object v4

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v5

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v2, "com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener"

    .line 1
    invoke-interface {v0, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v2

    instance-of v6, v2, Lc/d/b/a/e/a/x8;

    if-eqz v6, :cond_1

    check-cast v2, Lc/d/b/a/e/a/x8;

    goto :goto_0

    :cond_1
    new-instance v2, Lc/d/b/a/e/a/w8;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/w8;-><init>(Landroid/os/IBinder;)V

    .line 2
    :goto_0
    invoke-static {v3}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0, v4, v5}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object v3

    invoke-virtual {v3}, Lc/d/b/a/e/a/ct;->b()Lc/d/b/a/e/a/ru;

    move-result-object v3

    .line 3
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v0, v3, Lc/d/b/a/e/a/ru;->a:Landroid/content/Context;

    .line 4
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v2, v3, Lc/d/b/a/e/a/ru;->b:Lc/d/b/a/e/a/x8;

    .line 5
    iget-object v0, v3, Lc/d/b/a/e/a/ru;->a:Landroid/content/Context;

    const-class v2, Landroid/content/Context;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v0, v3, Lc/d/b/a/e/a/ru;->b:Lc/d/b/a/e/a/x8;

    const-class v2, Lc/d/b/a/e/a/x8;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    new-instance v0, Lc/d/b/a/e/a/uu;

    iget-object v2, v3, Lc/d/b/a/e/a/ru;->c:Lc/d/b/a/e/a/hv;

    iget-object v4, v3, Lc/d/b/a/e/a/ru;->a:Landroid/content/Context;

    iget-object v3, v3, Lc/d/b/a/e/a/ru;->b:Lc/d/b/a/e/a/x8;

    invoke-direct {v0, v2, v4, v3}, Lc/d/b/a/e/a/uu;-><init>(Lc/d/b/a/e/a/hv;Landroid/content/Context;Lc/d/b/a/e/a/x8;)V

    .line 6
    iget-object v0, v0, Lc/d/b/a/e/a/uu;->f:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ao0;

    goto/16 :goto_7

    .line 7
    :pswitch_1
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v3

    invoke-static {v3}, Lc/d/b/a/e/a/wc;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;

    move-result-object v3

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 8
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-static {v2, v3, v0}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->x()Lc/d/b/a/e/a/dv0;

    move-result-object v0

    goto/16 :goto_7

    .line 9
    :pswitch_2
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v3

    invoke-static {v3}, Lc/d/b/a/e/a/wc;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;

    move-result-object v3

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 10
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-static {v2, v3, v0}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->w()Lc/d/b/a/a/z/a/r;

    move-result-object v0

    goto/16 :goto_7

    .line 11
    :pswitch_3
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    sget-object v3, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v0, v3}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/hs2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v4

    invoke-static {v4}, Lc/d/b/a/e/a/wc;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;

    move-result-object v4

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 12
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-static {v2, v4, v0}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object v4

    invoke-virtual {v4}, Lc/d/b/a/e/a/ct;->p()Lc/d/b/a/e/a/lu;

    move-result-object v4

    .line 13
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v3, v4, Lc/d/b/a/e/a/lu;->b:Ljava/lang/String;

    .line 14
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v2, v4, Lc/d/b/a/e/a/lu;->a:Landroid/content/Context;

    .line 15
    const-class v3, Landroid/content/Context;

    invoke-static {v2, v3}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v2, v4, Lc/d/b/a/e/a/lu;->b:Ljava/lang/String;

    const-class v3, Ljava/lang/String;

    invoke-static {v2, v3}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v2, v4, Lc/d/b/a/e/a/lu;->c:Lc/d/b/a/e/a/hv;

    iget-object v3, v4, Lc/d/b/a/e/a/lu;->a:Landroid/content/Context;

    iget-object v4, v4, Lc/d/b/a/e/a/lu;->b:Ljava/lang/String;

    .line 16
    new-instance v12, Lc/d/b/a/e/a/r92;

    const-string v5, "instance cannot be null"

    .line 17
    invoke-static {v3, v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    invoke-direct {v12, v3}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    new-instance v3, Lc/d/b/a/e/a/r92;

    .line 19
    invoke-static {v4, v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    invoke-direct {v3, v4}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    .line 21
    iget-object v4, v2, Lc/d/b/a/e/a/hv;->r0:Lc/d/b/a/e/a/w92;

    .line 22
    iget-object v5, v2, Lc/d/b/a/e/a/hv;->s0:Lc/d/b/a/e/a/w92;

    .line 23
    new-instance v9, Lc/d/b/a/e/a/sd1;

    invoke-direct {v9, v12, v4, v5}, Lc/d/b/a/e/a/sd1;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    new-instance v5, Lc/d/b/a/e/a/zb1;

    invoke-direct {v5, v4}, Lc/d/b/a/e/a/zb1;-><init>(Lc/d/b/a/e/a/w92;)V

    .line 24
    sget-object v4, Lc/d/b/a/e/a/p92;->c:Ljava/lang/Object;

    instance-of v4, v5, Lc/d/b/a/e/a/p92;

    if-eqz v4, :cond_2

    move-object v4, v5

    goto :goto_1

    :cond_2
    new-instance v4, Lc/d/b/a/e/a/p92;

    invoke-direct {v4, v5}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    .line 25
    :goto_1
    iget-object v7, v2, Lc/d/b/a/e/a/hv;->o:Lc/d/b/a/e/a/w92;

    .line 26
    iget-object v8, v2, Lc/d/b/a/e/a/hv;->M:Lc/d/b/a/e/a/w92;

    .line 27
    sget-object v13, Lc/d/b/a/e/a/ng1;->a:Lc/d/b/a/e/a/og1;

    new-instance v14, Lc/d/b/a/e/a/ya1;

    move-object v5, v14

    move-object v6, v12

    move-object v10, v4

    move-object v11, v13

    invoke-direct/range {v5 .. v11}, Lc/d/b/a/e/a/ya1;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 28
    instance-of v5, v14, Lc/d/b/a/e/a/p92;

    if-eqz v5, :cond_3

    move-object v9, v14

    goto :goto_2

    :cond_3
    new-instance v5, Lc/d/b/a/e/a/p92;

    invoke-direct {v5, v14}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object v9, v5

    .line 29
    :goto_2
    iget-object v6, v2, Lc/d/b/a/e/a/hv;->M:Lc/d/b/a/e/a/w92;

    .line 30
    iget-object v11, v2, Lc/d/b/a/e/a/hv;->h:Lc/d/b/a/e/a/w92;

    .line 31
    new-instance v14, Lc/d/b/a/e/a/fb1;

    move-object v5, v14

    move-object v7, v12

    move-object v8, v3

    move-object v10, v4

    invoke-direct/range {v5 .. v11}, Lc/d/b/a/e/a/fb1;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 32
    instance-of v5, v14, Lc/d/b/a/e/a/p92;

    if-eqz v5, :cond_4

    goto :goto_3

    :cond_4
    new-instance v5, Lc/d/b/a/e/a/p92;

    invoke-direct {v5, v14}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object v14, v5

    .line 33
    :goto_3
    iget-object v5, v2, Lc/d/b/a/e/a/hv;->r0:Lc/d/b/a/e/a/w92;

    .line 34
    iget-object v6, v2, Lc/d/b/a/e/a/hv;->s0:Lc/d/b/a/e/a/w92;

    .line 35
    new-instance v9, Lc/d/b/a/e/a/rd1;

    invoke-direct {v9, v12, v5, v6}, Lc/d/b/a/e/a/rd1;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 36
    iget-object v7, v2, Lc/d/b/a/e/a/hv;->o:Lc/d/b/a/e/a/w92;

    .line 37
    iget-object v8, v2, Lc/d/b/a/e/a/hv;->M:Lc/d/b/a/e/a/w92;

    .line 38
    new-instance v15, Lc/d/b/a/e/a/bc1;

    move-object v5, v15

    move-object v6, v12

    move-object v10, v4

    move-object v11, v13

    invoke-direct/range {v5 .. v11}, Lc/d/b/a/e/a/bc1;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 39
    instance-of v5, v15, Lc/d/b/a/e/a/p92;

    if-eqz v5, :cond_5

    move-object v9, v15

    goto :goto_4

    :cond_5
    new-instance v5, Lc/d/b/a/e/a/p92;

    invoke-direct {v5, v15}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object v9, v5

    .line 40
    :goto_4
    iget-object v6, v2, Lc/d/b/a/e/a/hv;->M:Lc/d/b/a/e/a/w92;

    .line 41
    new-instance v2, Lc/d/b/a/e/a/hc1;

    move-object v5, v2

    move-object v7, v12

    move-object v8, v3

    move-object v10, v4

    invoke-direct/range {v5 .. v10}, Lc/d/b/a/e/a/hc1;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 42
    instance-of v3, v2, Lc/d/b/a/e/a/p92;

    if-eqz v3, :cond_6

    goto :goto_5

    :cond_6
    new-instance v3, Lc/d/b/a/e/a/p92;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object v2, v3

    .line 43
    :goto_5
    sget-object v3, Lc/d/b/a/e/a/w2;->X2:Lc/d/b/a/e/a/o2;

    .line 44
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 45
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-lt v0, v3, :cond_7

    .line 46
    invoke-interface {v2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/gc1;

    goto/16 :goto_7

    .line 47
    :cond_7
    invoke-interface {v14}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/eb1;

    goto/16 :goto_7

    .line 48
    :pswitch_4
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v4

    invoke-static {v4}, Lc/d/b/a/e/a/wc;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;

    move-result-object v4

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 49
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-static {v2, v4, v0}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->u()Lc/d/b/a/e/a/bv;

    move-result-object v0

    .line 50
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v2, v0, Lc/d/b/a/e/a/bv;->a:Landroid/content/Context;

    .line 51
    iput-object v3, v0, Lc/d/b/a/e/a/bv;->b:Ljava/lang/String;

    .line 52
    invoke-virtual {v0}, Lc/d/b/a/e/a/bv;->a()Lc/d/b/a/e/a/cv;

    move-result-object v0

    .line 53
    iget-object v0, v0, Lc/d/b/a/e/a/cv;->h:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/of1;

    goto/16 :goto_7

    .line 54
    :pswitch_5
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v3

    invoke-static {v3}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v3

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v0

    .line 55
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    invoke-static {v3}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/HashMap;

    invoke-static {v0}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    new-instance v4, Lc/d/b/a/e/a/df0;

    invoke-direct {v4, v2, v3, v0}, Lc/d/b/a/e/a/df0;-><init>(Landroid/view/View;Ljava/util/HashMap;Ljava/util/HashMap;)V

    goto/16 :goto_6

    .line 56
    :pswitch_6
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    sget-object v3, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v0, v3}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/hs2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v0

    move-object/from16 v5, p0

    check-cast v5, Lcom/google/android/gms/ads/internal/ClientApi;

    invoke-virtual {v5, v2, v3, v4, v0}, Lcom/google/android/gms/ads/internal/ClientApi;->N0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Ljava/lang/String;I)Lc/d/b/a/e/a/t;

    move-result-object v0

    goto/16 :goto_7

    :pswitch_7
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 57
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-static {v2, v0}, Lc/d/b/a/e/a/ct;->d(Landroid/content/Context;I)Lc/d/b/a/e/a/ct;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->k()Lc/d/b/a/e/a/pv;

    move-result-object v0

    goto/16 :goto_7

    .line 58
    :pswitch_8
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v0

    move-object/from16 v2, p0

    check-cast v2, Lcom/google/android/gms/ads/internal/ClientApi;

    invoke-virtual {v2, v0}, Lcom/google/android/gms/ads/internal/ClientApi;->M(Lc/d/b/a/c/a;)Lc/d/b/a/e/a/og;

    move-result-object v0

    goto/16 :goto_7

    :pswitch_9
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v3

    invoke-static {v3}, Lc/d/b/a/e/a/wc;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;

    move-result-object v3

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 59
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-static {v2, v3, v0}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->u()Lc/d/b/a/e/a/bv;

    move-result-object v0

    .line 60
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v2, v0, Lc/d/b/a/e/a/bv;->a:Landroid/content/Context;

    .line 61
    invoke-virtual {v0}, Lc/d/b/a/e/a/bv;->a()Lc/d/b/a/e/a/cv;

    move-result-object v0

    .line 62
    iget-object v0, v0, Lc/d/b/a/e/a/cv;->f:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/sf1;

    goto/16 :goto_7

    .line 63
    :pswitch_a
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v0

    .line 64
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/widget/FrameLayout;

    invoke-static {v0}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    new-instance v3, Lc/d/b/a/e/a/ff0;

    const v4, 0xc8a7ad0

    invoke-direct {v3, v2, v0, v4}, Lc/d/b/a/e/a/ff0;-><init>(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;I)V

    .line 65
    invoke-virtual/range {p3 .. p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {v1, v3}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_8

    :pswitch_b
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    invoke-virtual/range {p3 .. p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {v1, v2}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_8

    :pswitch_c
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v4

    invoke-static {v4}, Lc/d/b/a/e/a/wc;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;

    move-result-object v4

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 66
    invoke-static {v2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-static {v2, v4, v0}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object v0

    new-instance v4, Lc/d/b/a/e/a/q11;

    invoke-direct {v4, v0, v2, v3}, Lc/d/b/a/e/a/q11;-><init>(Lc/d/b/a/e/a/ct;Landroid/content/Context;Ljava/lang/String;)V

    .line 67
    :goto_6
    invoke-virtual/range {p3 .. p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {v1, v4}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto :goto_8

    :pswitch_d
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v4

    sget-object v2, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lc/d/b/a/e/a/hs2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/e/a/wc;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;

    move-result-object v7

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v8

    move-object/from16 v3, p0

    check-cast v3, Lcom/google/android/gms/ads/internal/ClientApi;

    invoke-virtual/range {v3 .. v8}, Lcom/google/android/gms/ads/internal/ClientApi;->A1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/t;

    move-result-object v0

    goto :goto_7

    :pswitch_e
    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v4

    sget-object v2, Lc/d/b/a/e/a/hs2;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lc/d/b/a/e/a/hs2;

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/e/a/wc;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/xc;

    move-result-object v7

    invoke-virtual/range {p2 .. p2}, Landroid/os/Parcel;->readInt()I

    move-result v8

    move-object/from16 v3, p0

    check-cast v3, Lcom/google/android/gms/ads/internal/ClientApi;

    invoke-virtual/range {v3 .. v8}, Lcom/google/android/gms/ads/internal/ClientApi;->H0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/t;

    move-result-object v0

    :goto_7
    invoke-virtual/range {p3 .. p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {v1, v0}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    :goto_8
    const/4 v0, 0x1

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_b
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
