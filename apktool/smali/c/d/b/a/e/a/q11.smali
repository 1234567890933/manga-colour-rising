.class public final Lc/d/b/a/e/a/q11;
.super Lc/d/b/a/e/a/o;
.source ""


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/ct;

.field public final d:Lc/d/b/a/e/a/lg1;

.field public final e:Lc/d/b/a/e/a/te0;

.field public f:Lc/d/b/a/e/a/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct;Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Lc/d/b/a/e/a/o;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/lg1;

    invoke-direct {v0}, Lc/d/b/a/e/a/lg1;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    new-instance v1, Lc/d/b/a/e/a/te0;

    invoke-direct {v1}, Lc/d/b/a/e/a/te0;-><init>()V

    iput-object v1, p0, Lc/d/b/a/e/a/q11;->e:Lc/d/b/a/e/a/te0;

    iput-object p1, p0, Lc/d/b/a/e/a/q11;->c:Lc/d/b/a/e/a/ct;

    .line 1
    iput-object p3, v0, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    .line 2
    iput-object p2, p0, Lc/d/b/a/e/a/q11;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final C1(Lc/d/b/a/e/a/g;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/q11;->f:Lc/d/b/a/e/a/g;

    return-void
.end method

.method public final M2(Lc/d/b/a/a/t/a;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->j:Lc/d/b/a/a/t/a;

    if-eqz p1, :cond_0

    .line 2
    iget-boolean p1, p1, Lc/d/b/a/a/t/a;->b:Z

    .line 3
    iput-boolean p1, v0, Lc/d/b/a/e/a/lg1;->e:Z

    :cond_0
    return-void
.end method

.method public final O2(Lc/d/b/a/e/a/r6;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->e:Lc/d/b/a/e/a/te0;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/te0;->c:Lc/d/b/a/e/a/r6;

    return-void
.end method

.method public final X1(Ljava/lang/String;Lc/d/b/a/e/a/l6;Lc/d/b/a/e/a/i6;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->e:Lc/d/b/a/e/a/te0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/te0;->f:Lb/f/h;

    invoke-virtual {v1, p1, p2}, Lb/f/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p3, :cond_0

    iget-object p2, v0, Lc/d/b/a/e/a/te0;->g:Lb/f/h;

    invoke-virtual {p2, p1, p3}, Lb/f/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final c()Lc/d/b/a/e/a/m;
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->e:Lc/d/b/a/e/a/te0;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v5, Lc/d/b/a/e/a/ue0;

    .line 2
    invoke-direct {v5, v0}, Lc/d/b/a/e/a/ue0;-><init>(Lc/d/b/a/e/a/te0;)V

    .line 3
    iget-object v0, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    .line 4
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, v5, Lc/d/b/a/e/a/ue0;->c:Lc/d/b/a/e/a/r6;

    if-eqz v2, :cond_0

    const/4 v2, 0x6

    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    iget-object v2, v5, Lc/d/b/a/e/a/ue0;->a:Lc/d/b/a/e/a/f6;

    if-eqz v2, :cond_1

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-object v2, v5, Lc/d/b/a/e/a/ue0;->b:Lc/d/b/a/e/a/d6;

    if-eqz v2, :cond_2

    const/4 v2, 0x2

    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    iget-object v2, v5, Lc/d/b/a/e/a/ue0;->f:Lb/f/h;

    .line 5
    iget v2, v2, Lb/f/h;->d:I

    if-lez v2, :cond_3

    const/4 v2, 0x3

    .line 6
    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    iget-object v2, v5, Lc/d/b/a/e/a/ue0;->e:Lc/d/b/a/e/a/ca;

    if-eqz v2, :cond_4

    const/4 v2, 0x7

    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    :cond_4
    iput-object v1, v0, Lc/d/b/a/e/a/lg1;->f:Ljava/util/ArrayList;

    .line 8
    iget-object v0, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    .line 9
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, v5, Lc/d/b/a/e/a/ue0;->f:Lb/f/h;

    .line 10
    iget v2, v2, Lb/f/h;->d:I

    .line 11
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v2, 0x0

    :goto_0
    iget-object v3, v5, Lc/d/b/a/e/a/ue0;->f:Lb/f/h;

    .line 12
    iget v4, v3, Lb/f/h;->d:I

    if-ge v2, v4, :cond_5

    .line 13
    invoke-virtual {v3, v2}, Lb/f/h;->h(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 14
    :cond_5
    iput-object v1, v0, Lc/d/b/a/e/a/lg1;->g:Ljava/util/ArrayList;

    .line 15
    iget-object v0, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    .line 16
    iget-object v1, v0, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    if-nez v1, :cond_6

    .line 17
    invoke-static {}, Lc/d/b/a/e/a/hs2;->t()Lc/d/b/a/e/a/hs2;

    move-result-object v1

    .line 18
    iput-object v1, v0, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    .line 19
    :cond_6
    new-instance v0, Lc/d/b/a/e/a/r11;

    iget-object v2, p0, Lc/d/b/a/e/a/q11;->b:Landroid/content/Context;

    iget-object v3, p0, Lc/d/b/a/e/a/q11;->c:Lc/d/b/a/e/a/ct;

    iget-object v4, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    iget-object v6, p0, Lc/d/b/a/e/a/q11;->f:Lc/d/b/a/e/a/g;

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/r11;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/ct;Lc/d/b/a/e/a/lg1;Lc/d/b/a/e/a/ue0;Lc/d/b/a/e/a/g;)V

    return-object v0
.end method

.method public final c1(Lc/d/b/a/e/a/c0;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->r:Lc/d/b/a/e/a/c0;

    return-void
.end method

.method public final f2(Lc/d/b/a/e/a/d6;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->e:Lc/d/b/a/e/a/te0;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/te0;->b:Lc/d/b/a/e/a/d6;

    return-void
.end method

.method public final m3(Lc/d/b/a/e/a/v9;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->n:Lc/d/b/a/e/a/v9;

    new-instance p1, Lc/d/b/a/e/a/d2;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {p1, v1, v2, v1}, Lc/d/b/a/e/a/d2;-><init>(ZZZ)V

    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->d:Lc/d/b/a/e/a/d2;

    return-void
.end method

.method public final r3(Lc/d/b/a/e/a/b5;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->h:Lc/d/b/a/e/a/b5;

    return-void
.end method

.method public final u1(Lc/d/b/a/e/a/o6;Lc/d/b/a/e/a/hs2;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->e:Lc/d/b/a/e/a/te0;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/te0;->d:Lc/d/b/a/e/a/o6;

    .line 2
    iget-object p1, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    .line 3
    iput-object p2, p1, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    return-void
.end method

.method public final v3(Lc/d/b/a/e/a/f6;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->e:Lc/d/b/a/e/a/te0;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/te0;->a:Lc/d/b/a/e/a/f6;

    return-void
.end method

.method public final w3(Lc/d/b/a/a/t/f;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->d:Lc/d/b/a/e/a/lg1;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->k:Lc/d/b/a/a/t/f;

    if-eqz p1, :cond_0

    .line 2
    iget-boolean v1, p1, Lc/d/b/a/a/t/f;->b:Z

    .line 3
    iput-boolean v1, v0, Lc/d/b/a/e/a/lg1;->e:Z

    .line 4
    iget-object p1, p1, Lc/d/b/a/a/t/f;->c:Lc/d/b/a/e/a/y;

    .line 5
    iput-object p1, v0, Lc/d/b/a/e/a/lg1;->l:Lc/d/b/a/e/a/y;

    :cond_0
    return-void
.end method

.method public final y2(Lc/d/b/a/e/a/ca;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/q11;->e:Lc/d/b/a/e/a/te0;

    .line 1
    iput-object p1, v0, Lc/d/b/a/e/a/te0;->e:Lc/d/b/a/e/a/ca;

    return-void
.end method
