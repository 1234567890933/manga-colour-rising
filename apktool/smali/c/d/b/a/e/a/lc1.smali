.class public final Lc/d/b/a/e/a/lc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/yy;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/c31;

.field public final synthetic b:Lc/d/b/a/e/a/vz;

.field public final synthetic c:Lc/d/b/a/e/a/mc1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mc1;Lc/d/b/a/e/a/c31;Lc/d/b/a/e/a/vz;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    iput-object p2, p0, Lc/d/b/a/e/a/lc1;->a:Lc/d/b/a/e/a/c31;

    iput-object p3, p0, Lc/d/b/a/e/a/lc1;->b:Lc/d/b/a/e/a/vz;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/lc1;->b:Lc/d/b/a/e/a/vz;

    invoke-virtual {v0}, Lc/d/b/a/e/a/vz;->b()Lc/d/b/a/e/a/b20;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/b20;->l:Lc/d/b/a/e/a/mv0;

    invoke-static {p1, v0}, Lb/v/c;->H0(Ljava/lang/Throwable;Lc/d/b/a/e/a/mv0;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    const/4 v3, 0x0

    .line 3
    iput-object v3, v2, Lc/d/b/a/e/a/mc1;->j:Lc/d/b/a/e/a/ct1;

    .line 4
    iget-object v2, p0, Lc/d/b/a/e/a/lc1;->b:Lc/d/b/a/e/a/vz;

    invoke-virtual {v2}, Lc/d/b/a/e/a/vz;->a()Lc/d/b/a/e/a/t40;

    move-result-object v2

    .line 5
    new-instance v3, Lc/d/b/a/e/a/s40;

    invoke-direct {v3, v0}, Lc/d/b/a/e/a/s40;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 6
    sget-object v2, Lc/d/b/a/e/a/w2;->F4:Lc/d/b/a/e/a/o2;

    .line 7
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    .line 9
    iget-object v2, v2, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    .line 10
    new-instance v3, Lc/d/b/a/e/a/kc1;

    invoke-direct {v3, p0, v0}, Lc/d/b/a/e/a/kc1;-><init>(Lc/d/b/a/e/a/lc1;Lc/d/b/a/e/a/xr2;)V

    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_0
    iget-object v2, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    .line 11
    iget-object v2, v2, Lc/d/b/a/e/a/mc1;->h:Lc/d/b/a/e/a/e70;

    const/16 v3, 0x3c

    .line 12
    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/e70;->M0(I)V

    iget v0, v0, Lc/d/b/a/e/a/xr2;->b:I

    const-string v2, "BannerAdLoader.onFailure"

    invoke-static {v0, p1, v2}, Lc/d/b/a/e/a/hu0;->c(ILjava/lang/Throwable;Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/lc1;->a:Lc/d/b/a/e/a/c31;

    invoke-interface {p1}, Lc/d/b/a/e/a/c31;->zza()V

    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 6

    check-cast p1, Lc/d/b/a/e/a/yy;

    iget-object v0, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    const/4 v2, 0x0

    .line 1
    iput-object v2, v1, Lc/d/b/a/e/a/mc1;->j:Lc/d/b/a/e/a/ct1;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/mc1;->f:Landroid/view/ViewGroup;

    .line 3
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-virtual {p1}, Lc/d/b/a/e/a/yy;->c()Landroid/view/View;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Lc/d/b/a/e/a/yy;->c()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_1

    const-string v2, ""

    .line 4
    iget-object v3, p1, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    if-eqz v3, :cond_0

    .line 5
    iget-object v2, v3, Lc/d/b/a/e/a/k40;->b:Ljava/lang/String;

    .line 6
    :cond_0
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v3, v3, 0x4e

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v3, "Banner view provided from "

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " already has a parent view. Removing its old parent."

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lb/v/c;->t1(Ljava/lang/String;)V

    check-cast v1, Landroid/view/ViewGroup;

    invoke-virtual {p1}, Lc/d/b/a/e/a/yy;->c()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_1
    sget-object v1, Lc/d/b/a/e/a/w2;->F4:Lc/d/b/a/e/a/o2;

    .line 7
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 9
    iget-object v3, p1, Lc/d/b/a/e/a/x00;->g:Lc/d/b/a/e/a/p70;

    .line 10
    iget-object v3, v3, Lc/d/b/a/e/a/p70;->b:Lc/d/b/a/e/a/n70;

    .line 11
    iget-object v4, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    .line 12
    iget-object v5, v4, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    .line 13
    iget-object v3, v3, Lc/d/b/a/e/a/n70;->a:Lc/d/b/a/e/a/p70;

    .line 14
    iput-object v5, v3, Lc/d/b/a/e/a/p70;->c:Lc/d/b/a/e/a/m21;

    .line 15
    iget-object v4, v4, Lc/d/b/a/e/a/mc1;->e:Lc/d/b/a/e/a/q21;

    .line 16
    iput-object v4, v3, Lc/d/b/a/e/a/p70;->d:Lc/d/b/a/e/a/q21;

    .line 17
    :cond_2
    iget-object v3, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    .line 18
    iget-object v3, v3, Lc/d/b/a/e/a/mc1;->f:Landroid/view/ViewGroup;

    .line 19
    invoke-virtual {p1}, Lc/d/b/a/e/a/yy;->c()Landroid/view/View;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object v3, p0, Lc/d/b/a/e/a/lc1;->a:Lc/d/b/a/e/a/c31;

    invoke-interface {v3, p1}, Lc/d/b/a/e/a/c31;->b(Ljava/lang/Object;)V

    .line 20
    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 21
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    .line 22
    iget-object v2, v1, Lc/d/b/a/e/a/mc1;->b:Ljava/util/concurrent/Executor;

    .line 23
    iget-object v1, v1, Lc/d/b/a/e/a/mc1;->d:Lc/d/b/a/e/a/m21;

    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    new-instance v3, Lc/d/b/a/e/a/jc1;

    invoke-direct {v3, v1}, Lc/d/b/a/e/a/jc1;-><init>(Lc/d/b/a/e/a/m21;)V

    .line 26
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_3
    iget-object v1, p0, Lc/d/b/a/e/a/lc1;->c:Lc/d/b/a/e/a/mc1;

    .line 27
    iget-object v1, v1, Lc/d/b/a/e/a/mc1;->h:Lc/d/b/a/e/a/e70;

    .line 28
    invoke-virtual {p1}, Lc/d/b/a/e/a/yy;->h()I

    move-result p1

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/e70;->M0(I)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
