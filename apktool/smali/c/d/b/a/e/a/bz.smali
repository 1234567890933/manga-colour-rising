.class public final Lc/d/b/a/e/a/bz;
.super Lc/d/b/a/e/a/yy;
.source ""


# instance fields
.field public final i:Landroid/content/Context;

.field public final j:Landroid/view/View;

.field public final k:Lc/d/b/a/e/a/ir;

.field public final l:Lc/d/b/a/e/a/xf1;

.field public final m:Lc/d/b/a/e/a/v00;

.field public final n:Lc/d/b/a/e/a/ue0;

.field public final o:Lc/d/b/a/e/a/qa0;

.field public final p:Lc/d/b/a/e/a/m92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/m92<",
            "Lc/d/b/a/e/a/o11;",
            ">;"
        }
    .end annotation
.end field

.field public final q:Ljava/util/concurrent/Executor;

.field public r:Lc/d/b/a/e/a/hs2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w00;Landroid/content/Context;Lc/d/b/a/e/a/xf1;Landroid/view/View;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/v00;Lc/d/b/a/e/a/ue0;Lc/d/b/a/e/a/qa0;Lc/d/b/a/e/a/m92;Ljava/util/concurrent/Executor;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w00;",
            "Landroid/content/Context;",
            "Lc/d/b/a/e/a/xf1;",
            "Landroid/view/View;",
            "Lc/d/b/a/e/a/ir;",
            "Lc/d/b/a/e/a/v00;",
            "Lc/d/b/a/e/a/ue0;",
            "Lc/d/b/a/e/a/qa0;",
            "Lc/d/b/a/e/a/m92<",
            "Lc/d/b/a/e/a/o11;",
            ">;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/yy;-><init>(Lc/d/b/a/e/a/w00;)V

    iput-object p2, p0, Lc/d/b/a/e/a/bz;->i:Landroid/content/Context;

    iput-object p4, p0, Lc/d/b/a/e/a/bz;->j:Landroid/view/View;

    iput-object p5, p0, Lc/d/b/a/e/a/bz;->k:Lc/d/b/a/e/a/ir;

    iput-object p3, p0, Lc/d/b/a/e/a/bz;->l:Lc/d/b/a/e/a/xf1;

    iput-object p6, p0, Lc/d/b/a/e/a/bz;->m:Lc/d/b/a/e/a/v00;

    iput-object p7, p0, Lc/d/b/a/e/a/bz;->n:Lc/d/b/a/e/a/ue0;

    iput-object p8, p0, Lc/d/b/a/e/a/bz;->o:Lc/d/b/a/e/a/qa0;

    iput-object p9, p0, Lc/d/b/a/e/a/bz;->p:Lc/d/b/a/e/a/m92;

    iput-object p10, p0, Lc/d/b/a/e/a/bz;->q:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/bz;->q:Ljava/util/concurrent/Executor;

    new-instance v1, Lc/d/b/a/e/a/az;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/az;-><init>(Lc/d/b/a/e/a/bz;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    invoke-super {p0}, Lc/d/b/a/e/a/x00;->a()V

    return-void
.end method

.method public final c()Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/bz;->j:Landroid/view/View;

    return-object v0
.end method

.method public final d(Landroid/view/ViewGroup;Lc/d/b/a/e/a/hs2;)V
    .locals 2

    if-eqz p1, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/bz;->k:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_0

    invoke-static {p2}, Lc/d/b/a/e/a/ws;->a(Lc/d/b/a/e/a/hs2;)Lc/d/b/a/e/a/ws;

    move-result-object v1

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/ir;->a0(Lc/d/b/a/e/a/ws;)V

    iget v0, p2, Lc/d/b/a/e/a/hs2;->d:I

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setMinimumHeight(I)V

    iget v0, p2, Lc/d/b/a/e/a/hs2;->g:I

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setMinimumWidth(I)V

    iput-object p2, p0, Lc/d/b/a/e/a/bz;->r:Lc/d/b/a/e/a/hs2;

    :cond_0
    return-void
.end method

.method public final e()Lc/d/b/a/e/a/a1;
    .locals 1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/bz;->m:Lc/d/b/a/e/a/v00;

    invoke-interface {v0}, Lc/d/b/a/e/a/v00;->zza()Lc/d/b/a/e/a/a1;

    move-result-object v0
    :try_end_0
    .catch Lc/d/b/a/e/a/qg1; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final f()Lc/d/b/a/e/a/xf1;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/bz;->r:Lc/d/b/a/e/a/hs2;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lb/v/c;->T0(Lc/d/b/a/e/a/hs2;)Lc/d/b/a/e/a/xf1;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/x00;->b:Lc/d/b/a/e/a/wf1;

    iget-boolean v1, v0, Lc/d/b/a/e/a/wf1;->W:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_1

    const-string v3, "FirstParty"

    invoke-virtual {v1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_2
    new-instance v0, Lc/d/b/a/e/a/xf1;

    iget-object v1, p0, Lc/d/b/a/e/a/bz;->j:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v1

    iget-object v3, p0, Lc/d/b/a/e/a/bz;->j:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-direct {v0, v1, v3, v2}, Lc/d/b/a/e/a/xf1;-><init>(IIZ)V

    return-object v0

    :cond_3
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/x00;->b:Lc/d/b/a/e/a/wf1;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->q:Ljava/util/List;

    .line 1
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/xf1;

    return-object v0
.end method

.method public final g()Lc/d/b/a/e/a/xf1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/bz;->l:Lc/d/b/a/e/a/xf1;

    return-object v0
.end method

.method public final h()I
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/w2;->u4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/x00;->b:Lc/d/b/a/e/a/wf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->b0:Z

    if-eqz v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/w2;->v4:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/x00;->a:Lc/d/b/a/e/a/hg1;

    iget-object v0, v0, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v0, v0, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget v0, v0, Lc/d/b/a/e/a/zf1;->c:I

    return v0
.end method

.method public final i()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/bz;->o:Lc/d/b/a/e/a/qa0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/qa0;->zza()V

    return-void
.end method
