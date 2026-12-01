.class public final Lc/d/b/a/e/a/jq1;
.super Lc/d/b/a/e/a/kq1;
.source ""


# instance fields
.field public final transient d:I

.field public final transient e:I

.field public final synthetic f:Lc/d/b/a/e/a/kq1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/kq1;II)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/jq1;->f:Lc/d/b/a/e/a/kq1;

    invoke-direct {p0}, Lc/d/b/a/e/a/kq1;-><init>()V

    iput p2, p0, Lc/d/b/a/e/a/jq1;->d:I

    iput p3, p0, Lc/d/b/a/e/a/jq1;->e:I

    return-void
.end method


# virtual methods
.method public final g()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/jq1;->f:Lc/d/b/a/e/a/kq1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/hq1;->g()[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/jq1;->e:I

    const-string v1, "index"

    invoke-static {p1, v0, v1}, Lc/d/b/a/e/a/wh1;->Y0(IILjava/lang/String;)I

    iget-object v0, p0, Lc/d/b/a/e/a/jq1;->f:Lc/d/b/a/e/a/kq1;

    iget v1, p0, Lc/d/b/a/e/a/jq1;->d:I

    add-int/2addr p1, v1

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final j()I
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/jq1;->f:Lc/d/b/a/e/a/kq1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/hq1;->j()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/jq1;->d:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final k()I
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/jq1;->f:Lc/d/b/a/e/a/kq1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/hq1;->j()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/jq1;->d:I

    add-int/2addr v0, v1

    iget v1, p0, Lc/d/b/a/e/a/jq1;->e:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final o()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final r(II)Lc/d/b/a/e/a/kq1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lc/d/b/a/e/a/kq1;"
        }
    .end annotation

    iget v0, p0, Lc/d/b/a/e/a/jq1;->e:I

    invoke-static {p1, p2, v0}, Lc/d/b/a/e/a/wh1;->w1(III)V

    iget-object v0, p0, Lc/d/b/a/e/a/jq1;->f:Lc/d/b/a/e/a/kq1;

    iget v1, p0, Lc/d/b/a/e/a/jq1;->d:I

    add-int/2addr p1, v1

    add-int/2addr p2, v1

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/e/a/kq1;->r(II)Lc/d/b/a/e/a/kq1;

    move-result-object p1

    return-object p1
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/jq1;->e:I

    return v0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    invoke-virtual {p0, p1, p2}, Lc/d/b/a/e/a/jq1;->r(II)Lc/d/b/a/e/a/kq1;

    move-result-object p1

    return-object p1
.end method
