.class public final synthetic Lc/d/b/a/e/a/gx0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/lx0;

.field public final b:Lc/d/b/a/e/a/wf1;

.field public final c:Lc/d/b/a/e/a/hg1;

.field public final d:Lc/d/b/a/e/a/lk0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/lx0;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/lk0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/gx0;->a:Lc/d/b/a/e/a/lx0;

    iput-object p2, p0, Lc/d/b/a/e/a/gx0;->b:Lc/d/b/a/e/a/wf1;

    iput-object p3, p0, Lc/d/b/a/e/a/gx0;->c:Lc/d/b/a/e/a/hg1;

    iput-object p4, p0, Lc/d/b/a/e/a/gx0;->d:Lc/d/b/a/e/a/lk0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 19

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/gx0;->a:Lc/d/b/a/e/a/lx0;

    iget-object v11, v0, Lc/d/b/a/e/a/gx0;->b:Lc/d/b/a/e/a/wf1;

    iget-object v2, v0, Lc/d/b/a/e/a/gx0;->c:Lc/d/b/a/e/a/hg1;

    iget-object v3, v0, Lc/d/b/a/e/a/gx0;->d:Lc/d/b/a/e/a/lk0;

    .line 1
    iget-object v4, v1, Lc/d/b/a/e/a/lx0;->b:Lc/d/b/a/e/a/hk0;

    iget-object v5, v1, Lc/d/b/a/e/a/lx0;->d:Lc/d/b/a/e/a/mg1;

    iget-object v5, v5, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    iget-object v6, v2, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v6, v6, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    invoke-virtual {v4, v5, v11, v6}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v12

    iget-boolean v4, v11, Lc/d/b/a/e/a/wf1;->Q:Z

    invoke-interface {v12, v4}, Lc/d/b/a/e/a/ir;->U(Z)V

    invoke-interface {v12}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    .line 2
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    new-instance v13, Lc/d/b/a/e/a/dn;

    invoke-direct {v13}, Lc/d/b/a/e/a/dn;-><init>()V

    iget-object v14, v1, Lc/d/b/a/e/a/lx0;->c:Lc/d/b/a/e/a/dc0;

    new-instance v15, Lc/d/b/a/e/a/m10;

    const/4 v10, 0x0

    invoke-direct {v15, v2, v11, v10}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance v9, Lc/d/b/a/e/a/lb0;

    new-instance v8, Lc/d/b/a/e/a/kx0;

    iget-object v3, v1, Lc/d/b/a/e/a/lx0;->a:Landroid/content/Context;

    iget-object v4, v1, Lc/d/b/a/e/a/lx0;->f:Lc/d/b/a/e/a/tm;

    iget-object v7, v1, Lc/d/b/a/e/a/lx0;->d:Lc/d/b/a/e/a/mg1;

    iget-boolean v6, v1, Lc/d/b/a/e/a/lx0;->h:Z

    iget-object v5, v1, Lc/d/b/a/e/a/lx0;->g:Lc/d/b/a/e/a/i8;

    move-object v2, v8

    move-object/from16 v16, v5

    move-object v5, v13

    move/from16 v17, v6

    move-object v6, v11

    move-object/from16 v18, v7

    move-object v7, v12

    move-object v0, v8

    move-object/from16 v8, v18

    move-object/from16 v18, v11

    move-object v11, v9

    move/from16 v9, v17

    move-object/from16 v17, v10

    move-object/from16 v10, v16

    invoke-direct/range {v2 .. v10}, Lc/d/b/a/e/a/kx0;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/mg1;ZLc/d/b/a/e/a/i8;)V

    invoke-direct {v11, v0, v12}, Lc/d/b/a/e/a/lb0;-><init>(Lc/d/b/a/e/a/lc0;Lc/d/b/a/e/a/ir;)V

    invoke-virtual {v14, v15, v11}, Lc/d/b/a/e/a/dc0;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/lb0;)Lc/d/b/a/e/a/ib0;

    move-result-object v0

    invoke-virtual {v13, v0}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lc/d/b/a/e/a/y00;->d()Lc/d/b/a/e/a/i50;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/ix0;

    invoke-direct {v3, v12}, Lc/d/b/a/e/a/ix0;-><init>(Lc/d/b/a/e/a/ir;)V

    sget-object v4, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-virtual {v2, v3, v4}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/ib0;->k()Lc/d/b/a/e/a/gk0;

    move-result-object v2

    iget-boolean v3, v1, Lc/d/b/a/e/a/lx0;->h:Z

    if-eqz v3, :cond_0

    iget-object v10, v1, Lc/d/b/a/e/a/lx0;->g:Lc/d/b/a/e/a/i8;

    goto :goto_0

    :cond_0
    move-object/from16 v10, v17

    :goto_0
    const/4 v3, 0x1

    invoke-virtual {v2, v12, v3, v10}, Lc/d/b/a/e/a/gk0;->a(Lc/d/b/a/e/a/ir;ZLc/d/b/a/e/a/i8;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/ib0;->k()Lc/d/b/a/e/a/gk0;

    move-object/from16 v2, v18

    iget-object v3, v2, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v4, v3, Lc/d/b/a/e/a/bg1;->b:Ljava/lang/String;

    iget-object v3, v3, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    invoke-static {v12, v4, v3}, Lc/d/b/a/e/a/gk0;->b(Lc/d/b/a/e/a/ir;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/ct1;

    move-result-object v3

    new-instance v4, Lc/d/b/a/e/a/jx0;

    invoke-direct {v4, v1, v12, v2, v0}, Lc/d/b/a/e/a/jx0;-><init>(Lc/d/b/a/e/a/lx0;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ib0;)V

    iget-object v0, v1, Lc/d/b/a/e/a/lx0;->e:Ljava/util/concurrent/Executor;

    invoke-static {v3, v4, v0}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
