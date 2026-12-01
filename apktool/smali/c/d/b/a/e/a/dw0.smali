.class public final synthetic Lc/d/b/a/e/a/dw0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/jw0;

.field public final b:Lc/d/b/a/e/a/hg1;

.field public final c:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/jw0;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/dw0;->a:Lc/d/b/a/e/a/jw0;

    iput-object p2, p0, Lc/d/b/a/e/a/dw0;->b:Lc/d/b/a/e/a/hg1;

    iput-object p3, p0, Lc/d/b/a/e/a/dw0;->c:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 9

    iget-object p1, p0, Lc/d/b/a/e/a/dw0;->a:Lc/d/b/a/e/a/jw0;

    iget-object v0, p0, Lc/d/b/a/e/a/dw0;->b:Lc/d/b/a/e/a/hg1;

    iget-object v1, p0, Lc/d/b/a/e/a/dw0;->c:Lc/d/b/a/e/a/wf1;

    .line 1
    iget-object v2, p1, Lc/d/b/a/e/a/jw0;->b:Landroid/content/Context;

    iget-object v3, v1, Lc/d/b/a/e/a/wf1;->t:Ljava/util/List;

    invoke-static {v2, v3}, Lb/v/c;->I0(Landroid/content/Context;Ljava/util/List;)Lc/d/b/a/e/a/hs2;

    move-result-object v2

    iget-object v3, p1, Lc/d/b/a/e/a/jw0;->c:Lc/d/b/a/e/a/hk0;

    iget-object v4, v0, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v4, v4, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    invoke-virtual {v3, v2, v1, v4}, Lc/d/b/a/e/a/hk0;->a(Lc/d/b/a/e/a/hs2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v3

    iget-boolean v4, v1, Lc/d/b/a/e/a/wf1;->Q:Z

    invoke-interface {v3, v4}, Lc/d/b/a/e/a/ir;->U(Z)V

    sget-object v4, Lc/d/b/a/e/a/w2;->u4:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v5, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_0

    iget-boolean v4, v1, Lc/d/b/a/e/a/wf1;->b0:Z

    if-eqz v4, :cond_0

    iget-object v4, p1, Lc/d/b/a/e/a/jw0;->b:Landroid/content/Context;

    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v5

    invoke-static {v4, v5, v1}, Lc/d/b/a/e/a/l00;->a(Landroid/content/Context;Landroid/view/View;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/l00;

    move-result-object v4

    goto :goto_0

    :cond_0
    new-instance v4, Lc/d/b/a/e/a/kk0;

    iget-object v5, p1, Lc/d/b/a/e/a/jw0;->b:Landroid/content/Context;

    invoke-interface {v3}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v6

    iget-object v7, p1, Lc/d/b/a/e/a/jw0;->f:Lc/d/b/a/e/a/tp1;

    invoke-interface {v7, v1}, Lc/d/b/a/e/a/tp1;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc/d/b/a/a/v/b/l;

    invoke-direct {v4, v5, v6, v7}, Lc/d/b/a/e/a/kk0;-><init>(Landroid/content/Context;Landroid/view/View;Lc/d/b/a/a/v/b/l;)V

    :goto_0
    iget-object v5, p1, Lc/d/b/a/e/a/jw0;->a:Lc/d/b/a/e/a/vz;

    new-instance v6, Lc/d/b/a/e/a/m10;

    const/4 v7, 0x0

    invoke-direct {v6, v0, v1, v7}, Lc/d/b/a/e/a/m10;-><init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V

    new-instance v0, Lc/d/b/a/e/a/fz;

    .line 4
    new-instance v8, Lc/d/b/a/e/a/ew0;

    invoke-direct {v8, v3}, Lc/d/b/a/e/a/ew0;-><init>(Lc/d/b/a/e/a/ir;)V

    .line 5
    invoke-static {v2}, Lb/v/c;->T0(Lc/d/b/a/e/a/hs2;)Lc/d/b/a/e/a/xf1;

    move-result-object v2

    invoke-direct {v0, v4, v3, v8, v2}, Lc/d/b/a/e/a/fz;-><init>(Landroid/view/View;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/v00;Lc/d/b/a/e/a/xf1;)V

    invoke-virtual {v5, v6, v0}, Lc/d/b/a/e/a/vz;->c(Lc/d/b/a/e/a/m10;Lc/d/b/a/e/a/fz;)Lc/d/b/a/e/a/zy;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lc/d/b/a/e/a/nu;

    .line 6
    iget-object v2, v2, Lc/d/b/a/e/a/nu;->b1:Lc/d/b/a/e/a/w92;

    invoke-interface {v2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/gk0;

    const/4 v4, 0x0

    .line 7
    invoke-virtual {v2, v3, v4, v7}, Lc/d/b/a/e/a/gk0;->a(Lc/d/b/a/e/a/ir;ZLc/d/b/a/e/a/i8;)V

    invoke-virtual {v0}, Lc/d/b/a/e/a/y00;->d()Lc/d/b/a/e/a/i50;

    move-result-object v2

    new-instance v4, Lc/d/b/a/e/a/fw0;

    invoke-direct {v4, v3}, Lc/d/b/a/e/a/fw0;-><init>(Lc/d/b/a/e/a/ir;)V

    sget-object v5, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-virtual {v2, v4, v5}, Lc/d/b/a/e/a/q80;->E0(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    move-object v2, v0

    check-cast v2, Lc/d/b/a/e/a/nu;

    .line 8
    iget-object v2, v2, Lc/d/b/a/e/a/nu;->b1:Lc/d/b/a/e/a/w92;

    invoke-interface {v2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/gk0;

    .line 9
    iget-object v2, v1, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v4, v2, Lc/d/b/a/e/a/bg1;->b:Ljava/lang/String;

    iget-object v2, v2, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    invoke-static {v3, v4, v2}, Lc/d/b/a/e/a/gk0;->b(Lc/d/b/a/e/a/ir;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    iget-boolean v1, v1, Lc/d/b/a/e/a/wf1;->H:Z

    if-eqz v1, :cond_1

    .line 10
    new-instance v1, Lc/d/b/a/e/a/gw0;

    invoke-direct {v1, v3}, Lc/d/b/a/e/a/gw0;-><init>(Lc/d/b/a/e/a/ir;)V

    .line 11
    iget-object v4, p1, Lc/d/b/a/e/a/jw0;->e:Ljava/util/concurrent/Executor;

    move-object v6, v2

    check-cast v6, Lc/d/b/a/e/a/dn;

    .line 12
    iget-object v6, v6, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v6, v1, v4}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 13
    :cond_1
    new-instance v1, Lc/d/b/a/e/a/hw0;

    invoke-direct {v1, p1, v3}, Lc/d/b/a/e/a/hw0;-><init>(Lc/d/b/a/e/a/jw0;Lc/d/b/a/e/a/ir;)V

    iget-object p1, p1, Lc/d/b/a/e/a/jw0;->e:Ljava/util/concurrent/Executor;

    move-object v3, v2

    check-cast v3, Lc/d/b/a/e/a/dn;

    .line 14
    iget-object v3, v3, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v3, v1, p1}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 15
    new-instance p1, Lc/d/b/a/e/a/iw0;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/iw0;-><init>(Lc/d/b/a/e/a/zy;)V

    invoke-static {v2, p1, v5}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
