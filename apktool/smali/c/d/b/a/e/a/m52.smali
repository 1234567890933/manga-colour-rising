.class public final Lc/d/b/a/e/a/m52;
.super Lc/d/b/a/e/a/i32;
.source ""

# interfaces
.implements Ljava/util/RandomAccess;
.implements Lc/d/b/a/e/a/n52;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/i32<",
        "Ljava/lang/String;",
        ">;",
        "Ljava/util/RandomAccess;",
        "Lc/d/b/a/e/a/n52;"
    }
.end annotation


# static fields
.field public static final d:Lc/d/b/a/e/a/m52;


# instance fields
.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/m52;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/m52;-><init>(I)V

    sput-object v0, Lc/d/b/a/e/a/m52;->d:Lc/d/b/a/e/a/m52;

    const/4 v1, 0x0

    .line 1
    iput-boolean v1, v0, Lc/d/b/a/e/a/i32;->b:Z

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/16 v0, 0xa

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/m52;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-direct {p0}, Lc/d/b/a/e/a/i32;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/i32;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    return-void
.end method

.method public static j(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    instance-of v0, p0, Ljava/lang/String;

    if-eqz v0, :cond_0

    check-cast p0, Ljava/lang/String;

    return-object p0

    :cond_0
    instance-of v0, p0, Lc/d/b/a/e/a/x32;

    if-eqz v0, :cond_2

    check-cast p0, Lc/d/b/a/e/a/x32;

    sget-object v0, Lc/d/b/a/e/a/h52;->a:Ljava/nio/charset/Charset;

    .line 1
    invoke-virtual {p0}, Lc/d/b/a/e/a/x32;->m()I

    move-result v1

    if-nez v1, :cond_1

    const-string p0, ""

    goto :goto_0

    :cond_1
    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/x32;->v(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p0

    :goto_0
    return-object p0

    .line 2
    :cond_2
    check-cast p0, [B

    .line 3
    sget-object v0, Lc/d/b/a/e/a/h52;->a:Ljava/nio/charset/Charset;

    new-instance v0, Ljava/lang/String;

    sget-object v1, Lc/d/b/a/e/a/h52;->a:Ljava/nio/charset/Charset;

    invoke-direct {v0, p0, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    return-object v0
.end method


# virtual methods
.method public final bridge synthetic add(ILjava/lang/Object;)V
    .locals 1

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget p1, p0, Ljava/util/AbstractList;->modCount:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    return-void
.end method

.method public final addAll(ILjava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    instance-of v0, p2, Lc/d/b/a/e/a/n52;

    if-eqz v0, :cond_0

    check-cast p2, Lc/d/b/a/e/a/n52;

    invoke-interface {p2}, Lc/d/b/a/e/a/n52;->f()Ljava/util/List;

    move-result-object p2

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    move-result p1

    iget p2, p0, Ljava/util/AbstractList;->modCount:I

    add-int/lit8 p2, p2, 0x1

    iput p2, p0, Ljava/util/AbstractList;->modCount:I

    return p1
.end method

.method public final addAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/m52;->size()I

    move-result v0

    invoke-virtual {p0, v0, p1}, Lc/d/b/a/e/a/m52;->addAll(ILjava/util/Collection;)Z

    move-result p1

    return p1
.end method

.method public final clear()V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ljava/util/AbstractList;->modCount:I

    return-void
.end method

.method public final e(Lc/d/b/a/e/a/x32;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget p1, p0, Ljava/util/AbstractList;->modCount:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    return-void
.end method

.method public final e0(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final g(I)Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/String;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/String;

    return-object v0

    :cond_0
    instance-of v1, v0, Lc/d/b/a/e/a/x32;

    if-eqz v1, :cond_3

    check-cast v0, Lc/d/b/a/e/a/x32;

    sget-object v1, Lc/d/b/a/e/a/h52;->a:Ljava/nio/charset/Charset;

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/e/a/x32;->m()I

    move-result v2

    if-nez v2, :cond_1

    const-string v1, ""

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/x32;->v(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v1

    .line 2
    :goto_0
    invoke-virtual {v0}, Lc/d/b/a/e/a/x32;->w()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0, p1, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-object v1

    :cond_3
    check-cast v0, [B

    .line 3
    sget-object v1, Lc/d/b/a/e/a/h52;->a:Ljava/nio/charset/Charset;

    new-instance v1, Ljava/lang/String;

    sget-object v2, Lc/d/b/a/e/a/h52;->a:Ljava/nio/charset/Charset;

    invoke-direct {v1, v0, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 4
    sget-object v2, Lc/d/b/a/e/a/v72;->a:Lc/d/b/a/e/a/r72;

    array-length v3, v0

    const/4 v4, 0x0

    .line 5
    invoke-virtual {v2, v4, v0, v4, v3}, Lc/d/b/a/e/a/r72;->a(I[BII)I

    move-result v0

    if-nez v0, :cond_4

    const/4 v4, 0x1

    :cond_4
    if-eqz v4, :cond_5

    .line 6
    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0, p1, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_5
    return-object v1
.end method

.method public final bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/m52;->g(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic h(I)Lc/d/b/a/e/a/f52;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/m52;->size()I

    move-result v0

    if-lt p1, v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(I)V

    iget-object p1, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    new-instance p1, Lc/d/b/a/e/a/m52;

    invoke-direct {p1, v0}, Lc/d/b/a/e/a/m52;-><init>(Ljava/util/ArrayList;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public final i()Lc/d/b/a/e/a/n52;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lc/d/b/a/e/a/i32;->b:Z

    if-eqz v0, :cond_0

    .line 2
    new-instance v0, Lc/d/b/a/e/a/k72;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/k72;-><init>(Lc/d/b/a/e/a/n52;)V

    return-object v0

    :cond_0
    return-object p0
.end method

.method public final bridge synthetic remove(I)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object p1

    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Ljava/util/AbstractList;->modCount:I

    invoke-static {p1}, Lc/d/b/a/e/a/m52;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p0}, Lc/d/b/a/e/a/i32;->d()V

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/m52;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/m52;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method
