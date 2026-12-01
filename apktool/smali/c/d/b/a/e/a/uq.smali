.class public final Lc/d/b/a/e/a/uq;
.super Lc/d/b/a/e/a/qq;
.source ""


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/so;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/qq;-><init>(Lc/d/b/a/e/a/so;)V

    return-void
.end method


# virtual methods
.method public final i(Ljava/lang/String;)Z
    .locals 3

    invoke-static {p1}, Lc/d/b/a/e/a/im;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/qq;->d:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/so;

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    invoke-interface {v1, v0, p0}, Lc/d/b/a/e/a/so;->u(Ljava/lang/String;Lc/d/b/a/e/a/qq;)V

    :cond_0
    const-string v1, "VideoStreamNoopCache is doing nothing."

    invoke-static {v1}, Lb/v/c;->t1(Ljava/lang/String;)V

    const-string v1, "noop"

    const-string v2, "Noop cache is a noop."

    invoke-virtual {p0, p1, v0, v1, v2}, Lc/d/b/a/e/a/qq;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method public final o()V
    .locals 0

    return-void
.end method
