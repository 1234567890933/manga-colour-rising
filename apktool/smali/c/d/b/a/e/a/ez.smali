.class public final synthetic Lc/d/b/a/e/a/ez;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/v70;


# instance fields
.field public final b:Lc/d/b/a/e/a/e70;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/e70;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ez;->b:Lc/d/b/a/e/a/e70;

    return-void
.end method


# virtual methods
.method public final zza()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ez;->b:Lc/d/b/a/e/a/e70;

    .line 1
    monitor-enter v0

    const/4 v1, 0x0

    :try_start_0
    iput-boolean v1, v0, Lc/d/b/a/e/a/e70;->g:Z

    const-wide/16 v1, 0x0

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/e70;->N0(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
