.class public final Lc/d/b/a/e/a/nt1;
.super Lc/d/b/a/e/a/bt1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bt1<",
        "Lc/d/b/a/e/a/ct1;",
        ">;"
    }
.end annotation


# instance fields
.field public final e:Lc/d/b/a/e/a/hs1;

.field public final synthetic f:Lc/d/b/a/e/a/pt1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pt1;Lc/d/b/a/e/a/hs1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/nt1;->f:Lc/d/b/a/e/a/pt1;

    invoke-direct {p0}, Lc/d/b/a/e/a/bt1;-><init>()V

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p2, p0, Lc/d/b/a/e/a/nt1;->e:Lc/d/b/a/e/a/hs1;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/nt1;->e:Lc/d/b/a/e/a/hs1;

    invoke-interface {v0}, Lc/d/b/a/e/a/hs1;->zza()Lc/d/b/a/e/a/ct1;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/nt1;->e:Lc/d/b/a/e/a/hs1;

    const-string v2, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s"

    invoke-static {v0, v2, v1}, Lc/d/b/a/e/a/wh1;->O0(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/nt1;->e:Lc/d/b/a/e/a/hs1;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/nt1;->f:Lc/d/b/a/e/a/pt1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ur1;->isDone()Z

    move-result v0

    return v0
.end method

.method public final bridge synthetic d(Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 0

    check-cast p1, Lc/d/b/a/e/a/ct1;

    if-nez p2, :cond_0

    iget-object p2, p0, Lc/d/b/a/e/a/nt1;->f:Lc/d/b/a/e/a/pt1;

    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/ur1;->m(Lc/d/b/a/e/a/ct1;)Z

    return-void

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/nt1;->f:Lc/d/b/a/e/a/pt1;

    invoke-virtual {p1, p2}, Lc/d/b/a/e/a/ur1;->l(Ljava/lang/Throwable;)Z

    return-void
.end method
