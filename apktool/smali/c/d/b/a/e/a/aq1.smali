.class public abstract Lc/d/b/a/e/a/aq1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/aq1<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation

    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation
.end field

.field public c:I

.field public final d:Ljava/lang/CharSequence;

.field public e:I

.field public f:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/bq1;Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x2

    iput v0, p0, Lc/d/b/a/e/a/aq1;->c:I

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lc/d/b/a/e/a/aq1;->e:I

    .line 3
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const p1, 0x7fffffff

    .line 4
    iput p1, p0, Lc/d/b/a/e/a/aq1;->f:I

    iput-object p2, p0, Lc/d/b/a/e/a/aq1;->d:Ljava/lang/CharSequence;

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 11

    .line 1
    iget v0, p0, Lc/d/b/a/e/a/aq1;->c:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_d

    add-int/lit8 v2, v0, -0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_c

    const/4 v0, 0x1

    if-eqz v2, :cond_b

    const/4 v4, 0x2

    const/4 v5, 0x0

    if-eq v2, v4, :cond_a

    iput v1, p0, Lc/d/b/a/e/a/aq1;->c:I

    .line 2
    iget v1, p0, Lc/d/b/a/e/a/aq1;->e:I

    :cond_0
    :goto_0
    iget v2, p0, Lc/d/b/a/e/a/aq1;->e:I

    const/4 v4, 0x3

    const/4 v6, -0x1

    if-eq v2, v6, :cond_9

    move-object v7, p0

    check-cast v7, Lc/d/b/a/e/a/xp1;

    .line 3
    iget-object v8, v7, Lc/d/b/a/e/a/xp1;->g:Lc/d/b/a/e/a/yp1;

    iget-object v8, v8, Lc/d/b/a/e/a/yp1;->a:Lc/d/b/a/e/a/qp1;

    iget-object v7, v7, Lc/d/b/a/e/a/aq1;->d:Ljava/lang/CharSequence;

    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v9

    const-string v10, "index"

    invoke-static {v2, v9, v10}, Lc/d/b/a/e/a/wh1;->k1(IILjava/lang/String;)I

    :goto_1
    if-ge v2, v9, :cond_1

    invoke-interface {v7, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v10

    invoke-virtual {v8, v10}, Lc/d/b/a/e/a/qp1;->a(C)Z

    move-result v10

    if-nez v10, :cond_2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    move v2, v6

    :cond_2
    if-ne v2, v6, :cond_3

    .line 4
    iget-object v2, p0, Lc/d/b/a/e/a/aq1;->d:Ljava/lang/CharSequence;

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v2

    iput v6, p0, Lc/d/b/a/e/a/aq1;->e:I

    move v7, v6

    goto :goto_2

    :cond_3
    add-int/lit8 v7, v2, 0x1

    iput v7, p0, Lc/d/b/a/e/a/aq1;->e:I

    :goto_2
    if-ne v7, v1, :cond_4

    add-int/lit8 v7, v7, 0x1

    iput v7, p0, Lc/d/b/a/e/a/aq1;->e:I

    iget-object v2, p0, Lc/d/b/a/e/a/aq1;->d:Ljava/lang/CharSequence;

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-le v7, v2, :cond_0

    iput v6, p0, Lc/d/b/a/e/a/aq1;->e:I

    goto :goto_0

    :cond_4
    if-ge v1, v2, :cond_5

    iget-object v3, p0, Lc/d/b/a/e/a/aq1;->d:Ljava/lang/CharSequence;

    invoke-interface {v3, v1}, Ljava/lang/CharSequence;->charAt(I)C

    :cond_5
    if-ge v1, v2, :cond_6

    iget-object v3, p0, Lc/d/b/a/e/a/aq1;->d:Ljava/lang/CharSequence;

    add-int/lit8 v7, v2, -0x1

    invoke-interface {v3, v7}, Ljava/lang/CharSequence;->charAt(I)C

    :cond_6
    iget v3, p0, Lc/d/b/a/e/a/aq1;->f:I

    if-ne v3, v0, :cond_7

    iget-object v2, p0, Lc/d/b/a/e/a/aq1;->d:Ljava/lang/CharSequence;

    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    move-result v2

    iput v6, p0, Lc/d/b/a/e/a/aq1;->e:I

    if-le v2, v1, :cond_8

    iget-object v3, p0, Lc/d/b/a/e/a/aq1;->d:Ljava/lang/CharSequence;

    add-int/lit8 v6, v2, -0x1

    invoke-interface {v3, v6}, Ljava/lang/CharSequence;->charAt(I)C

    goto :goto_3

    :cond_7
    add-int/2addr v3, v6

    iput v3, p0, Lc/d/b/a/e/a/aq1;->f:I

    :cond_8
    :goto_3
    iget-object v3, p0, Lc/d/b/a/e/a/aq1;->d:Ljava/lang/CharSequence;

    invoke-interface {v3, v1, v2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_4

    .line 5
    :cond_9
    iput v4, p0, Lc/d/b/a/e/a/aq1;->c:I

    .line 6
    :goto_4
    iput-object v3, p0, Lc/d/b/a/e/a/aq1;->b:Ljava/lang/Object;

    iget v1, p0, Lc/d/b/a/e/a/aq1;->c:I

    if-eq v1, v4, :cond_a

    iput v0, p0, Lc/d/b/a/e/a/aq1;->c:I

    goto :goto_5

    :cond_a
    move v0, v5

    :cond_b
    :goto_5
    return v0

    :cond_c
    throw v3

    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lc/d/b/a/e/a/aq1;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    iput v0, p0, Lc/d/b/a/e/a/aq1;->c:I

    iget-object v0, p0, Lc/d/b/a/e/a/aq1;->b:Ljava/lang/Object;

    const/4 v1, 0x0

    iput-object v1, p0, Lc/d/b/a/e/a/aq1;->b:Ljava/lang/Object;

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final remove()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method
