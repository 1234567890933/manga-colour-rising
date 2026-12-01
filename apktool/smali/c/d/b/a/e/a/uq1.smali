.class public final Lc/d/b/a/e/a/uq1;
.super Lc/d/b/a/e/a/oq1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/oq1<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field public final transient e:Lc/d/b/a/e/a/mq1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/mq1<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final transient f:[Ljava/lang/Object;

.field public final transient g:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mq1;[Ljava/lang/Object;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/mq1<",
            "TK;TV;>;[",
            "Ljava/lang/Object;",
            "II)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/oq1;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/uq1;->e:Lc/d/b/a/e/a/mq1;

    iput-object p2, p0, Lc/d/b/a/e/a/uq1;->f:[Ljava/lang/Object;

    iput p3, p0, Lc/d/b/a/e/a/uq1;->g:I

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Ljava/util/Map$Entry;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Ljava/util/Map$Entry;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v2, p0, Lc/d/b/a/e/a/uq1;->e:Lc/d/b/a/e/a/mq1;

    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/mq1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v1
.end method

.method public final d()Lc/d/b/a/e/a/cr1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/cr1<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/oq1;->m()Lc/d/b/a/e/a/kq1;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/kq1;->u(I)Lc/d/b/a/e/a/fq1;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic iterator()Ljava/util/Iterator;
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/oq1;->m()Lc/d/b/a/e/a/kq1;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/kq1;->u(I)Lc/d/b/a/e/a/fq1;

    move-result-object v0

    return-object v0
.end method

.method public final p([Ljava/lang/Object;I)I
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/oq1;->m()Lc/d/b/a/e/a/kq1;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/kq1;->p([Ljava/lang/Object;I)I

    move-result p1

    return p1
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/uq1;->g:I

    return v0
.end method

.method public final u()Lc/d/b/a/e/a/kq1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/kq1<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/tq1;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/tq1;-><init>(Lc/d/b/a/e/a/uq1;)V

    return-object v0
.end method
