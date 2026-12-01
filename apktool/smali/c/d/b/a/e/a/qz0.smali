.class public final Lc/d/b/a/e/a/qz0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/lc0;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/hk0;

.field public final c:Lc/d/b/a/e/a/mg1;

.field public final d:Lc/d/b/a/e/a/tm;

.field public final e:Lc/d/b/a/e/a/wf1;

.field public final f:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/nj0;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Lc/d/b/a/e/a/ir;

.field public final h:Lc/d/b/a/e/a/i8;

.field public final i:Z


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/hk0;Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/i8;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qz0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/qz0;->b:Lc/d/b/a/e/a/hk0;

    iput-object p3, p0, Lc/d/b/a/e/a/qz0;->c:Lc/d/b/a/e/a/mg1;

    iput-object p4, p0, Lc/d/b/a/e/a/qz0;->d:Lc/d/b/a/e/a/tm;

    iput-object p5, p0, Lc/d/b/a/e/a/qz0;->e:Lc/d/b/a/e/a/wf1;

    iput-object p6, p0, Lc/d/b/a/e/a/qz0;->f:Lc/d/b/a/e/a/ct1;

    iput-object p7, p0, Lc/d/b/a/e/a/qz0;->g:Lc/d/b/a/e/a/ir;

    iput-object p8, p0, Lc/d/b/a/e/a/qz0;->h:Lc/d/b/a/e/a/i8;

    iput-boolean p9, p0, Lc/d/b/a/e/a/qz0;->i:Z

    return-void
.end method


# virtual methods
.method public final a(ZLandroid/content/Context;)V
    .locals 18

    move-object/from16 v1, p0

    iget-object v0, v1, Lc/d/b/a/e/a/qz0;->f:Lc/d/b/a/e/a/ct1;

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->y(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/nj0;

    :try_start_0
    iget-object v2, v1, Lc/d/b/a/e/a/qz0;->e:Lc/d/b/a/e/a/wf1;

    iget-object v3, v1, Lc/d/b/a/e/a/qz0;->g:Lc/d/b/a/e/a/ir;

    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->L()Z

    move-result v3

    const/4 v4, 0x1

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    sget-object v3, Lc/d/b/a/e/a/w2;->u0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v5, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_1

    .line 3
    :goto_0
    iget-object v2, v1, Lc/d/b/a/e/a/qz0;->g:Lc/d/b/a/e/a/ir;

    move-object v9, v2

    goto :goto_2

    .line 4
    :cond_1
    iget-object v3, v1, Lc/d/b/a/e/a/qz0;->b:Lc/d/b/a/e/a/hk0;

    iget-object v5, v1, Lc/d/b/a/e/a/qz0;->c:Lc/d/b/a/e/a/mg1;

    iget-object v5, v5, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    const/4 v6, 0x0

    invoke-virtual {v3, v5, v6, v6}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v3

    invoke-virtual {v0}, Lc/d/b/a/e/a/nj0;->k()Lc/d/b/a/e/a/xa0;

    move-result-object v5

    .line 5
    new-instance v7, Lc/d/b/a/e/a/v8;

    invoke-direct {v7, v5}, Lc/d/b/a/e/a/v8;-><init>(Lc/d/b/a/e/a/t8;)V

    const-string v5, "/reward"

    invoke-interface {v3, v5, v7}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 6
    new-instance v5, Lc/d/b/a/e/a/lk0;

    invoke-direct {v5}, Lc/d/b/a/e/a/lk0;-><init>()V

    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    invoke-virtual {v0}, Lc/d/b/a/e/a/nj0;->l()Lc/d/b/a/e/a/gk0;

    move-result-object v7

    iget-boolean v8, v1, Lc/d/b/a/e/a/qz0;->i:Z

    if-eqz v8, :cond_2

    iget-object v8, v1, Lc/d/b/a/e/a/qz0;->h:Lc/d/b/a/e/a/i8;

    goto :goto_1

    :cond_2
    move-object v8, v6

    :goto_1
    invoke-virtual {v7, v3, v4, v8}, Lc/d/b/a/e/a/gk0;->a(Lc/d/b/a/e/a/ir;ZLc/d/b/a/e/a/i8;)V

    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v7

    new-instance v8, Lc/d/b/a/e/a/oz0;

    invoke-direct {v8, v5, v3}, Lc/d/b/a/e/a/oz0;-><init>(Lc/d/b/a/e/a/lk0;Lc/d/b/a/e/a/ir;)V

    check-cast v7, Lc/d/b/a/e/a/pr;

    .line 7
    iput-object v8, v7, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    .line 8
    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v5

    .line 9
    new-instance v7, Lc/d/b/a/e/a/pz0;

    invoke-direct {v7, v3}, Lc/d/b/a/e/a/pz0;-><init>(Lc/d/b/a/e/a/ir;)V

    .line 10
    check-cast v5, Lc/d/b/a/e/a/pr;

    .line 11
    iput-object v7, v5, Lc/d/b/a/e/a/pr;->i:Lc/d/b/a/e/a/ts;

    .line 12
    iget-object v2, v2, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v5, v2, Lc/d/b/a/e/a/bg1;->b:Ljava/lang/String;

    iget-object v2, v2, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    invoke-interface {v3, v5, v2, v6}, Lc/d/b/a/e/a/ir;->G0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lc/d/b/a/e/a/tr; {:try_start_0 .. :try_end_0} :catch_0

    move-object v9, v3

    :goto_2
    invoke-interface {v9, v4}, Lc/d/b/a/e/a/ir;->C0(Z)V

    new-instance v2, Lc/d/b/a/a/v/l;

    iget-boolean v3, v1, Lc/d/b/a/e/a/qz0;->i:Z

    const/4 v5, 0x0

    if-eqz v3, :cond_3

    iget-object v3, v1, Lc/d/b/a/e/a/qz0;->h:Lc/d/b/a/e/a/i8;

    invoke-virtual {v3, v5}, Lc/d/b/a/e/a/i8;->a(Z)Z

    move-result v3

    move v11, v3

    goto :goto_3

    :cond_3
    move v11, v5

    .line 13
    :goto_3
    sget-object v3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v3, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 14
    iget-object v3, v1, Lc/d/b/a/e/a/qz0;->a:Landroid/content/Context;

    invoke-static {v3}, Lc/d/b/a/a/v/b/g1;->i(Landroid/content/Context;)Z

    move-result v12

    iget-boolean v3, v1, Lc/d/b/a/e/a/qz0;->i:Z

    if-eqz v3, :cond_4

    iget-object v3, v1, Lc/d/b/a/e/a/qz0;->h:Lc/d/b/a/e/a/i8;

    invoke-virtual {v3}, Lc/d/b/a/e/a/i8;->b()Z

    move-result v3

    move v13, v3

    goto :goto_4

    :cond_4
    move v13, v5

    :goto_4
    iget-boolean v3, v1, Lc/d/b/a/e/a/qz0;->i:Z

    if-eqz v3, :cond_5

    iget-object v3, v1, Lc/d/b/a/e/a/qz0;->h:Lc/d/b/a/e/a/i8;

    invoke-virtual {v3}, Lc/d/b/a/e/a/i8;->c()F

    move-result v3

    goto :goto_5

    :cond_5
    const/4 v3, 0x0

    :goto_5
    move v14, v3

    iget-object v3, v1, Lc/d/b/a/e/a/qz0;->e:Lc/d/b/a/e/a/wf1;

    iget-boolean v5, v3, Lc/d/b/a/e/a/wf1;->J:Z

    iget-boolean v3, v3, Lc/d/b/a/e/a/wf1;->K:Z

    move-object v10, v2

    move/from16 v15, p1

    move/from16 v16, v5

    move/from16 v17, v3

    invoke-direct/range {v10 .. v17}, Lc/d/b/a/a/v/l;-><init>(ZZZFZZZ)V

    new-instance v3, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    invoke-virtual {v0}, Lc/d/b/a/e/a/nj0;->j()Lc/d/b/a/e/a/bc0;

    move-result-object v8

    iget-object v0, v1, Lc/d/b/a/e/a/qz0;->e:Lc/d/b/a/e/a/wf1;

    iget v10, v0, Lc/d/b/a/e/a/wf1;->L:I

    iget-object v11, v1, Lc/d/b/a/e/a/qz0;->d:Lc/d/b/a/e/a/tm;

    iget-object v12, v0, Lc/d/b/a/e/a/wf1;->A:Ljava/lang/String;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v14, v0, Lc/d/b/a/e/a/bg1;->b:Ljava/lang/String;

    iget-object v15, v0, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    iget-object v0, v1, Lc/d/b/a/e/a/qz0;->c:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    move-object v7, v3

    move-object v13, v2

    move-object/from16 v16, v0

    invoke-direct/range {v7 .. v16}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;-><init>(Lc/d/b/a/a/v/a/r;Lc/d/b/a/e/a/ir;ILc/d/b/a/e/a/tm;Ljava/lang/String;Lc/d/b/a/a/v/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v0, p2

    invoke-static {v0, v3, v4}, Lc/d/b/a/a/v/a/p;->a(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;Z)V

    return-void

    :catch_0
    move-exception v0

    const-string v2, ""

    invoke-static {v2, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
