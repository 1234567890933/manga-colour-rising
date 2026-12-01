.class public final Lc/d/b/a/e/a/k60;
.super Lc/d/b/a/e/a/q80;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/j7;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/q80<",
        "Lc/d/b/a/e/a/ln1;",
        ">;",
        "Lc/d/b/a/e/a/j7;"
    }
.end annotation


# instance fields
.field public final c:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/ln1;",
            ">;>;)V"
        }
    .end annotation

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/q80;-><init>(Ljava/util/Set;)V

    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/k60;->c:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/k60;->c:Landroid/os/Bundle;

    invoke-virtual {p1, p2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    sget-object p1, Lc/d/b/a/e/a/j60;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
