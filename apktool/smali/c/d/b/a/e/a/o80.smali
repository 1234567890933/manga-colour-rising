.class public final synthetic Lc/d/b/a/e/a/o80;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/p80;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/p80;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/o80;->b:Lc/d/b/a/e/a/p80;

    iput-object p2, p0, Lc/d/b/a/e/a/o80;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/o80;->b:Lc/d/b/a/e/a/p80;

    iget-object v1, p0, Lc/d/b/a/e/a/o80;->c:Ljava/lang/Object;

    :try_start_0
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/p80;->a(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    const-string v2, "EventEmitter.notify"

    .line 2
    invoke-virtual {v1, v0, v2}, Lc/d/b/a/e/a/am;->d(Ljava/lang/Throwable;Ljava/lang/String;)V

    const-string v1, "Event emitter exception."

    invoke-static {v1, v0}, Lb/v/c;->O0(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
