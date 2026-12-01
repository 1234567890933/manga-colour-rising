.class public final Lc/d/b/a/e/a/je2;
.super Ljava/lang/Thread;
.source ""


# instance fields
.field public final synthetic b:Landroid/media/AudioTrack;

.field public final synthetic c:Lc/d/b/a/e/a/qe2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/qe2;Landroid/media/AudioTrack;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/je2;->c:Lc/d/b/a/e/a/qe2;

    iput-object p2, p0, Lc/d/b/a/e/a/je2;->b:Landroid/media/AudioTrack;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/je2;->b:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->flush()V

    iget-object v0, p0, Lc/d/b/a/e/a/je2;->b:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lc/d/b/a/e/a/je2;->c:Lc/d/b/a/e/a/qe2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/qe2;->e:Landroid/os/ConditionVariable;

    .line 2
    invoke-virtual {v0}, Landroid/os/ConditionVariable;->open()V

    return-void

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lc/d/b/a/e/a/je2;->c:Lc/d/b/a/e/a/qe2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/qe2;->e:Landroid/os/ConditionVariable;

    .line 4
    invoke-virtual {v1}, Landroid/os/ConditionVariable;->open()V

    throw v0
.end method
