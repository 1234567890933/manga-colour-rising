.class public final Lc/d/b/a/e/a/mj0;
.super Lc/d/b/a/e/a/x00;
.source ""


# instance fields
.field public final i:Landroid/content/Context;

.field public final j:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lc/d/b/a/e/a/ir;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Lc/d/b/a/e/a/lc0;

.field public final l:Lc/d/b/a/e/a/ca0;

.field public final m:Lc/d/b/a/e/a/d50;

.field public final n:Lc/d/b/a/e/a/k60;

.field public final o:Lc/d/b/a/e/a/r10;

.field public final p:Lc/d/b/a/e/a/aj;

.field public final q:Lc/d/b/a/e/a/un1;

.field public r:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w00;Landroid/content/Context;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/lc0;Lc/d/b/a/e/a/ca0;Lc/d/b/a/e/a/d50;Lc/d/b/a/e/a/k60;Lc/d/b/a/e/a/r10;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/un1;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/x00;-><init>(Lc/d/b/a/e/a/w00;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/mj0;->r:Z

    iput-object p2, p0, Lc/d/b/a/e/a/mj0;->i:Landroid/content/Context;

    iput-object p4, p0, Lc/d/b/a/e/a/mj0;->k:Lc/d/b/a/e/a/lc0;

    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lc/d/b/a/e/a/mj0;->j:Ljava/lang/ref/WeakReference;

    iput-object p5, p0, Lc/d/b/a/e/a/mj0;->l:Lc/d/b/a/e/a/ca0;

    iput-object p6, p0, Lc/d/b/a/e/a/mj0;->m:Lc/d/b/a/e/a/d50;

    iput-object p7, p0, Lc/d/b/a/e/a/mj0;->n:Lc/d/b/a/e/a/k60;

    iput-object p8, p0, Lc/d/b/a/e/a/mj0;->o:Lc/d/b/a/e/a/r10;

    iput-object p10, p0, Lc/d/b/a/e/a/mj0;->q:Lc/d/b/a/e/a/un1;

    new-instance p1, Lc/d/b/a/e/a/mj;

    iget-object p2, p9, Lc/d/b/a/e/a/wf1;->l:Lc/d/b/a/e/a/wi;

    if-eqz p2, :cond_0

    iget-object p3, p2, Lc/d/b/a/e/a/wi;->b:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const-string p3, ""

    :goto_0
    if-eqz p2, :cond_1

    iget p2, p2, Lc/d/b/a/e/a/wi;->c:I

    goto :goto_1

    :cond_1
    const/4 p2, 0x1

    :goto_1
    invoke-direct {p1, p3, p2}, Lc/d/b/a/e/a/mj;-><init>(Ljava/lang/String;I)V

    iput-object p1, p0, Lc/d/b/a/e/a/mj0;->p:Lc/d/b/a/e/a/aj;

    return-void
.end method


# virtual methods
.method public final c(ZLandroid/app/Activity;)Z
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/w2;->n0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 3
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/mj0;->i:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/a/v/b/g1;->g(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p1, "Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://googlemobileadssdk.page.link/admob-interstitial-policies"

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/mj0;->m:Lc/d/b/a/e/a/d50;

    .line 5
    sget-object p2, Lc/d/b/a/e/a/z40;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 6
    sget-object p1, Lc/d/b/a/e/a/w2;->o0:Lc/d/b/a/e/a/o2;

    .line 7
    iget-object p2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/mj0;->q:Lc/d/b/a/e/a/un1;

    iget-object p2, p0, Lc/d/b/a/e/a/x00;->a:Lc/d/b/a/e/a/hg1;

    iget-object p2, p2, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object p2, p2, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-object p2, p2, Lc/d/b/a/e/a/zf1;->b:Ljava/lang/String;

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/un1;->a(Ljava/lang/String;)V

    :cond_0
    return v2

    :cond_1
    iget-boolean v0, p0, Lc/d/b/a/e/a/mj0;->r:Z

    if-eqz v0, :cond_2

    const-string p1, "The rewarded ad have been showed."

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/mj0;->m:Lc/d/b/a/e/a/d50;

    const/16 p2, 0xa

    const/4 v0, 0x0

    invoke-static {p2, v0, v0}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object p2

    .line 9
    new-instance v0, Lc/d/b/a/e/a/x40;

    invoke-direct {v0, p2}, Lc/d/b/a/e/a/x40;-><init>(Lc/d/b/a/e/a/xr2;)V

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return v2

    :cond_2
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lc/d/b/a/e/a/mj0;->r:Z

    iget-object v1, p0, Lc/d/b/a/e/a/mj0;->l:Lc/d/b/a/e/a/ca0;

    .line 11
    sget-object v3, Lc/d/b/a/e/a/aa0;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v1, v3}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    if-nez p2, :cond_3

    .line 12
    iget-object p2, p0, Lc/d/b/a/e/a/mj0;->i:Landroid/content/Context;

    :cond_3
    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/mj0;->k:Lc/d/b/a/e/a/lc0;

    invoke-interface {v1, p1, p2}, Lc/d/b/a/e/a/lc0;->a(ZLandroid/content/Context;)V

    iget-object p1, p0, Lc/d/b/a/e/a/mj0;->l:Lc/d/b/a/e/a/ca0;

    .line 13
    sget-object p2, Lc/d/b/a/e/a/ba0;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V
    :try_end_0
    .catch Lc/d/b/a/e/a/kc0; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    move-exception p1

    .line 14
    iget-object p2, p0, Lc/d/b/a/e/a/mj0;->m:Lc/d/b/a/e/a/d50;

    .line 15
    new-instance v0, Lc/d/b/a/e/a/y40;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/y40;-><init>(Lc/d/b/a/e/a/kc0;)V

    invoke-virtual {p2, v0}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return v2
.end method

.method public final finalize()V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/mj0;->j:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ir;

    sget-object v1, Lc/d/b/a/e/a/w2;->g4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Lc/d/b/a/e/a/mj0;->r:Z

    if-nez v1, :cond_1

    if-eqz v0, :cond_1

    sget-object v1, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    .line 3
    new-instance v2, Lc/d/b/a/e/a/lj0;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/lj0;-><init>(Lc/d/b/a/e/a/ir;)V

    .line 4
    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    if-eqz v0, :cond_1

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->destroy()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    :goto_0
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    return-void

    :catchall_0
    move-exception v0

    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    throw v0
.end method
