.class public final synthetic Lc/d/b/a/e/a/qv0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/uv0;

.field public final b:Lc/d/b/a/e/a/wf1;

.field public final c:Lc/d/b/a/e/a/hg1;

.field public final d:Lc/d/b/a/e/a/lk0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uv0;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/lk0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qv0;->a:Lc/d/b/a/e/a/uv0;

    iput-object p2, p0, Lc/d/b/a/e/a/qv0;->b:Lc/d/b/a/e/a/wf1;

    iput-object p3, p0, Lc/d/b/a/e/a/qv0;->c:Lc/d/b/a/e/a/hg1;

    iput-object p4, p0, Lc/d/b/a/e/a/qv0;->d:Lc/d/b/a/e/a/lk0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/qv0;->a:Lc/d/b/a/e/a/uv0;

    iget-object v10, v0, Lc/d/b/a/e/a/qv0;->b:Lc/d/b/a/e/a/wf1;

    iget-object v2, v0, Lc/d/b/a/e/a/qv0;->c:Lc/d/b/a/e/a/hg1;

    iget-object v3, v0, Lc/d/b/a/e/a/qv0;->d:Lc/d/b/a/e/a/lk0;

    .line 1
    iget-object v4, v1, Lc/d/b/a/e/a/uv0;->c:Lc/d/b/a/e/a/hk0;

    iget-object v5, v1, Lc/d/b/a/e/a/uv0;->d:Lc/d/b/a/e/a/mg1;

    iget-object v5, v5, Lc/d/b/a/e/a/mg1;->e:Lc/d/b/a/e/a/hs2;

    iget-object v6, v2, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v6, v6, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    invoke-virtual {v4, v5, v10, v6}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v11

    iget-boolean v4, v10, Lc/d/b/a/e/a/wf1;->Q:Z

    invoke-interface {v11, v4}, Lc/d/b/a/e/a/ir;->U(Z)V

    invoke-interface {v11}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    .line 2
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    new-instance v12, Lc/d/b/a/e/a/dn;

    invoke-direct {v12}, Lc/d/b/a/e/a/dn;-><init>()V

    iget-object v13, v1, Lc/d/b/a/e/a/uv0;->a:Lc/d/b/a/e/a/my;

    new-instance v14, Lc/d/b/a/e/a/m10;

    const/4 v15, 0x0

    invoke-direct {v14, v2, v10, v15}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance v9, Lc/d/b/a/e/a/lb0;

    new-instance v8, Lc/d/b/a/e/a/wv0;

    iget-object v3, v1, Lc/d/b/a/e/a/uv0;->f:Lc/d/b/a/e/a/tm;

    iget-object v7, v1, Lc/d/b/a/e/a/uv0;->d:Lc/d/b/a/e/a/mg1;

    iget-boolean v6, v1, Lc/d/b/a/e/a/uv0;->h:Z

    iget-object v5, v1, Lc/d/b/a/e/a/uv0;->g:Lc/d/b/a/e/a/i8;

    move-object v2, v8

    move-object v4, v12

    move-object/from16 v16, v5

    move-object v5, v10

    move/from16 v17, v6

    move-object v6, v11

    move-object v15, v8

    move/from16 v8, v17

    move-object v0, v9

    move-object/from16 v9, v16

    invoke-direct/range {v2 .. v9}, Lc/d/b/a/e/a/wv0;-><init>(Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/mg1;ZLc/d/b/a/e/a/i8;)V

    invoke-direct {v0, v15, v11}, Lc/d/b/a/e/a/lb0;-><init>(Lc/d/b/a/e/a/lc0;Lc/d/b/a/e/a/ir;)V

    new-instance v2, Lc/d/b/a/e/a/ly;

    iget v3, v10, Lc/d/b/a/e/a/wf1;->U:I

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/ly;-><init>(I)V

    invoke-virtual {v13, v14, v0, v2}, Lc/d/b/a/e/a/my;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/lb0;Lc/d/b/a/e/a/ly;)Lc/d/b/a/e/a/ky;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/e/a/ky;->i()Lc/d/b/a/e/a/gk0;

    move-result-object v2

    iget-boolean v3, v1, Lc/d/b/a/e/a/uv0;->h:Z

    if-eqz v3, :cond_0

    iget-object v15, v1, Lc/d/b/a/e/a/uv0;->g:Lc/d/b/a/e/a/i8;

    goto :goto_0

    :cond_0
    const/4 v15, 0x0

    :goto_0
    const/4 v3, 0x0

    invoke-virtual {v2, v11, v3, v15}, Lc/d/b/a/e/a/gk0;->a(Lc/d/b/a/e/a/ir;ZLc/d/b/a/e/a/i8;)V

    invoke-virtual {v12, v0}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lc/d/b/a/e/a/y00;->d()Lc/d/b/a/e/a/i50;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/sv0;

    invoke-direct {v3, v11}, Lc/d/b/a/e/a/sv0;-><init>(Lc/d/b/a/e/a/ir;)V

    sget-object v4, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-virtual {v2, v3, v4}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/ky;->i()Lc/d/b/a/e/a/gk0;

    iget-object v2, v10, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v3, v2, Lc/d/b/a/e/a/bg1;->b:Ljava/lang/String;

    iget-object v2, v2, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    invoke-static {v11, v3, v2}, Lc/d/b/a/e/a/gk0;->b(Lc/d/b/a/e/a/ir;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/tv0;

    invoke-direct {v3, v1, v11, v10, v0}, Lc/d/b/a/e/a/tv0;-><init>(Lc/d/b/a/e/a/uv0;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ky;)V

    iget-object v0, v1, Lc/d/b/a/e/a/uv0;->e:Ljava/util/concurrent/Executor;

    invoke-static {v2, v3, v0}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
