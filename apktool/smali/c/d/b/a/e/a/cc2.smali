.class public final Lc/d/b/a/e/a/cc2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# instance fields
.field public final h:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V
    .locals 7

    const-string v2, "yDUOEOd3qLo5ZpKjCYEOj8+U14MvGaP5ELj9yMB433gvepEHK9ar+gaRAmAXdj2V"

    const-string v3, "09eRUZdqb759OOWjinfRK6uvvd7/10EvxFxPpHHu4uM="

    const/16 v6, 0x3d

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/eb2;->q:Lc/d/b/a/e/a/wa2;

    .line 2
    iget-boolean p1, p1, Lc/d/b/a/e/a/wa2;->a:Z

    .line 3
    iput-boolean p1, p0, Lc/d/b/a/e/a/cc2;->h:Z

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 1
    iget-object v2, v2, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const/4 v2, 0x1

    .line 2
    iget-boolean v4, p0, Lc/d/b/a/e/a/cc2;->h:Z

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    aput-object v4, v1, v2

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    monitor-enter v2

    :try_start_0
    iget-object v4, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    .line 3
    iget-boolean v5, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_0

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v4, Lc/d/b/a/e/a/u42;->d:Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v3, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/w01;

    invoke-static {v3, v0, v1}, Lc/d/b/a/e/a/w01;->a0(Lc/d/b/a/e/a/w01;J)V

    .line 4
    monitor-exit v2

    return-void

    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
