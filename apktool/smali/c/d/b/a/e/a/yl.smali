.class public final Lc/d/b/a/e/a/yl;
.super Lc/d/b/a/a/v/b/z;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/am;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/am;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/yl;->b:Lc/d/b/a/e/a/am;

    invoke-direct {p0}, Lc/d/b/a/a/v/b/z;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/x2;

    iget-object v1, p0, Lc/d/b/a/e/a/yl;->b:Lc/d/b/a/e/a/am;

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    .line 2
    iget-object v1, v1, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    invoke-direct {v0, v2, v1}, Lc/d/b/a/e/a/x2;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iget-object v1, p0, Lc/d/b/a/e/a/yl;->b:Lc/d/b/a/e/a/am;

    .line 4
    iget-object v1, v1, Lc/d/b/a/e/a/am;->a:Ljava/lang/Object;

    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->l:Lc/d/b/a/e/a/a3;

    .line 7
    iget-object v2, p0, Lc/d/b/a/e/a/yl;->b:Lc/d/b/a/e/a/am;

    .line 8
    iget-object v2, v2, Lc/d/b/a/e/a/am;->g:Lc/d/b/a/e/a/z2;

    .line 9
    invoke-static {v2, v0}, Lc/d/b/a/e/a/a3;->a(Lc/d/b/a/e/a/z2;Lc/d/b/a/e/a/x2;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_1
    const-string v2, "Cannot config CSI reporter."

    invoke-static {v2, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
