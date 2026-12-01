.class public final Lc/d/b/a/e/a/gk;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gl2;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/String;

.field public e:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :cond_0
    iput-object p1, p0, Lc/d/b/a/e/a/gk;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/gk;->d:Ljava/lang/String;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/gk;->e:Z

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/gk;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final Y(Lc/d/b/a/e/a/fl2;)V
    .locals 0

    iget-boolean p1, p1, Lc/d/b/a/e/a/fl2;->j:Z

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/gk;->a(Z)V

    return-void
.end method

.method public final a(Z)V
    .locals 5

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->x:Lc/d/b/a/e/a/yk;

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/a/gk;->b:Landroid/content/Context;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/yk;->f(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/gk;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-boolean v2, p0, Lc/d/b/a/e/a/gk;->e:Z

    if-ne v2, p1, :cond_1

    monitor-exit v1

    return-void

    :cond_1
    iput-boolean p1, p0, Lc/d/b/a/e/a/gk;->e:Z

    iget-object p1, p0, Lc/d/b/a/e/a/gk;->d:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_2

    monitor-exit v1

    return-void

    :cond_2
    iget-boolean p1, p0, Lc/d/b/a/e/a/gk;->e:Z

    if-eqz p1, :cond_5

    .line 3
    iget-object p1, v0, Lc/d/b/a/a/v/u;->x:Lc/d/b/a/e/a/yk;

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/gk;->b:Landroid/content/Context;

    iget-object v2, p0, Lc/d/b/a/e/a/gk;->d:Ljava/lang/String;

    .line 5
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/yk;->f(Landroid/content/Context;)Z

    move-result v3

    if-nez v3, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {v0}, Lc/d/b/a/e/a/yk;->m(Landroid/content/Context;)Z

    move-result v3

    const-string v4, "beginAdUnitExposure"

    if-eqz v3, :cond_4

    new-instance v0, Lc/d/b/a/e/a/nk;

    invoke-direct {v0, v2}, Lc/d/b/a/e/a/nk;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4, v0}, Lc/d/b/a/e/a/yk;->d(Ljava/lang/String;Lc/d/b/a/e/a/xk;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_4
    invoke-virtual {p1, v0, v2, v4}, Lc/d/b/a/e/a/yk;->p(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 6
    :cond_5
    iget-object p1, v0, Lc/d/b/a/a/v/u;->x:Lc/d/b/a/e/a/yk;

    .line 7
    iget-object v0, p0, Lc/d/b/a/e/a/gk;->b:Landroid/content/Context;

    iget-object v2, p0, Lc/d/b/a/e/a/gk;->d:Ljava/lang/String;

    .line 8
    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/yk;->f(Landroid/content/Context;)Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_0

    :cond_6
    invoke-static {v0}, Lc/d/b/a/e/a/yk;->m(Landroid/content/Context;)Z

    move-result v3

    const-string v4, "endAdUnitExposure"

    if-eqz v3, :cond_7

    new-instance v0, Lc/d/b/a/e/a/ok;

    invoke-direct {v0, v2}, Lc/d/b/a/e/a/ok;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4, v0}, Lc/d/b/a/e/a/yk;->d(Ljava/lang/String;Lc/d/b/a/e/a/xk;)V

    goto :goto_0

    :cond_7
    invoke-virtual {p1, v0, v2, v4}, Lc/d/b/a/e/a/yk;->p(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    :goto_0
    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
