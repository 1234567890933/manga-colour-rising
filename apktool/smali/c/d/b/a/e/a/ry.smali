.class public final Lc/d/b/a/e/a/ry;
.super Lc/d/b/a/e/a/x00;
.source ""


# instance fields
.field public final i:Lc/d/b/a/e/a/ir;

.field public final j:I

.field public final k:Landroid/content/Context;

.field public final l:Lc/d/b/a/e/a/cy;

.field public final m:Lc/d/b/a/e/a/lc0;

.field public n:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w00;Landroid/content/Context;Lc/d/b/a/e/a/ir;ILc/d/b/a/e/a/cy;Lc/d/b/a/e/a/lc0;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/x00;-><init>(Lc/d/b/a/e/a/w00;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/ry;->n:Z

    iput-object p3, p0, Lc/d/b/a/e/a/ry;->i:Lc/d/b/a/e/a/ir;

    iput-object p2, p0, Lc/d/b/a/e/a/ry;->k:Landroid/content/Context;

    iput p4, p0, Lc/d/b/a/e/a/ry;->j:I

    iput-object p5, p0, Lc/d/b/a/e/a/ry;->l:Lc/d/b/a/e/a/cy;

    iput-object p6, p0, Lc/d/b/a/e/a/ry;->m:Lc/d/b/a/e/a/lc0;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    invoke-super {p0}, Lc/d/b/a/e/a/x00;->b()V

    iget-object v0, p0, Lc/d/b/a/e/a/ry;->i:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->destroy()V

    :cond_0
    return-void
.end method

.method public final c(Landroid/app/Activity;Lc/d/b/a/e/a/an2;Z)V
    .locals 3

    if-nez p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/ry;->k:Landroid/content/Context;

    :cond_0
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

    if-eqz v0, :cond_1

    .line 3
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 4
    invoke-static {p1}, Lc/d/b/a/a/v/b/g1;->g(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_1

    const-string p3, "Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies"

    invoke-static {p3}, Lb/v/c;->t1(Ljava/lang/String;)V

    const/16 p3, 0xb

    const/4 v2, 0x0

    invoke-static {p3, v2, v2}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object p3

    invoke-interface {p2, p3}, Lc/d/b/a/e/a/an2;->W(Lc/d/b/a/e/a/xr2;)V

    sget-object p2, Lc/d/b/a/e/a/w2;->o0:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object p3, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {p3, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_3

    new-instance p2, Lc/d/b/a/e/a/un1;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    .line 7
    iget-object p3, v0, Lc/d/b/a/a/v/u;->q:Lc/d/b/a/a/v/b/i0;

    .line 8
    invoke-virtual {p3}, Lc/d/b/a/a/v/b/i0;->a()Landroid/os/Looper;

    move-result-object p3

    invoke-direct {p2, p1, p3}, Lc/d/b/a/e/a/un1;-><init>(Landroid/content/Context;Landroid/os/Looper;)V

    iget-object p1, p0, Lc/d/b/a/e/a/x00;->a:Lc/d/b/a/e/a/hg1;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object p1, p1, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-object p1, p1, Lc/d/b/a/e/a/zf1;->b:Ljava/lang/String;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/un1;->a(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-boolean v0, p0, Lc/d/b/a/e/a/ry;->n:Z

    if-eqz v0, :cond_2

    const-string v0, "App open interstitial ad is already visible."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    :cond_2
    iget-boolean v0, p0, Lc/d/b/a/e/a/ry;->n:Z

    if-nez v0, :cond_3

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ry;->m:Lc/d/b/a/e/a/lc0;

    invoke-interface {v0, p3, p1}, Lc/d/b/a/e/a/lc0;->a(ZLandroid/content/Context;)V
    :try_end_0
    .catch Lc/d/b/a/e/a/kc0; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc/d/b/a/e/a/ry;->n:Z

    return-void

    :catch_0
    move-exception p1

    invoke-static {p1}, Lb/v/c;->m0(Ljava/lang/Throwable;)Lc/d/b/a/e/a/xr2;

    move-result-object p1

    invoke-interface {p2, p1}, Lc/d/b/a/e/a/an2;->W(Lc/d/b/a/e/a/xr2;)V

    :cond_3
    return-void
.end method
