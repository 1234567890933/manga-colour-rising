.class public final synthetic Lc/d/b/a/e/a/dk0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# instance fields
.field public final a:Lc/d/b/a/e/a/gk0;

.field public final b:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/gk0;Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/dk0;->a:Lc/d/b/a/e/a/gk0;

    iput-object p2, p0, Lc/d/b/a/e/a/dk0;->b:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 3

    iget-object p2, p0, Lc/d/b/a/e/a/dk0;->a:Lc/d/b/a/e/a/gk0;

    iget-object v0, p0, Lc/d/b/a/e/a/dk0;->b:Lc/d/b/a/e/a/ir;

    check-cast p1, Lc/d/b/a/e/a/ir;

    .line 1
    iget-object p1, p2, Lc/d/b/a/e/a/gk0;->h:Lc/d/b/a/e/a/kx;

    .line 2
    monitor-enter p1

    :try_start_0
    iget-object p2, p1, Lc/d/b/a/e/a/kx;->d:Ljava/util/Set;

    invoke-interface {p2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-object p2, p1, Lc/d/b/a/e/a/kx;->b:Lc/d/b/a/e/a/fx;

    .line 3
    iget-object v1, p2, Lc/d/b/a/e/a/fx;->e:Lc/d/b/a/e/a/f8;

    const-string v2, "/updateActiveView"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    iget-object p2, p2, Lc/d/b/a/e/a/fx;->f:Lc/d/b/a/e/a/f8;

    const-string v1, "/untrackActiveViewUnit"

    invoke-interface {v0, v1, p2}, Lc/d/b/a/e/a/ir;->G(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1

    throw p2
.end method
