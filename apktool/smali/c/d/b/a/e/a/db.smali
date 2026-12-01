.class public final Lc/d/b/a/e/a/db;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/fn;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/mb;

.field public final synthetic b:Lc/d/b/a/e/a/nb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/db;->b:Lc/d/b/a/e/a/nb;

    iput-object p2, p0, Lc/d/b/a/e/a/db;->a:Lc/d/b/a/e/a/mb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/db;->b:Lc/d/b/a/e/a/nb;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/nb;->a:Ljava/lang/Object;

    .line 2
    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/db;->b:Lc/d/b/a/e/a/nb;

    const/4 v2, 0x1

    .line 3
    iput v2, v1, Lc/d/b/a/e/a/nb;->g:I

    const-string v1, "Failed loading new engine. Marking new engine destroyable."

    .line 4
    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget-object v1, p0, Lc/d/b/a/e/a/db;->a:Lc/d/b/a/e/a/mb;

    invoke-virtual {v1}, Lc/d/b/a/e/a/mb;->f()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
