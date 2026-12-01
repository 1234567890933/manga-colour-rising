.class public final Lc/d/b/a/e/a/t21;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/c31<",
        "Lc/d/b/a/e/a/hb0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/u21;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/u21;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/t21;->a:Lc/d/b/a/e/a/u21;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic b(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/hb0;

    iget-object v0, p0, Lc/d/b/a/e/a/t21;->a:Lc/d/b/a/e/a/u21;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/t21;->a:Lc/d/b/a/e/a/u21;

    .line 1
    iput-object p1, v1, Lc/d/b/a/e/a/u21;->h:Lc/d/b/a/e/a/hb0;

    .line 2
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
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/t21;->a:Lc/d/b/a/e/a/u21;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/t21;->a:Lc/d/b/a/e/a/u21;

    const/4 v2, 0x0

    .line 1
    iput-object v2, v1, Lc/d/b/a/e/a/u21;->h:Lc/d/b/a/e/a/hb0;

    .line 2
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
