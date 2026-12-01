.class public Lb/a0/y/u/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/c/a/a/a;

.field public final synthetic c:Landroidx/work/impl/workers/ConstraintTrackingWorker;


# direct methods
.method public constructor <init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Lc/d/c/a/a/a;)V
    .locals 0

    iput-object p1, p0, Lb/a0/y/u/a;->c:Landroidx/work/impl/workers/ConstraintTrackingWorker;

    iput-object p2, p0, Lb/a0/y/u/a;->b:Lc/d/c/a/a/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lb/a0/y/u/a;->c:Landroidx/work/impl/workers/ConstraintTrackingWorker;

    iget-object v0, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->h:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lb/a0/y/u/a;->c:Landroidx/work/impl/workers/ConstraintTrackingWorker;

    iget-boolean v1, v1, Landroidx/work/impl/workers/ConstraintTrackingWorker;->i:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lb/a0/y/u/a;->c:Landroidx/work/impl/workers/ConstraintTrackingWorker;

    invoke-virtual {v1}, Landroidx/work/impl/workers/ConstraintTrackingWorker;->b()V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lb/a0/y/u/a;->c:Landroidx/work/impl/workers/ConstraintTrackingWorker;

    iget-object v1, v1, Landroidx/work/impl/workers/ConstraintTrackingWorker;->j:Lb/a0/y/t/s/c;

    iget-object v2, p0, Lb/a0/y/u/a;->b:Lc/d/c/a/a/a;

    invoke-virtual {v1, v2}, Lb/a0/y/t/s/c;->m(Lc/d/c/a/a/a;)Z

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
