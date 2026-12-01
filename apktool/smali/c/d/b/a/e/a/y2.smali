.class public final synthetic Lc/d/b/a/e/a/y2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/z2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/z2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/y2;->b:Lc/d/b/a/e/a/z2;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/y2;->b:Lc/d/b/a/e/a/z2;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    :goto_0
    :try_start_0
    iget-object v1, v0, Lc/d/b/a/e/a/z2;->a:Ljava/util/concurrent/BlockingQueue;

    invoke-interface {v1}, Ljava/util/concurrent/BlockingQueue;->take()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/j3;

    invoke-virtual {v1}, Lc/d/b/a/e/a/j3;->b()Lc/d/b/a/e/a/i3;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    iget-object v3, v2, Lc/d/b/a/e/a/i3;->a:Ljava/lang/String;

    .line 3
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v3, v0, Lc/d/b/a/e/a/z2;->b:Ljava/util/LinkedHashMap;

    .line 4
    iget-object v4, v1, Lc/d/b/a/e/a/j3;->c:Ljava/lang/Object;

    monitor-enter v4

    .line 5
    :try_start_1
    sget-object v5, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v5, v5, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 6
    invoke-virtual {v5}, Lc/d/b/a/e/a/am;->a()Lc/d/b/a/e/a/z2;

    iget-object v1, v1, Lc/d/b/a/e/a/j3;->b:Ljava/util/Map;

    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    invoke-virtual {v0, v3, v1}, Lc/d/b/a/e/a/z2;->a(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/z2;->b(Ljava/util/Map;Lc/d/b/a/e/a/i3;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 8
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catch_0
    move-exception v0

    const-string v1, "CsiReporter:reporter interrupted"

    .line 9
    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
