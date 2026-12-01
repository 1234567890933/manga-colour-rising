.class public final Lc/d/b/a/e/a/mi0;
.super Lc/d/b/a/e/a/y5;
.source ""


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/ke0;

.field public d:Lc/d/b/a/e/a/jf0;

.field public e:Lc/d/b/a/e/a/fe0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/ke0;Lc/d/b/a/e/a/jf0;Lc/d/b/a/e/a/fe0;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/y5;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/mi0;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    iput-object p3, p0, Lc/d/b/a/e/a/mi0;->d:Lc/d/b/a/e/a/jf0;

    iput-object p4, p0, Lc/d/b/a/e/a/mi0;->e:Lc/d/b/a/e/a/fe0;

    return-void
.end method


# virtual methods
.method public final D3(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/mi0;->e:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_0

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/se0;->i0(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :cond_0
    return-void
.end method

.method public final E3()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lc/d/b/a/e/a/ke0;->u:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    const-string v0, "Google"

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "Illegal argument specified for omid partner name."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/mi0;->e:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/fe0;->c(Ljava/lang/String;Z)V

    :cond_1
    return-void

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0

    throw v1
.end method

.method public final H(Lc/d/b/a/c/a;)Z
    .locals 2

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Landroid/view/ViewGroup;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/mi0;->d:Lc/d/b/a/e/a/jf0;

    if-eqz v0, :cond_1

    check-cast p1, Landroid/view/ViewGroup;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/jf0;->b(Landroid/view/ViewGroup;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ke0;->i()Lc/d/b/a/e/a/ir;

    move-result-object p1

    new-instance v0, Lc/d/b/a/e/a/li0;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/li0;-><init>(Lc/d/b/a/e/a/mi0;)V

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/ir;->P(Lc/d/b/a/e/a/z4;)V

    const/4 p1, 0x1

    return p1

    :cond_1
    return v1
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/mi0;->c:Lc/d/b/a/e/a/ke0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ke0;->h()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final h()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/mi0;->e:Lc/d/b/a/e/a/fe0;

    if-eqz v0, :cond_1

    .line 1
    monitor-enter v0

    :try_start_0
    iget-boolean v1, v0, Lc/d/b/a/e/a/fe0;->u:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    :goto_0
    monitor-exit v0

    goto :goto_1

    :cond_0
    :try_start_1
    iget-object v1, v0, Lc/d/b/a/e/a/fe0;->k:Lc/d/b/a/e/a/se0;

    invoke-interface {v1}, Lc/d/b/a/e/a/se0;->m()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :goto_1
    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_1
    return-void
.end method

.method public final m()Lc/d/b/a/c/a;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/mi0;->b:Landroid/content/Context;

    .line 1
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    return-object v1
.end method
