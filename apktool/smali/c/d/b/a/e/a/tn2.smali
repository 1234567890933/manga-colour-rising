.class public final Lc/d/b/a/e/a/tn2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/b$b;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/dn;

.field public final synthetic b:Lc/d/b/a/e/a/un2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/un2;Lc/d/b/a/e/a/dn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/tn2;->b:Lc/d/b/a/e/a/un2;

    iput-object p2, p0, Lc/d/b/a/e/a/tn2;->a:Lc/d/b/a/e/a/dn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Lc/d/b/a/b/b;)V
    .locals 3

    iget-object p1, p0, Lc/d/b/a/e/a/tn2;->b:Lc/d/b/a/e/a/un2;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/un2;->d:Ljava/lang/Object;

    .line 2
    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/tn2;->a:Lc/d/b/a/e/a/dn;

    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Connection failed."

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
