.class public final Lc/d/b/a/e/a/o62;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Lc/d/b/a/e/a/t32;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Lc/d/b/a/e/a/q62;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lc/d/b/a/e/a/t32;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/x32;Lc/d/b/a/e/a/m62;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    instance-of p2, p1, Lc/d/b/a/e/a/q62;

    if-eqz p2, :cond_1

    check-cast p1, Lc/d/b/a/e/a/q62;

    new-instance p2, Ljava/util/ArrayDeque;

    .line 1
    iget v0, p1, Lc/d/b/a/e/a/q62;->i:I

    .line 2
    invoke-direct {p2, v0}, Ljava/util/ArrayDeque;-><init>(I)V

    iput-object p2, p0, Lc/d/b/a/e/a/o62;->b:Ljava/util/ArrayDeque;

    invoke-virtual {p2, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/q62;->f:Lc/d/b/a/e/a/x32;

    .line 4
    :goto_0
    instance-of p2, p1, Lc/d/b/a/e/a/q62;

    if-eqz p2, :cond_0

    check-cast p1, Lc/d/b/a/e/a/q62;

    iget-object p2, p0, Lc/d/b/a/e/a/o62;->b:Ljava/util/ArrayDeque;

    invoke-virtual {p2, p1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 5
    iget-object p1, p1, Lc/d/b/a/e/a/q62;->f:Lc/d/b/a/e/a/x32;

    goto :goto_0

    .line 6
    :cond_0
    check-cast p1, Lc/d/b/a/e/a/t32;

    .line 7
    :goto_1
    iput-object p1, p0, Lc/d/b/a/e/a/o62;->c:Lc/d/b/a/e/a/t32;

    return-void

    :cond_1
    const/4 p2, 0x0

    iput-object p2, p0, Lc/d/b/a/e/a/o62;->b:Ljava/util/ArrayDeque;

    check-cast p1, Lc/d/b/a/e/a/t32;

    goto :goto_1
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/t32;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/o62;->c:Lc/d/b/a/e/a/t32;

    if-eqz v0, :cond_5

    :cond_0
    iget-object v1, p0, Lc/d/b/a/e/a/o62;->b:Ljava/util/ArrayDeque;

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_2

    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/o62;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/q62;

    .line 1
    iget-object v1, v1, Lc/d/b/a/e/a/q62;->g:Lc/d/b/a/e/a/x32;

    .line 2
    :goto_0
    instance-of v2, v1, Lc/d/b/a/e/a/q62;

    if-eqz v2, :cond_2

    check-cast v1, Lc/d/b/a/e/a/q62;

    iget-object v2, p0, Lc/d/b/a/e/a/o62;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v2, v1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/q62;->f:Lc/d/b/a/e/a/x32;

    goto :goto_0

    .line 4
    :cond_2
    move-object v2, v1

    check-cast v2, Lc/d/b/a/e/a/t32;

    .line 5
    invoke-virtual {v2}, Lc/d/b/a/e/a/x32;->m()I

    move-result v1

    if-nez v1, :cond_3

    const/4 v1, 0x1

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_0

    .line 6
    :cond_4
    :goto_2
    iput-object v2, p0, Lc/d/b/a/e/a/o62;->c:Lc/d/b/a/e/a/t32;

    return-object v0

    :cond_5
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final hasNext()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/o62;->c:Lc/d/b/a/e/a/t32;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final bridge synthetic next()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/o62;->a()Lc/d/b/a/e/a/t32;

    move-result-object v0

    return-object v0
.end method

.method public final remove()V
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method
