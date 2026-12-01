.class public final Lc/d/b/a/e/a/cb;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hn;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hn<",
        "Lc/d/b/a/e/a/ha;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/mb;

.field public final synthetic b:Lc/d/b/a/e/a/nb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/cb;->b:Lc/d/b/a/e/a/nb;

    iput-object p2, p0, Lc/d/b/a/e/a/cb;->a:Lc/d/b/a/e/a/mb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/ha;

    iget-object p1, p0, Lc/d/b/a/e/a/cb;->b:Lc/d/b/a/e/a/nb;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/nb;->a:Ljava/lang/Object;

    .line 2
    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/cb;->b:Lc/d/b/a/e/a/nb;

    const/4 v1, 0x0

    .line 3
    iput v1, v0, Lc/d/b/a/e/a/nb;->g:I

    .line 4
    iget-object v0, v0, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Lc/d/b/a/e/a/cb;->a:Lc/d/b/a/e/a/mb;

    if-eq v1, v0, :cond_0

    const-string v0, "New JS engine is loaded, marking previous one as destroyable."

    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/cb;->b:Lc/d/b/a/e/a/nb;

    .line 6
    iget-object v0, v0, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    .line 7
    invoke-virtual {v0}, Lc/d/b/a/e/a/mb;->f()V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/cb;->b:Lc/d/b/a/e/a/nb;

    iget-object v1, p0, Lc/d/b/a/e/a/cb;->a:Lc/d/b/a/e/a/mb;

    .line 8
    iput-object v1, v0, Lc/d/b/a/e/a/nb;->f:Lc/d/b/a/e/a/mb;

    .line 9
    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
