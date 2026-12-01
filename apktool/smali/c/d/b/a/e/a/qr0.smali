.class public final Lc/d/b/a/e/a/qr0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/j70;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/yk;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/yk;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qr0;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/qr0;->c:Lc/d/b/a/e/a/yk;

    return-void
.end method


# virtual methods
.method public final R(Lc/d/b/a/e/a/hg1;)V
    .locals 4

    iget-object v0, p1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v0, v0, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-object v0, v0, Lc/d/b/a/e/a/zf1;->d:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/qr0;->c:Lc/d/b/a/e/a/yk;

    iget-object v1, p0, Lc/d/b/a/e/a/qr0;->b:Landroid/content/Context;

    iget-object v2, p1, Lc/d/b/a/e/a/hg1;->a:Lc/d/b/a/e/a/eg1;

    iget-object v2, v2, Lc/d/b/a/e/a/eg1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v2, v2, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lc/d/b/a/e/a/w2;->e0:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/yk;->f(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1}, Lc/d/b/a/e/a/yk;->m(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/yk;->l:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 4
    :cond_1
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/qr0;->c:Lc/d/b/a/e/a/yk;

    iget-object v1, p0, Lc/d/b/a/e/a/qr0;->b:Landroid/content/Context;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object p1, p1, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-object p1, p1, Lc/d/b/a/e/a/zf1;->d:Ljava/lang/String;

    const-string v2, "_aq"

    const/4 v3, 0x0

    .line 5
    invoke-virtual {v0, v1, v2, p1, v3}, Lc/d/b/a/e/a/yk;->n(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_2
    return-void
.end method

.method public final z0(Lc/d/b/a/e/a/xh;)V
    .locals 0

    return-void
.end method
