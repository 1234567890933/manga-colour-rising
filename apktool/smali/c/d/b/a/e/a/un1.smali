.class public final Lc/d/b/a/e/a/un1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/os/Looper;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/un1;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/un1;->b:Landroid/os/Looper;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 4

    invoke-static {}, Lc/d/b/a/e/a/no1;->v()Lc/d/b/a/e/a/ko1;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/un1;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 1
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v2, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/no1;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/no1;->y(Lc/d/b/a/e/a/no1;Ljava/lang/String;)V

    .line 2
    sget-object v1, Lc/d/b/a/e/a/mo1;->d:Lc/d/b/a/e/a/mo1;

    .line 3
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v2, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/no1;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/no1;->x(Lc/d/b/a/e/a/no1;Lc/d/b/a/e/a/mo1;)V

    .line 4
    invoke-static {}, Lc/d/b/a/e/a/io1;->v()Lc/d/b/a/e/a/ho1;

    move-result-object v1

    .line 5
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2
    iget-object v2, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/io1;

    invoke-static {v2, p1}, Lc/d/b/a/e/a/io1;->y(Lc/d/b/a/e/a/io1;Ljava/lang/String;)V

    .line 6
    sget-object p1, Lc/d/b/a/e/a/go1;->d:Lc/d/b/a/e/a/go1;

    .line 7
    iget-boolean v2, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_3

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object v2, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/io1;

    invoke-static {v2, p1}, Lc/d/b/a/e/a/io1;->x(Lc/d/b/a/e/a/io1;Lc/d/b/a/e/a/go1;)V

    .line 8
    iget-boolean p1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz p1, :cond_4

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_4
    iget-object p1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast p1, Lc/d/b/a/e/a/no1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/io1;

    invoke-static {p1, v1}, Lc/d/b/a/e/a/no1;->z(Lc/d/b/a/e/a/no1;Lc/d/b/a/e/a/io1;)V

    .line 9
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/no1;

    iget-object v0, p0, Lc/d/b/a/e/a/un1;->a:Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/un1;->b:Landroid/os/Looper;

    new-instance v2, Lc/d/b/a/e/a/vn1;

    invoke-direct {v2, v0, v1, p1}, Lc/d/b/a/e/a/vn1;-><init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/e/a/no1;)V

    .line 10
    iget-object p1, v2, Lc/d/b/a/e/a/vn1;->c:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-boolean v0, v2, Lc/d/b/a/e/a/vn1;->d:Z

    if-nez v0, :cond_5

    const/4 v0, 0x1

    iput-boolean v0, v2, Lc/d/b/a/e/a/vn1;->d:Z

    iget-object v0, v2, Lc/d/b/a/e/a/vn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->a()V

    :cond_5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
