.class public final Lc/d/b/a/e/a/m62;
.super Lc/d/b/a/e/a/p32;
.source ""


# instance fields
.field public final b:Lc/d/b/a/e/a/o62;

.field public c:Lc/d/b/a/e/a/p32;

.field public final synthetic d:Lc/d/b/a/e/a/q62;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/q62;)V
    .locals 2

    iput-object p1, p0, Lc/d/b/a/e/a/m62;->d:Lc/d/b/a/e/a/q62;

    invoke-direct {p0}, Lc/d/b/a/e/a/p32;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/o62;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lc/d/b/a/e/a/o62;-><init>(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/m62;)V

    iput-object v0, p0, Lc/d/b/a/e/a/m62;->b:Lc/d/b/a/e/a/o62;

    invoke-virtual {p0}, Lc/d/b/a/e/a/m62;->b()Lc/d/b/a/e/a/p32;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/m62;->c:Lc/d/b/a/e/a/p32;

    return-void
.end method


# virtual methods
.method public final a()B
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m62;->c:Lc/d/b/a/e/a/p32;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/e/a/p32;->a()B

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/m62;->c:Lc/d/b/a/e/a/p32;

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/m62;->b()Lc/d/b/a/e/a/p32;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/m62;->c:Lc/d/b/a/e/a/p32;

    :cond_0
    return v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final b()Lc/d/b/a/e/a/p32;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m62;->b:Lc/d/b/a/e/a/o62;

    invoke-virtual {v0}, Lc/d/b/a/e/a/o62;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/m62;->b:Lc/d/b/a/e/a/o62;

    invoke-virtual {v0}, Lc/d/b/a/e/a/o62;->a()Lc/d/b/a/e/a/t32;

    move-result-object v0

    .line 1
    new-instance v1, Lc/d/b/a/e/a/o32;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/o32;-><init>(Lc/d/b/a/e/a/x32;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final hasNext()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/m62;->c:Lc/d/b/a/e/a/p32;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
