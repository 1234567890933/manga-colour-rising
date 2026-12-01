.class public final synthetic Lc/d/b/a/e/a/t41;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/n81;


# instance fields
.field public final a:Lc/d/b/a/e/a/u41;

.field public final b:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/u41;Landroid/os/Bundle;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/t41;->a:Lc/d/b/a/e/a/u41;

    iput-object p2, p0, Lc/d/b/a/e/a/t41;->b:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/t41;->a:Lc/d/b/a/e/a/u41;

    iget-object v1, p0, Lc/d/b/a/e/a/t41;->b:Landroid/os/Bundle;

    check-cast p1, Landroid/os/Bundle;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lc/d/b/a/e/a/w2;->h3:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v2, "quality_signals"

    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    sget-object v1, Lc/d/b/a/e/a/w2;->g3:Lc/d/b/a/e/a/o2;

    .line 4
    iget-object v2, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lc/d/b/a/e/a/u41;->g:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lc/d/b/a/e/a/u41;->c:Lc/d/b/a/e/a/i20;

    iget-object v3, v0, Lc/d/b/a/e/a/u41;->e:Lc/d/b/a/e/a/mg1;

    iget-object v3, v3, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/i20;->a(Lc/d/b/a/e/a/ds2;)V

    const-string v2, "quality_signals"

    iget-object v3, v0, Lc/d/b/a/e/a/u41;->d:Lc/d/b/a/e/a/gh1;

    invoke-virtual {v3}, Lc/d/b/a/e/a/gh1;->a()Landroid/os/Bundle;

    move-result-object v3

    invoke-virtual {p1, v2, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    monitor-exit v1

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    iget-object v1, v0, Lc/d/b/a/e/a/u41;->c:Lc/d/b/a/e/a/i20;

    iget-object v2, v0, Lc/d/b/a/e/a/u41;->e:Lc/d/b/a/e/a/mg1;

    iget-object v2, v2, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/i20;->a(Lc/d/b/a/e/a/ds2;)V

    const-string v1, "quality_signals"

    iget-object v2, v0, Lc/d/b/a/e/a/u41;->d:Lc/d/b/a/e/a/gh1;

    invoke-virtual {v2}, Lc/d/b/a/e/a/gh1;->a()Landroid/os/Bundle;

    move-result-object v2

    invoke-virtual {p1, v1, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    :goto_0
    const-string v1, "seq_num"

    iget-object v2, v0, Lc/d/b/a/e/a/u41;->a:Ljava/lang/String;

    invoke-virtual {p1, v1, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, v0, Lc/d/b/a/e/a/u41;->f:Lc/d/b/a/a/v/b/v0;

    invoke-interface {v1}, Lc/d/b/a/a/v/b/v0;->C()Z

    move-result v1

    if-eqz v1, :cond_2

    const-string v0, ""

    goto :goto_1

    :cond_2
    iget-object v0, v0, Lc/d/b/a/e/a/u41;->b:Ljava/lang/String;

    :goto_1
    const-string v1, "session_id"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
