.class public final synthetic Lc/d/b/a/e/a/kz0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/rz0;

.field public final b:Lc/d/b/a/e/a/wf1;

.field public final c:Lc/d/b/a/e/a/hg1;

.field public final d:Lc/d/b/a/e/a/lk0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/rz0;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/lk0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/kz0;->a:Lc/d/b/a/e/a/rz0;

    iput-object p2, p0, Lc/d/b/a/e/a/kz0;->b:Lc/d/b/a/e/a/wf1;

    iput-object p3, p0, Lc/d/b/a/e/a/kz0;->c:Lc/d/b/a/e/a/hg1;

    iput-object p4, p0, Lc/d/b/a/e/a/kz0;->d:Lc/d/b/a/e/a/lk0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 19

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/kz0;->a:Lc/d/b/a/e/a/rz0;

    iget-object v12, v0, Lc/d/b/a/e/a/kz0;->b:Lc/d/b/a/e/a/wf1;

    iget-object v2, v0, Lc/d/b/a/e/a/kz0;->c:Lc/d/b/a/e/a/hg1;

    iget-object v3, v0, Lc/d/b/a/e/a/kz0;->d:Lc/d/b/a/e/a/lk0;

    .line 1
    iget-object v4, v1, Lc/d/b/a/e/a/rz0;->b:Lc/d/b/a/e/a/hk0;

    iget-object v5, v1, Lc/d/b/a/e/a/rz0;->d:Lc/d/b/a/e/a/mg1;

    iget-object v5, v5, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    iget-object v6, v2, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v6, v6, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    invoke-virtual {v4, v5, v12, v6}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v13

    iget-boolean v4, v12, Lc/d/b/a/e/a/wf1;->Q:Z

    invoke-interface {v13, v4}, Lc/d/b/a/e/a/ir;->U(Z)V

    invoke-interface {v13}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    .line 2
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    new-instance v14, Lc/d/b/a/e/a/dn;

    invoke-direct {v14}, Lc/d/b/a/e/a/dn;-><init>()V

    iget-object v15, v1, Lc/d/b/a/e/a/rz0;->c:Lc/d/b/a/e/a/pj0;

    new-instance v11, Lc/d/b/a/e/a/m10;

    const/4 v10, 0x0

    invoke-direct {v11, v2, v12, v10}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance v9, Lc/d/b/a/e/a/oj0;

    new-instance v8, Lc/d/b/a/e/a/qz0;

    iget-object v3, v1, Lc/d/b/a/e/a/rz0;->a:Landroid/content/Context;

    iget-object v4, v1, Lc/d/b/a/e/a/rz0;->b:Lc/d/b/a/e/a/hk0;

    iget-object v5, v1, Lc/d/b/a/e/a/rz0;->d:Lc/d/b/a/e/a/mg1;

    iget-object v6, v1, Lc/d/b/a/e/a/rz0;->f:Lc/d/b/a/e/a/tm;

    iget-object v7, v1, Lc/d/b/a/e/a/rz0;->g:Lc/d/b/a/e/a/i8;

    iget-boolean v2, v1, Lc/d/b/a/e/a/rz0;->h:Z

    move/from16 v16, v2

    move-object v2, v8

    move-object/from16 v17, v7

    move-object v7, v12

    move-object v0, v8

    move-object v8, v14

    move-object/from16 p1, v12

    move-object v12, v9

    move-object v9, v13

    move-object/from16 v18, v10

    move-object/from16 v10, v17

    move-object/from16 v17, v1

    move-object v1, v11

    move/from16 v11, v16

    invoke-direct/range {v2 .. v11}, Lc/d/b/a/e/a/qz0;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/hk0;Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/i8;Z)V

    invoke-direct {v12, v0, v13}, Lc/d/b/a/e/a/oj0;-><init>(Lc/d/b/a/e/a/lc0;Lc/d/b/a/e/a/ir;)V

    invoke-virtual {v15, v1, v12}, Lc/d/b/a/e/a/pj0;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/oj0;)Lc/d/b/a/e/a/nj0;

    move-result-object v0

    invoke-virtual {v14, v0}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lc/d/b/a/e/a/nj0;->k()Lc/d/b/a/e/a/xa0;

    move-result-object v1

    .line 4
    new-instance v2, Lc/d/b/a/e/a/v8;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/v8;-><init>(Lc/d/b/a/e/a/t8;)V

    const-string v1, "/reward"

    invoke-interface {v13, v1, v2}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    .line 5
    invoke-virtual {v0}, Lc/d/b/a/e/a/y00;->d()Lc/d/b/a/e/a/i50;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/mz0;

    invoke-direct {v2, v13}, Lc/d/b/a/e/a/mz0;-><init>(Lc/d/b/a/e/a/ir;)V

    sget-object v3, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/nj0;->l()Lc/d/b/a/e/a/gk0;

    move-result-object v1

    move-object/from16 v2, v17

    iget-boolean v3, v2, Lc/d/b/a/e/a/rz0;->h:Z

    if-eqz v3, :cond_0

    iget-object v10, v2, Lc/d/b/a/e/a/rz0;->g:Lc/d/b/a/e/a/i8;

    goto :goto_0

    :cond_0
    move-object/from16 v10, v18

    :goto_0
    const/4 v3, 0x1

    invoke-virtual {v1, v13, v3, v10}, Lc/d/b/a/e/a/gk0;->a(Lc/d/b/a/e/a/ir;ZLc/d/b/a/e/a/i8;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/nj0;->l()Lc/d/b/a/e/a/gk0;

    move-object/from16 v1, p1

    iget-object v3, v1, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v4, v3, Lc/d/b/a/e/a/bg1;->b:Ljava/lang/String;

    iget-object v3, v3, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    invoke-static {v13, v4, v3}, Lc/d/b/a/e/a/gk0;->b(Lc/d/b/a/e/a/ir;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/ct1;

    move-result-object v3

    new-instance v4, Lc/d/b/a/e/a/nz0;

    invoke-direct {v4, v2, v13, v1, v0}, Lc/d/b/a/e/a/nz0;-><init>(Lc/d/b/a/e/a/rz0;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/nj0;)V

    iget-object v0, v2, Lc/d/b/a/e/a/rz0;->e:Ljava/util/concurrent/Executor;

    invoke-static {v3, v4, v0}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
