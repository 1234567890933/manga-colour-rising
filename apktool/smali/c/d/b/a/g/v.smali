.class public final Lc/d/b/a/g/v;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/g/t;

.field public final synthetic c:Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Lc/d/b/a/g/t;Ljava/util/concurrent/Callable;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/g/v;->b:Lc/d/b/a/g/t;

    iput-object p2, p0, Lc/d/b/a/g/v;->c:Ljava/util/concurrent/Callable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/g/v;->b:Lc/d/b/a/g/t;

    iget-object v1, p0, Lc/d/b/a/g/v;->c:Ljava/util/concurrent/Callable;

    invoke-interface {v1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/g/t;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    iget-object v1, p0, Lc/d/b/a/g/v;->b:Lc/d/b/a/g/t;

    invoke-virtual {v1, v0}, Lc/d/b/a/g/t;->d(Ljava/lang/Exception;)V

    return-void
.end method
