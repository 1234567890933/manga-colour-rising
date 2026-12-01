.class public final synthetic Lc/d/b/a/e/a/mo0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/uo0;

.field public final c:Ljava/lang/Object;

.field public final d:Lc/d/b/a/e/a/dn;

.field public final e:Ljava/lang/String;

.field public final f:J


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uo0;Ljava/lang/Object;Lc/d/b/a/e/a/dn;Ljava/lang/String;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/mo0;->b:Lc/d/b/a/e/a/uo0;

    iput-object p2, p0, Lc/d/b/a/e/a/mo0;->c:Ljava/lang/Object;

    iput-object p3, p0, Lc/d/b/a/e/a/mo0;->d:Lc/d/b/a/e/a/dn;

    iput-object p4, p0, Lc/d/b/a/e/a/mo0;->e:Ljava/lang/String;

    iput-wide p5, p0, Lc/d/b/a/e/a/mo0;->f:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    iget-object v0, p0, Lc/d/b/a/e/a/mo0;->b:Lc/d/b/a/e/a/uo0;

    iget-object v1, p0, Lc/d/b/a/e/a/mo0;->c:Ljava/lang/Object;

    iget-object v2, p0, Lc/d/b/a/e/a/mo0;->d:Lc/d/b/a/e/a/dn;

    iget-object v3, p0, Lc/d/b/a/e/a/mo0;->e:Ljava/lang/String;

    iget-wide v4, p0, Lc/d/b/a/e/a/mo0;->f:J

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    invoke-virtual {v2}, Lc/d/b/a/e/a/dn;->isDone()Z

    move-result v6

    if-nez v6, :cond_0

    const-string v6, "Timeout."

    const/4 v7, 0x0

    .line 2
    sget-object v8, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v8, v8, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 3
    invoke-interface {v8}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v8

    sub-long/2addr v8, v4

    long-to-int v4, v8

    .line 4
    iget-object v5, v0, Lc/d/b/a/e/a/uo0;->n:Ljava/util/Map;

    new-instance v8, Lc/d/b/a/e/a/m9;

    invoke-direct {v8, v3, v7, v4, v6}, Lc/d/b/a/e/a/m9;-><init>(Ljava/lang/String;ZILjava/lang/String;)V

    invoke-interface {v5, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iget-object v4, v0, Lc/d/b/a/e/a/uo0;->l:Lc/d/b/a/e/a/gn0;

    const-string v5, "timeout"

    invoke-virtual {v4, v3, v5}, Lc/d/b/a/e/a/gn0;->c(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v0, Lc/d/b/a/e/a/uo0;->o:Lc/d/b/a/e/a/v90;

    const-string v4, "timeout"

    .line 6
    new-instance v5, Lc/d/b/a/e/a/s90;

    invoke-direct {v5, v3, v4}, Lc/d/b/a/e/a/s90;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 7
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/dn;->a(Ljava/lang/Object;)Z

    :cond_0
    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
