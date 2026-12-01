.class public final Lc/d/b/a/e/d/e1$a;
.super Lc/d/b/a/e/d/u4$b;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/f6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/d/u4$b<",
        "Lc/d/b/a/e/d/e1;",
        "Lc/d/b/a/e/d/e1$a;",
        ">;",
        "Lc/d/b/a/e/d/f6;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Lc/d/b/a/e/d/e1;->u0()Lc/d/b/a/e/d/e1;

    move-result-object v0

    invoke-direct {p0, v0}, Lc/d/b/a/e/d/u4$b;-><init>(Lc/d/b/a/e/d/u4;)V

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/d/k1;)V
    .locals 0

    .line 1
    invoke-static {}, Lc/d/b/a/e/d/e1;->u0()Lc/d/b/a/e/d/e1;

    move-result-object p1

    invoke-direct {p0, p1}, Lc/d/b/a/e/d/u4$b;-><init>(Lc/d/b/a/e/d/u4;)V

    return-void
.end method


# virtual methods
.method public final A(J)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->A0(Lc/d/b/a/e/d/e1;J)V

    return-object p0
.end method

.method public final B(Ljava/lang/Iterable;)Lc/d/b/a/e/d/e1$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lc/d/b/a/e/d/y0;",
            ">;)",
            "Lc/d/b/a/e/d/e1$a;"
        }
    .end annotation

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->B0(Lc/d/b/a/e/d/e1;Ljava/lang/Iterable;)V

    return-object p0
.end method

.method public final C(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->C0(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final D(J)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->G0(Lc/d/b/a/e/d/e1;J)V

    return-object p0
.end method

.method public final E(Ljava/lang/Iterable;)Lc/d/b/a/e/d/e1$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/lang/Integer;",
            ">;)",
            "Lc/d/b/a/e/d/e1$a;"
        }
    .end annotation

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->H0(Lc/d/b/a/e/d/e1;Ljava/lang/Iterable;)V

    return-object p0
.end method

.method public final F(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->I0(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final G(I)Lc/d/b/a/e/d/i1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/d/e1;->f0(I)Lc/d/b/a/e/d/i1;

    move-result-object p1

    return-object p1
.end method

.method public final H()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/d/i1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/e1;->J0()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final I()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/e1;->O0()I

    move-result v0

    return v0
.end method

.method public final J(I)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->z0(Lc/d/b/a/e/d/e1;I)V

    return-object p0
.end method

.method public final K(J)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->M0(Lc/d/b/a/e/d/e1;J)V

    return-object p0
.end method

.method public final L(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->N0(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final M()J
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/e1;->g1()J

    move-result-wide v0

    return-wide v0
.end method

.method public final N(I)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->F0(Lc/d/b/a/e/d/e1;I)V

    return-object p0
.end method

.method public final O(J)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->R0(Lc/d/b/a/e/d/e1;J)V

    return-object p0
.end method

.method public final P(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->S0(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final Q()J
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/e1;->n1()J

    move-result-wide v0

    return-wide v0
.end method

.method public final R(I)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->L0(Lc/d/b/a/e/d/e1;I)V

    return-object p0
.end method

.method public final S(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->W0(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final T()Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0}, Lc/d/b/a/e/d/e1;->g0(Lc/d/b/a/e/d/e1;)V

    return-object p0
.end method

.method public final U(I)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->Q0(Lc/d/b/a/e/d/e1;I)V

    return-object p0
.end method

.method public final V(J)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->a1(Lc/d/b/a/e/d/e1;J)V

    return-object p0
.end method

.method public final W(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->b1(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final Y()Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0}, Lc/d/b/a/e/d/e1;->y0(Lc/d/b/a/e/d/e1;)V

    return-object p0
.end method

.method public final Z(J)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->d1(Lc/d/b/a/e/d/e1;J)V

    return-object p0
.end method

.method public final a0(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->e1(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final b0(J)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->i1(Lc/d/b/a/e/d/e1;J)V

    return-object p0
.end method

.method public final c0(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->j1(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final d0()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/e1;->F1()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final e0(J)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->k1(Lc/d/b/a/e/d/e1;J)V

    return-object p0
.end method

.method public final f0(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->l1(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final g0(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->p1(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final i0(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->q1(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final j0()Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0}, Lc/d/b/a/e/d/e1;->T0(Lc/d/b/a/e/d/e1;)V

    return-object p0
.end method

.method public final k()Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0}, Lc/d/b/a/e/d/e1;->D(Lc/d/b/a/e/d/e1;)V

    return-object p0
.end method

.method public final k0()Lc/d/b/a/e/d/e1$a;
    .locals 2

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    .line 1
    sget v1, Lc/d/b/a/e/d/e1;->b:I

    .line 2
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    throw v0
.end method

.method public final l(ILc/d/b/a/e/d/a1$a;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {p2}, Lc/d/b/a/e/d/u4$b;->j()Lc/d/b/a/e/d/e6;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/d/u4;

    check-cast p2, Lc/d/b/a/e/d/a1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->t(Lc/d/b/a/e/d/e1;ILc/d/b/a/e/d/a1;)V

    return-object p0
.end method

.method public final l0(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->t1(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final m(ILc/d/b/a/e/d/i1;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->u(Lc/d/b/a/e/d/e1;ILc/d/b/a/e/d/i1;)V

    return-object p0
.end method

.method public final m0()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/e1;->P()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final n(Lc/d/b/a/e/d/a1$a;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {p1}, Lc/d/b/a/e/d/u4$b;->j()Lc/d/b/a/e/d/e6;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/u4;

    check-cast p1, Lc/d/b/a/e/d/a1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->w(Lc/d/b/a/e/d/e1;Lc/d/b/a/e/d/a1;)V

    return-object p0
.end method

.method public final n0()Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0}, Lc/d/b/a/e/d/e1;->Z0(Lc/d/b/a/e/d/e1;)V

    return-object p0
.end method

.method public final o(Lc/d/b/a/e/d/i1$a;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {p1}, Lc/d/b/a/e/d/u4$b;->j()Lc/d/b/a/e/d/e6;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/u4;

    check-cast p1, Lc/d/b/a/e/d/i1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->x(Lc/d/b/a/e/d/e1;Lc/d/b/a/e/d/i1;)V

    return-object p0
.end method

.method public final o0(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->w1(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final p(Lc/d/b/a/e/d/i1;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->x(Lc/d/b/a/e/d/e1;Lc/d/b/a/e/d/i1;)V

    return-object p0
.end method

.method public final p0()Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0}, Lc/d/b/a/e/d/e1;->c1(Lc/d/b/a/e/d/e1;)V

    return-object p0
.end method

.method public final q(Ljava/lang/Iterable;)Lc/d/b/a/e/d/e1$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lc/d/b/a/e/d/a1;",
            ">;)",
            "Lc/d/b/a/e/d/e1$a;"
        }
    .end annotation

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->y(Lc/d/b/a/e/d/e1;Ljava/lang/Iterable;)V

    return-object p0
.end method

.method public final q0(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->y1(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final r(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->z(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final r0()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/e1;->q0()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final s(Z)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->A(Lc/d/b/a/e/d/e1;Z)V

    return-object p0
.end method

.method public final t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/b/a/e/d/a1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/e1;->x0()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final u()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0}, Lc/d/b/a/e/d/e1;->D0()I

    move-result v0

    return v0
.end method

.method public final v(I)Lc/d/b/a/e/d/a1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/d/e1;->r(I)Lc/d/b/a/e/d/a1;

    move-result-object p1

    return-object p1
.end method

.method public final w(J)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/e1;->j0(Lc/d/b/a/e/d/e1;J)V

    return-object p0
.end method

.method public final x(Ljava/lang/String;)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->k0(Lc/d/b/a/e/d/e1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final y()Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0}, Lc/d/b/a/e/d/e1;->s(Lc/d/b/a/e/d/e1;)V

    return-object p0
.end method

.method public final z(I)Lc/d/b/a/e/d/e1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/e1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/e1;->i0(Lc/d/b/a/e/d/e1;I)V

    return-object p0
.end method
