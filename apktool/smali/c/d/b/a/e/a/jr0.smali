.class public abstract Lc/d/b/a/e/a/jr0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/b$a;
.implements Lc/d/b/a/b/i/b$b;


# instance fields
.field public final a:Lc/d/b/a/e/a/dn;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/dn<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Object;

.field public c:Z

.field public d:Z

.field public e:Lc/d/b/a/e/a/xh;

.field public f:Lc/d/b/a/e/a/lh;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/dn;

    invoke-direct {v0}, Lc/d/b/a/e/a/dn;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/jr0;->b:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/jr0;->c:Z

    iput-boolean v0, p0, Lc/d/b/a/e/a/jr0;->d:Z

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 0

    const-string p1, "Cannot connect to remote service, fallback to local instance."

    invoke-static {p1}, Lb/v/c;->h1(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lc/d/b/a/b/b;)V
    .locals 2

    const-string p1, "Disconnected from remote ad request service."

    invoke-static {p1}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/jr0;->a:Lc/d/b/a/e/a/dn;

    new-instance v0, Lc/d/b/a/e/a/xr0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/xr0;-><init>(I)V

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    return-void
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/jr0;->b:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, p0, Lc/d/b/a/e/a/jr0;->d:Z

    iget-object v1, p0, Lc/d/b/a/e/a/jr0;->f:Lc/d/b/a/e/a/lh;

    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->i()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lc/d/b/a/e/a/jr0;->f:Lc/d/b/a/e/a/lh;

    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->j()Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/jr0;->f:Lc/d/b/a/e/a/lh;

    invoke-virtual {v1}, Lc/d/b/a/b/i/b;->c()V

    :cond_1
    invoke-static {}, Landroid/os/Binder;->flushPendingCommands()V

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
