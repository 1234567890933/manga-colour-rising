.class public final Lc/d/b/a/e/a/ot1;
.super Lc/d/b/a/e/a/bt1;
.source ""


# instance fields
.field public final e:Ljava/util/concurrent/Callable;

.field public final synthetic f:Lc/d/b/a/e/a/pt1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pt1;Ljava/util/concurrent/Callable;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ot1;->f:Lc/d/b/a/e/a/pt1;

    invoke-direct {p0}, Lc/d/b/a/e/a/bt1;-><init>()V

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p2, p0, Lc/d/b/a/e/a/ot1;->e:Ljava/util/concurrent/Callable;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ot1;->e:Ljava/util/concurrent/Callable;

    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ot1;->e:Ljava/util/concurrent/Callable;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ot1;->f:Lc/d/b/a/e/a/pt1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v0

    return v0
.end method

.method public final d(Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 0

    if-nez p2, :cond_0

    iget-object p2, p0, Lc/d/b/a/e/a/ot1;->f:Lc/d/b/a/e/a/pt1;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/ur1;->k(Ljava/lang/Object;)Z

    return-void

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/ot1;->f:Lc/d/b/a/e/a/pt1;

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ur1;->l(Ljava/lang/Throwable;)Z

    return-void
.end method
