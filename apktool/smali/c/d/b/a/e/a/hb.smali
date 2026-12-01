.class public final Lc/d/b/a/e/a/hb;
.super Lc/d/b/a/e/a/kn;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/kn<",
        "Lc/d/b/a/e/a/ob;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:Ljava/lang/Object;

.field public final d:Lc/d/b/a/e/a/mb;

.field public e:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mb;)V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/a/kn;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/hb;->c:Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/e/a/hb;->d:Lc/d/b/a/e/a/mb;

    return-void
.end method


# virtual methods
.method public final d()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/hb;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lc/d/b/a/e/a/hb;->e:Z

    if-eqz v1, :cond_0

    monitor-exit v0

    return-void

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, p0, Lc/d/b/a/e/a/hb;->e:Z

    new-instance v1, Lc/d/b/a/e/a/eb;

    invoke-direct {v1}, Lc/d/b/a/e/a/eb;-><init>()V

    new-instance v2, Lc/d/b/a/e/a/gn;

    invoke-direct {v2}, Lc/d/b/a/e/a/gn;-><init>()V

    invoke-virtual {p0, v1, v2}, Lc/d/b/a/e/a/kn;->a(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V

    new-instance v1, Lc/d/b/a/e/a/fb;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/fb;-><init>(Lc/d/b/a/e/a/hb;)V

    new-instance v2, Lc/d/b/a/e/a/gb;

    invoke-direct {v2, p0}, Lc/d/b/a/e/a/gb;-><init>(Lc/d/b/a/e/a/hb;)V

    invoke-virtual {p0, v1, v2}, Lc/d/b/a/e/a/kn;->a(Lc/d/b/a/e/a/hn;Lc/d/b/a/e/a/fn;)V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
