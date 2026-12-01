.class public final Lc/d/b/a/e/d/a1$a;
.super Lc/d/b/a/e/d/u4$b;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/f6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/a1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/d/u4$b<",
        "Lc/d/b/a/e/d/a1;",
        "Lc/d/b/a/e/d/a1$a;",
        ">;",
        "Lc/d/b/a/e/d/f6;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Lc/d/b/a/e/d/a1;->K()Lc/d/b/a/e/d/a1;

    move-result-object v0

    invoke-direct {p0, v0}, Lc/d/b/a/e/d/u4$b;-><init>(Lc/d/b/a/e/d/u4;)V

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/d/k1;)V
    .locals 0

    .line 1
    invoke-static {}, Lc/d/b/a/e/d/a1;->K()Lc/d/b/a/e/d/a1;

    move-result-object p1

    invoke-direct {p0, p1}, Lc/d/b/a/e/d/u4$b;-><init>(Lc/d/b/a/e/d/u4;)V

    return-void
.end method


# virtual methods
.method public final k(ILc/d/b/a/e/d/c1;)Lc/d/b/a/e/d/a1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/a1;->v(Lc/d/b/a/e/d/a1;ILc/d/b/a/e/d/c1;)V

    return-object p0
.end method

.method public final l(J)Lc/d/b/a/e/d/a1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/a1;->w(Lc/d/b/a/e/d/a1;J)V

    return-object p0
.end method

.method public final m(Lc/d/b/a/e/d/c1$a;)Lc/d/b/a/e/d/a1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-virtual {p1}, Lc/d/b/a/e/d/u4$b;->j()Lc/d/b/a/e/d/e6;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/u4;

    check-cast p1, Lc/d/b/a/e/d/c1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/a1;->x(Lc/d/b/a/e/d/a1;Lc/d/b/a/e/d/c1;)V

    return-object p0
.end method

.method public final n(Ljava/lang/String;)Lc/d/b/a/e/d/a1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/a1;->z(Lc/d/b/a/e/d/a1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final o(I)Lc/d/b/a/e/d/c1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/d/a1;->r(I)Lc/d/b/a/e/d/c1;

    move-result-object p1

    return-object p1
.end method

.method public final p()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/d/c1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/a1;->s()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final q()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/a1;->A()I

    move-result v0

    return v0
.end method

.method public final r(I)Lc/d/b/a/e/d/a1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/a1;->u(Lc/d/b/a/e/d/a1;I)V

    return-object p0
.end method

.method public final s()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/a1;->C()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final t()J
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/a1;->E()J

    move-result-wide v0

    return-wide v0
.end method

.method public final u()J
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/a1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/a1;->G()J

    move-result-wide v0

    return-wide v0
.end method
