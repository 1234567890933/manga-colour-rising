.class public final Lc/d/b/a/e/a/ey0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/pv0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/pv0<",
        "Lc/d/b/a/e/a/fe0;",
        "Lc/d/b/a/e/a/zg1;",
        "Lc/d/b/a/e/a/ex0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/zc0;

.field public final c:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/zc0;Ljava/util/concurrent/Executor;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ey0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/ey0;->b:Lc/d/b/a/e/a/zc0;

    iput-object p3, p0, Lc/d/b/a/e/a/ey0;->c:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public static final c(Lc/d/b/a/e/a/hg1;I)Z
    .locals 0

    iget-object p0, p0, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p0, p0, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object p0, p0, Lc/d/b/a/e/a/mg1;->g:Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/wf1;",
            "Lc/d/b/a/e/a/kv0<",
            "Lc/d/b/a/e/a/zg1;",
            "Lc/d/b/a/e/a/ex0;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    iget-object v1, p0, Lc/d/b/a/e/a/ey0;->a:Landroid/content/Context;

    iget-object v2, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v2, v2, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v5, v2, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object v2, p2, Lc/d/b/a/e/a/wf1;->u:Lorg/json/JSONObject;

    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    iget-object p2, p2, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    invoke-static {p2}, Lc/d/b/a/a/v/b/h0;->k(Lc/d/b/a/e/a/bg1;)Ljava/lang/String;

    move-result-object v7

    iget-object p2, p3, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    move-object v8, p2

    check-cast v8, Lc/d/b/a/e/a/ed;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object p1, p1, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v9, p1, Lc/d/b/a/e/a/mg1;->i:Lc/d/b/a/e/a/b5;

    iget-object v10, p1, Lc/d/b/a/e/a/mg1;->g:Ljava/util/ArrayList;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v3, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 2
    new-instance v4, Lc/d/b/a/c/b;

    invoke-direct {v4, v1}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-interface/range {v3 .. v10}, Lc/d/b/a/e/a/ad;->S2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/ds2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/ed;Lc/d/b/a/e/a/b5;Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    new-instance p2, Lc/d/b/a/e/a/qg1;

    invoke-direct {p2, p1}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method

.method public final b(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/kv0;)Ljava/lang/Object;
    .locals 40

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p3

    iget-object v0, v3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v0}, Lc/d/b/a/e/a/ad;->g0()Lc/d/b/a/e/a/id;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 2
    iget-object v0, v3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_1
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v0}, Lc/d/b/a/e/a/ad;->B()Lc/d/b/a/e/a/jd;

    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 4
    iget-object v0, v3, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v0, Lc/d/b/a/e/a/zg1;

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_2
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v0}, Lc/d/b/a/e/a/ad;->a2()Lc/d/b/a/e/a/md;

    move-result-object v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    const/4 v0, 0x6

    const/4 v8, 0x0

    if-eqz v6, :cond_0

    .line 6
    invoke-static {v2, v0}, Lc/d/b/a/e/a/ey0;->c(Lc/d/b/a/e/a/hg1;I)Z

    move-result v9

    if-eqz v9, :cond_0

    invoke-static {v6}, Lc/d/b/a/e/a/ke0;->l(Lc/d/b/a/e/a/md;)Lc/d/b/a/e/a/ke0;

    move-result-object v8

    goto/16 :goto_0

    :cond_0
    const/4 v9, 0x4

    const/4 v10, 0x3

    const/16 v11, 0x8

    const/16 v12, 0x9

    const/4 v13, 0x2

    const/4 v14, 0x7

    if-eqz v4, :cond_1

    invoke-static {v2, v0}, Lc/d/b/a/e/a/ey0;->c(Lc/d/b/a/e/a/hg1;I)Z

    move-result v15

    if-eqz v15, :cond_1

    .line 7
    :try_start_3
    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->T1()Lc/d/b/a/e/a/a1;

    move-result-object v15

    invoke-static {v15, v8}, Lc/d/b/a/e/a/ke0;->o(Lc/d/b/a/e/a/a1;Lc/d/b/a/e/a/md;)Lc/d/b/a/e/a/je0;

    move-result-object v16

    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->p2()Lc/d/b/a/e/a/f5;

    move-result-object v17

    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->q()Lc/d/b/a/c/a;

    move-result-object v15

    invoke-static {v15}, Lc/d/b/a/e/a/ke0;->n(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v18, v15

    check-cast v18, Landroid/view/View;

    .line 8
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v15

    invoke-virtual {v4, v13, v15}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v13

    invoke-virtual {v13}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v19

    invoke-virtual {v13}, Landroid/os/Parcel;->recycle()V

    .line 9
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v13

    invoke-virtual {v4, v10, v13}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v10

    .line 10
    sget-object v13, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {v10, v13}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    move-result-object v20

    .line 11
    invoke-virtual {v10}, Landroid/os/Parcel;->recycle()V

    .line 12
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v10

    invoke-virtual {v4, v9, v10}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v9

    invoke-virtual {v9}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v21

    invoke-virtual {v9}, Landroid/os/Parcel;->recycle()V

    .line 13
    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->P1()Landroid/os/Bundle;

    move-result-object v22

    .line 14
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v9

    invoke-virtual {v4, v0, v9}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v23

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 15
    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->R2()Lc/d/b/a/c/a;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/ke0;->n(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v24, v0

    check-cast v24, Landroid/view/View;

    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->f3()Lc/d/b/a/c/a;

    move-result-object v25

    .line 16
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v4, v11, v0}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v26

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 17
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v4, v12, v0}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v27

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 18
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v4, v14, v0}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readDouble()D

    move-result-wide v28

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 19
    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->f()Lc/d/b/a/e/a/l5;

    move-result-object v30

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-static/range {v16 .. v32}, Lc/d/b/a/e/a/ke0;->m(Lc/d/b/a/e/a/a1;Lc/d/b/a/e/a/f5;Landroid/view/View;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;Landroid/view/View;Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;DLc/d/b/a/e/a/l5;Ljava/lang/String;F)Lc/d/b/a/e/a/ke0;

    move-result-object v8
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v9, "Failed to get native ad assets from app install ad mapper"

    invoke-static {v9, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    move-object v1, v2

    move-object/from16 v20, v4

    move-object v3, v5

    move-object/from16 v22, v6

    goto/16 :goto_6

    :cond_1
    if-eqz v4, :cond_2

    .line 20
    invoke-static {v2, v13}, Lc/d/b/a/e/a/ey0;->c(Lc/d/b/a/e/a/hg1;I)Z

    move-result v15

    if-eqz v15, :cond_2

    .line 21
    :try_start_4
    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->T1()Lc/d/b/a/e/a/a1;

    move-result-object v15

    invoke-static {v15, v8}, Lc/d/b/a/e/a/ke0;->o(Lc/d/b/a/e/a/a1;Lc/d/b/a/e/a/md;)Lc/d/b/a/e/a/je0;

    move-result-object v15

    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->p2()Lc/d/b/a/e/a/f5;

    move-result-object v7

    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->q()Lc/d/b/a/c/a;

    move-result-object v17

    invoke-static/range {v17 .. v17}, Lc/d/b/a/e/a/ke0;->n(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v8, v17

    check-cast v8, Landroid/view/View;

    .line 22
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v14

    invoke-virtual {v4, v13, v14}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v14

    invoke-virtual {v14}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v14}, Landroid/os/Parcel;->recycle()V

    .line 23
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v14

    invoke-virtual {v4, v10, v14}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v10

    .line 24
    sget-object v14, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {v10, v14}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    move-result-object v14

    .line 25
    invoke-virtual {v10}, Landroid/os/Parcel;->recycle()V

    .line 26
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v10

    invoke-virtual {v4, v9, v10}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v9

    invoke-virtual {v9}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9}, Landroid/os/Parcel;->recycle()V

    .line 27
    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->P1()Landroid/os/Bundle;

    move-result-object v9

    .line 28
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v12

    invoke-virtual {v4, v0, v12}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 29
    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->R2()Lc/d/b/a/c/a;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/ke0;->n(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->f3()Lc/d/b/a/c/a;

    move-result-object v11
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_4

    move-object/from16 v22, v6

    .line 30
    :try_start_5
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v6

    const/16 v3, 0x8

    invoke-virtual {v4, v3, v6}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v3

    invoke-virtual {v3}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 31
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v3

    const/16 v1, 0x9

    invoke-virtual {v4, v1, v3}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 32
    invoke-virtual {v4}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v1

    const/4 v2, 0x7

    invoke-virtual {v4, v2, v1}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v1

    move-object/from16 v17, v3

    invoke-virtual {v1}, Landroid/os/Parcel;->readDouble()D

    move-result-wide v2

    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 33
    invoke-virtual {v4}, Lc/d/b/a/e/a/id;->f()Lc/d/b/a/e/a/l5;

    move-result-object v1
    :try_end_5
    .catch Landroid/os/RemoteException; {:try_start_5 .. :try_end_5} :catch_3

    move-object/from16 v20, v4

    :try_start_6
    new-instance v4, Lc/d/b/a/e/a/ke0;

    invoke-direct {v4}, Lc/d/b/a/e/a/ke0;-><init>()V
    :try_end_6
    .catch Landroid/os/RemoteException; {:try_start_6 .. :try_end_6} :catch_2

    move-object/from16 v21, v5

    const/4 v5, 0x2

    :try_start_7
    iput v5, v4, Lc/d/b/a/e/a/ke0;->a:I

    iput-object v15, v4, Lc/d/b/a/e/a/ke0;->b:Lc/d/b/a/e/a/a1;

    iput-object v7, v4, Lc/d/b/a/e/a/ke0;->c:Lc/d/b/a/e/a/f5;

    iput-object v8, v4, Lc/d/b/a/e/a/ke0;->d:Landroid/view/View;

    const-string v5, "headline"

    invoke-virtual {v4, v5, v13}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v14, v4, Lc/d/b/a/e/a/ke0;->e:Ljava/util/List;

    const-string v5, "body"

    invoke-virtual {v4, v5, v10}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v9, v4, Lc/d/b/a/e/a/ke0;->h:Landroid/os/Bundle;

    const-string v5, "call_to_action"

    invoke-virtual {v4, v5, v12}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v0, v4, Lc/d/b/a/e/a/ke0;->l:Landroid/view/View;

    iput-object v11, v4, Lc/d/b/a/e/a/ke0;->m:Lc/d/b/a/c/a;

    const-string v0, "store"

    invoke-virtual {v4, v0, v6}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "price"

    move-object/from16 v5, v17

    invoke-virtual {v4, v0, v5}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    iput-wide v2, v4, Lc/d/b/a/e/a/ke0;->n:D

    iput-object v1, v4, Lc/d/b/a/e/a/ke0;->o:Lc/d/b/a/e/a/l5;
    :try_end_7
    .catch Landroid/os/RemoteException; {:try_start_7 .. :try_end_7} :catch_1

    move-object v8, v4

    goto :goto_3

    :catch_1
    move-exception v0

    goto :goto_2

    :catch_2
    move-exception v0

    :goto_1
    move-object/from16 v21, v5

    goto :goto_2

    :catch_3
    move-exception v0

    move-object/from16 v20, v4

    goto :goto_1

    :catch_4
    move-exception v0

    move-object/from16 v20, v4

    move-object/from16 v21, v5

    move-object/from16 v22, v6

    :goto_2
    const-string v1, "Failed to get native ad from app install ad mapper"

    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v8, 0x0

    :goto_3
    move-object/from16 v1, p1

    move-object/from16 v3, v21

    goto/16 :goto_6

    :cond_2
    move-object/from16 v20, v4

    move-object/from16 v21, v5

    move-object/from16 v22, v6

    move-object/from16 v1, p1

    if-eqz v21, :cond_3

    .line 34
    invoke-static {v1, v0}, Lc/d/b/a/e/a/ey0;->c(Lc/d/b/a/e/a/hg1;I)Z

    move-result v2

    if-eqz v2, :cond_3

    .line 35
    :try_start_8
    invoke-virtual/range {v21 .. v21}, Lc/d/b/a/e/a/jd;->T1()Lc/d/b/a/e/a/a1;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Lc/d/b/a/e/a/ke0;->o(Lc/d/b/a/e/a/a1;Lc/d/b/a/e/a/md;)Lc/d/b/a/e/a/je0;

    move-result-object v23

    invoke-virtual/range {v21 .. v21}, Lc/d/b/a/e/a/jd;->p2()Lc/d/b/a/e/a/f5;

    move-result-object v24

    invoke-virtual/range {v21 .. v21}, Lc/d/b/a/e/a/jd;->z()Lc/d/b/a/c/a;

    move-result-object v2

    invoke-static {v2}, Lc/d/b/a/e/a/ke0;->n(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v25, v2

    check-cast v25, Landroid/view/View;

    .line 36
    invoke-virtual/range {v21 .. v21}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v2
    :try_end_8
    .catch Landroid/os/RemoteException; {:try_start_8 .. :try_end_8} :catch_6

    move-object/from16 v3, v21

    const/4 v4, 0x2

    :try_start_9
    invoke-virtual {v3, v4, v2}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v26

    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 37
    invoke-virtual {v3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v2

    invoke-virtual {v3, v10, v2}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v2

    .line 38
    sget-object v4, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {v2, v4}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    move-result-object v27

    .line 39
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 40
    invoke-virtual {v3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v2

    invoke-virtual {v3, v9, v2}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v28

    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 41
    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->P1()Landroid/os/Bundle;

    move-result-object v29

    .line 42
    invoke-virtual {v3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v2

    invoke-virtual {v3, v0, v2}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v30

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 43
    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->q()Lc/d/b/a/c/a;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/ke0;->n(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v31, v0

    check-cast v31, Landroid/view/View;

    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->y()Lc/d/b/a/c/a;

    move-result-object v32

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/high16 v35, -0x4010000000000000L    # -1.0

    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->f()Lc/d/b/a/e/a/l5;

    move-result-object v37

    .line 44
    invoke-virtual {v3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    const/4 v2, 0x7

    invoke-virtual {v3, v2, v0}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v38

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    const/16 v39, 0x0

    .line 45
    invoke-static/range {v23 .. v39}, Lc/d/b/a/e/a/ke0;->m(Lc/d/b/a/e/a/a1;Lc/d/b/a/e/a/f5;Landroid/view/View;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;Landroid/view/View;Lc/d/b/a/c/a;Ljava/lang/String;Ljava/lang/String;DLc/d/b/a/e/a/l5;Ljava/lang/String;F)Lc/d/b/a/e/a/ke0;

    move-result-object v8
    :try_end_9
    .catch Landroid/os/RemoteException; {:try_start_9 .. :try_end_9} :catch_5

    goto/16 :goto_6

    :catch_5
    move-exception v0

    goto :goto_4

    :catch_6
    move-exception v0

    move-object/from16 v3, v21

    :goto_4
    const-string v2, "Failed to get native ad assets from content ad mapper"

    invoke-static {v2, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto/16 :goto_5

    :cond_3
    move-object/from16 v3, v21

    if-eqz v3, :cond_5

    const/4 v2, 0x1

    .line 46
    invoke-static {v1, v2}, Lc/d/b/a/e/a/ey0;->c(Lc/d/b/a/e/a/hg1;I)Z

    move-result v4

    if-eqz v4, :cond_5

    .line 47
    :try_start_a
    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->T1()Lc/d/b/a/e/a/a1;

    move-result-object v2

    const/4 v4, 0x0

    invoke-static {v2, v4}, Lc/d/b/a/e/a/ke0;->o(Lc/d/b/a/e/a/a1;Lc/d/b/a/e/a/md;)Lc/d/b/a/e/a/je0;

    move-result-object v2

    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->p2()Lc/d/b/a/e/a/f5;

    move-result-object v5

    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->z()Lc/d/b/a/c/a;

    move-result-object v6

    invoke-static {v6}, Lc/d/b/a/e/a/ke0;->n(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/view/View;

    .line 48
    invoke-virtual {v3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v7

    const/4 v8, 0x2

    invoke-virtual {v3, v8, v7}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v7

    invoke-virtual {v7}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 49
    invoke-virtual {v3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v7

    invoke-virtual {v3, v10, v7}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v7

    .line 50
    sget-object v10, Lc/d/b/a/e/a/vc2;->a:Ljava/lang/ClassLoader;

    invoke-virtual {v7, v10}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    move-result-object v10

    .line 51
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 52
    invoke-virtual {v3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v7

    invoke-virtual {v3, v9, v7}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v7

    invoke-virtual {v7}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 53
    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->P1()Landroid/os/Bundle;

    move-result-object v7

    .line 54
    invoke-virtual {v3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v11

    invoke-virtual {v3, v0, v11}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 55
    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->q()Lc/d/b/a/c/a;

    move-result-object v0

    invoke-static {v0}, Lc/d/b/a/e/a/ke0;->n(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->y()Lc/d/b/a/c/a;

    move-result-object v12

    .line 56
    invoke-virtual {v3}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v13

    const/4 v14, 0x7

    invoke-virtual {v3, v14, v13}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v13

    invoke-virtual {v13}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13}, Landroid/os/Parcel;->recycle()V

    .line 57
    invoke-virtual {v3}, Lc/d/b/a/e/a/jd;->f()Lc/d/b/a/e/a/l5;

    move-result-object v13

    new-instance v15, Lc/d/b/a/e/a/ke0;

    invoke-direct {v15}, Lc/d/b/a/e/a/ke0;-><init>()V

    const/4 v4, 0x1

    iput v4, v15, Lc/d/b/a/e/a/ke0;->a:I

    iput-object v2, v15, Lc/d/b/a/e/a/ke0;->b:Lc/d/b/a/e/a/a1;

    iput-object v5, v15, Lc/d/b/a/e/a/ke0;->c:Lc/d/b/a/e/a/f5;

    iput-object v6, v15, Lc/d/b/a/e/a/ke0;->d:Landroid/view/View;

    const-string v2, "headline"

    invoke-virtual {v15, v2, v8}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v10, v15, Lc/d/b/a/e/a/ke0;->e:Ljava/util/List;

    const-string v2, "body"

    invoke-virtual {v15, v2, v9}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v7, v15, Lc/d/b/a/e/a/ke0;->h:Landroid/os/Bundle;

    const-string v2, "call_to_action"

    invoke-virtual {v15, v2, v11}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v0, v15, Lc/d/b/a/e/a/ke0;->l:Landroid/view/View;

    iput-object v12, v15, Lc/d/b/a/e/a/ke0;->m:Lc/d/b/a/c/a;

    const-string v0, "advertiser"

    invoke-virtual {v15, v0, v14}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v13, v15, Lc/d/b/a/e/a/ke0;->p:Lc/d/b/a/e/a/l5;
    :try_end_a
    .catch Landroid/os/RemoteException; {:try_start_a .. :try_end_a} :catch_7

    move-object v8, v15

    goto :goto_6

    :catch_7
    move-exception v0

    const-string v2, "Failed to get native ad from content ad mapper"

    invoke-static {v2, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_5
    const/4 v8, 0x0

    .line 58
    :goto_6
    iget-object v0, v1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v0, v0, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->g:Ljava/util/ArrayList;

    invoke-virtual {v8}, Lc/d/b/a/e/a/ke0;->r()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v2, p0

    if-eqz v0, :cond_4

    iget-object v0, v2, Lc/d/b/a/e/a/ey0;->b:Lc/d/b/a/e/a/zc0;

    new-instance v4, Lc/d/b/a/e/a/m10;

    move-object/from16 v5, p3

    iget-object v6, v5, Lc/d/b/a/e/a/kv0;->a:Ljava/lang/String;

    move-object/from16 v7, p2

    invoke-direct {v4, v1, v7, v6}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance v1, Lc/d/b/a/e/a/we0;

    invoke-direct {v1, v8}, Lc/d/b/a/e/a/we0;-><init>(Lc/d/b/a/e/a/ke0;)V

    new-instance v6, Lc/d/b/a/e/a/jg0;

    move-object/from16 v7, v20

    move-object/from16 v8, v22

    invoke-direct {v6, v3, v7, v8}, Lc/d/b/a/e/a/jg0;-><init>(Lc/d/b/a/e/a/jd;Lc/d/b/a/e/a/id;Lc/d/b/a/e/a/md;)V

    invoke-virtual {v0, v4, v1, v6}, Lc/d/b/a/e/a/zc0;->d(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/we0;Lc/d/b/a/e/a/jg0;)Lc/d/b/a/e/a/me0;

    move-result-object v0

    iget-object v1, v5, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast v1, Lc/d/b/a/e/a/ex0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/y00;->f()Lc/d/b/a/e/a/k01;

    move-result-object v3

    .line 59
    monitor-enter v1

    :try_start_b
    iput-object v3, v1, Lc/d/b/a/e/a/ex0;->b:Lc/d/b/a/e/a/ed;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    monitor-exit v1

    .line 60
    invoke-virtual {v0}, Lc/d/b/a/e/a/y00;->a()Lc/d/b/a/e/a/p50;

    move-result-object v1

    new-instance v3, Lc/d/b/a/e/a/uw;

    iget-object v4, v5, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v4, Lc/d/b/a/e/a/zg1;

    invoke-direct {v3, v4}, Lc/d/b/a/e/a/uw;-><init>(Lc/d/b/a/e/a/zg1;)V

    iget-object v4, v2, Lc/d/b/a/e/a/ey0;->c:Ljava/util/concurrent/Executor;

    invoke-virtual {v1, v3, v4}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/ne0;->h()Lc/d/b/a/e/a/fe0;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    move-object v3, v0

    .line 61
    monitor-exit v1

    throw v3

    .line 62
    :cond_4
    new-instance v0, Lc/d/b/a/e/a/yy0;

    const-string v1, "No corresponding native ad listener"

    const/4 v3, 0x1

    invoke-direct {v0, v3, v1}, Lc/d/b/a/e/a/yy0;-><init>(ILjava/lang/String;)V

    throw v0

    :cond_5
    move-object/from16 v2, p0

    const/4 v3, 0x1

    new-instance v0, Lc/d/b/a/e/a/yy0;

    const-string v1, "No native ad mappers"

    invoke-direct {v0, v3, v1}, Lc/d/b/a/e/a/yy0;-><init>(ILjava/lang/String;)V

    throw v0

    :catchall_1
    move-exception v0

    move-object v2, v1

    .line 63
    new-instance v1, Lc/d/b/a/e/a/qg1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :catchall_2
    move-exception v0

    move-object v2, v1

    .line 64
    new-instance v1, Lc/d/b/a/e/a/qg1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :catchall_3
    move-exception v0

    move-object v2, v1

    .line 65
    new-instance v1, Lc/d/b/a/e/a/qg1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method
