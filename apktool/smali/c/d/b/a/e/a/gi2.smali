.class public final Lc/d/b/a/e/a/gi2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/di2;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lc/d/b/a/e/a/ii2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ii2;I)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/gi2;->c:Lc/d/b/a/e/a/ii2;

    iput p2, p0, Lc/d/b/a/e/a/gi2;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final f(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V
    .locals 5

    iget-object p2, p0, Lc/d/b/a/e/a/gi2;->c:Lc/d/b/a/e/a/ii2;

    iget v0, p0, Lc/d/b/a/e/a/gi2;->b:I

    .line 1
    iget-object v1, p2, Lc/d/b/a/e/a/ii2;->h:Lc/d/b/a/e/a/hi2;

    const/4 v2, 0x0

    if-nez v1, :cond_3

    const/4 v1, 0x0

    :goto_0
    if-gtz v1, :cond_0

    iget-object v3, p2, Lc/d/b/a/e/a/ii2;->d:Lc/d/b/a/e/a/wd2;

    invoke-virtual {p1, v1, v3}, Lc/d/b/a/e/a/xd2;->g(ILc/d/b/a/e/a/wd2;)Lc/d/b/a/e/a/wd2;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    iget v1, p2, Lc/d/b/a/e/a/ii2;->g:I

    const/4 v3, -0x1

    const/4 v4, 0x1

    if-ne v1, v3, :cond_1

    iput v4, p2, Lc/d/b/a/e/a/ii2;->g:I

    goto :goto_1

    :cond_1
    if-eq v1, v4, :cond_2

    new-instance v1, Lc/d/b/a/e/a/hi2;

    invoke-direct {v1}, Lc/d/b/a/e/a/hi2;-><init>()V

    goto :goto_2

    :cond_2
    :goto_1
    move-object v1, v2

    :goto_2
    iput-object v1, p2, Lc/d/b/a/e/a/ii2;->h:Lc/d/b/a/e/a/hi2;

    :cond_3
    iget-object v1, p2, Lc/d/b/a/e/a/ii2;->h:Lc/d/b/a/e/a/hi2;

    if-eqz v1, :cond_4

    goto :goto_3

    :cond_4
    iget-object v1, p2, Lc/d/b/a/e/a/ii2;->c:Ljava/util/ArrayList;

    iget-object v3, p2, Lc/d/b/a/e/a/ii2;->b:[Lc/d/b/a/e/a/ei2;

    aget-object v3, v3, v0

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    if-nez v0, :cond_5

    iput-object p1, p2, Lc/d/b/a/e/a/ii2;->f:Lc/d/b/a/e/a/xd2;

    :cond_5
    iget-object p1, p2, Lc/d/b/a/e/a/ii2;->c:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, p2, Lc/d/b/a/e/a/ii2;->e:Lc/d/b/a/e/a/di2;

    iget-object p2, p2, Lc/d/b/a/e/a/ii2;->f:Lc/d/b/a/e/a/xd2;

    invoke-interface {p1, p2, v2}, Lc/d/b/a/e/a/di2;->f(Lc/d/b/a/e/a/xd2;Ljava/lang/Object;)V

    :cond_6
    :goto_3
    return-void
.end method
