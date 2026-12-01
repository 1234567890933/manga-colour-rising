.class public final Lc/d/b/a/e/a/w21;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/c31<",
        "Lc/d/b/a/e/a/x00;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/x21;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/x21;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/w21;->a:Lc/d/b/a/e/a/x21;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/w21;->a:Lc/d/b/a/e/a/x21;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/w21;->a:Lc/d/b/a/e/a/x21;

    move-object v2, p1

    check-cast v2, Lc/d/b/a/e/a/x00;

    .line 1
    iget-object v2, v2, Lc/d/b/a/e/a/x00;->f:Lc/d/b/a/e/a/k40;

    .line 2
    iput-object v2, v1, Lc/d/b/a/e/a/x21;->c:Lc/d/b/a/e/a/x0;

    .line 3
    check-cast p1, Lc/d/b/a/e/a/x00;

    invoke-virtual {p1}, Lc/d/b/a/e/a/x00;->a()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final zza()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/w21;->a:Lc/d/b/a/e/a/x21;

    monitor-enter v0

    :try_start_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
