.class public final synthetic Lc/d/b/a/e/a/yv0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/bw0;

.field public final b:Lc/d/b/a/e/a/hg1;

.field public final c:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/bw0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yv0;->a:Lc/d/b/a/e/a/bw0;

    iput-object p2, p0, Lc/d/b/a/e/a/yv0;->b:Lc/d/b/a/e/a/hg1;

    iput-object p3, p0, Lc/d/b/a/e/a/yv0;->c:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 13

    iget-object p1, p0, Lc/d/b/a/e/a/yv0;->a:Lc/d/b/a/e/a/bw0;

    iget-object v0, p0, Lc/d/b/a/e/a/yv0;->b:Lc/d/b/a/e/a/hg1;

    iget-object v1, p0, Lc/d/b/a/e/a/yv0;->c:Lc/d/b/a/e/a/wf1;

    .line 1
    iget-object v2, p1, Lc/d/b/a/e/a/bw0;->b:Landroid/content/Context;

    iget-object v3, v1, Lc/d/b/a/e/a/wf1;->t:Ljava/util/List;

    invoke-static {v2, v3}, Lb/v/c;->I0(Landroid/content/Context;Ljava/util/List;)Lc/d/b/a/e/a/hs2;

    move-result-object v2

    iget-object v3, p1, Lc/d/b/a/e/a/bw0;->c:Lc/d/b/a/e/a/hk0;

    iget-object v4, v0, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v4, v4, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    invoke-virtual {v3, v2, v1, v4}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v3

    iget-object p1, p1, Lc/d/b/a/e/a/bw0;->a:Lc/d/b/a/e/a/dy;

    new-instance v4, Lc/d/b/a/e/a/m10;

    const/4 v12, 0x0

    invoke-direct {v4, v0, v1, v12}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance v0, Lc/d/b/a/e/a/yx;

    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v6

    invoke-static {v2}, Lb/v/c;->T0(Lc/d/b/a/e/a/hs2;)Lc/d/b/a/e/a/xf1;

    move-result-object v8

    iget v9, v1, Lc/d/b/a/e/a/wf1;->U:I

    iget-boolean v10, v1, Lc/d/b/a/e/a/wf1;->Y:Z

    iget-boolean v11, v1, Lc/d/b/a/e/a/wf1;->J:Z

    move-object v5, v0

    move-object v7, v3

    invoke-direct/range {v5 .. v11}, Lc/d/b/a/e/a/yx;-><init>(Landroid/view/View;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/xf1;IZZ)V

    invoke-virtual {p1, v4, v0}, Lc/d/b/a/e/a/dy;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/yx;)Lc/d/b/a/e/a/xx;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/ju;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/ju;->F0:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/gk0;

    const/4 v2, 0x0

    .line 3
    invoke-virtual {v0, v3, v2, v12}, Lc/d/b/a/e/a/gk0;->a(Lc/d/b/a/e/a/ir;ZLc/d/b/a/e/a/i8;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/y00;->d()Lc/d/b/a/e/a/i50;

    move-result-object v0

    new-instance v2, Lc/d/b/a/e/a/zv0;

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/zv0;-><init>(Lc/d/b/a/e/a/ir;)V

    sget-object v4, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-virtual {v0, v2, v4}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    move-object v0, p1

    check-cast v0, Lc/d/b/a/e/a/ju;

    .line 4
    iget-object v0, v0, Lc/d/b/a/e/a/ju;->F0:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/gk0;

    .line 5
    iget-object v0, v1, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v1, v0, Lc/d/b/a/e/a/bg1;->b:Ljava/lang/String;

    iget-object v0, v0, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    invoke-static {v3, v1, v0}, Lc/d/b/a/e/a/gk0;->b(Lc/d/b/a/e/a/ir;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/aw0;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/aw0;-><init>(Lc/d/b/a/e/a/xx;)V

    invoke-static {v0, v1, v4}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
