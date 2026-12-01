.class public final Lc/d/b/a/e/a/vq1;
.super Lc/d/b/a/e/a/oq1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/oq1<",
        "TK;>;"
    }
.end annotation


# instance fields
.field public final transient e:Lc/d/b/a/e/a/mq1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/mq1<",
            "TK;*>;"
        }
    .end annotation
.end field

.field public final transient f:Lc/d/b/a/e/a/kq1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/kq1<",
            "TK;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mq1;Lc/d/b/a/e/a/kq1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/mq1<",
            "TK;*>;",
            "Lc/d/b/a/e/a/kq1<",
            "TK;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/a/oq1;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vq1;->e:Lc/d/b/a/e/a/mq1;

    iput-object p2, p0, Lc/d/b/a/e/a/vq1;->f:Lc/d/b/a/e/a/kq1;

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param

    iget-object v0, p0, Lc/d/b/a/e/a/vq1;->e:Lc/d/b/a/e/a/mq1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/mq1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final d()Lc/d/b/a/e/a/cr1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/cr1<",
            "TK;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/vq1;->f:Lc/d/b/a/e/a/kq1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/kq1;->u(I)Lc/d/b/a/e/a/fq1;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic iterator()Ljava/util/Iterator;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/vq1;->f:Lc/d/b/a/e/a/kq1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/kq1;->u(I)Lc/d/b/a/e/a/fq1;

    move-result-object v0

    return-object v0
.end method

.method public final m()Lc/d/b/a/e/a/kq1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/kq1<",
            "TK;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/vq1;->f:Lc/d/b/a/e/a/kq1;

    return-object v0
.end method

.method public final p([Ljava/lang/Object;I)I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/vq1;->f:Lc/d/b/a/e/a/kq1;

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/kq1;->p([Ljava/lang/Object;I)I

    move-result p1

    return p1
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/vq1;->e:Lc/d/b/a/e/a/mq1;

    check-cast v0, Lc/d/b/a/e/a/yq1;

    .line 1
    iget v0, v0, Lc/d/b/a/e/a/yq1;->g:I

    return v0
.end method
