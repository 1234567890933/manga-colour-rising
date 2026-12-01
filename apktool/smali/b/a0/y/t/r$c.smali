.class public Lb/a0/y/t/r$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/a0/y/t/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final b:Lb/a0/y/t/r;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lb/a0/y/t/r;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/t/r$c;->b:Lb/a0/y/t/r;

    iput-object p2, p0, Lb/a0/y/t/r$c;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    iget-object v0, p0, Lb/a0/y/t/r$c;->b:Lb/a0/y/t/r;

    iget-object v0, v0, Lb/a0/y/t/r;->e:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lb/a0/y/t/r$c;->b:Lb/a0/y/t/r;

    iget-object v1, v1, Lb/a0/y/t/r;->c:Ljava/util/Map;

    iget-object v2, p0, Lb/a0/y/t/r$c;->c:Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/a0/y/t/r$c;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lb/a0/y/t/r$c;->b:Lb/a0/y/t/r;

    iget-object v1, v1, Lb/a0/y/t/r;->d:Ljava/util/Map;

    iget-object v2, p0, Lb/a0/y/t/r$c;->c:Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/a0/y/t/r$b;

    if-eqz v1, :cond_1

    iget-object v2, p0, Lb/a0/y/t/r$c;->c:Ljava/lang/String;

    invoke-interface {v1, v2}, Lb/a0/y/t/r$b;->b(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v1

    const-string v2, "WrkTimerRunnable"

    const-string v3, "Timer with %s is already marked as complete."

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    iget-object v5, p0, Lb/a0/y/t/r$c;->c:Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v4, v6, [Ljava/lang/Throwable;

    invoke-virtual {v1, v2, v3, v4}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
