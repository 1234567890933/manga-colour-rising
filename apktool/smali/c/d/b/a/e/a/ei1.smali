.class public final Lc/d/b/a/e/a/ei1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Lc/d/b/a/e/a/vh1;",
            "Lc/d/b/a/e/a/di1<",
            "+",
            "Lc/d/b/a/e/a/x00;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/ei1;->a:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/vh1;Landroid/content/Context;Lc/d/b/a/e/a/nh1;Lc/d/b/a/e/a/uc1;)Lc/d/b/a/e/a/di1;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<AdT:",
            "Lc/d/b/a/e/a/x00;",
            ">(",
            "Lc/d/b/a/e/a/vh1;",
            "Landroid/content/Context;",
            "Lc/d/b/a/e/a/nh1;",
            "Lc/d/b/a/e/a/uc1<",
            "TAdT;>;)",
            "Lc/d/b/a/e/a/di1<",
            "TAdT;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/ei1;->a:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/di1;

    if-nez v0, :cond_3

    new-instance v0, Lc/d/b/a/e/a/sh1;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/vh1;->b:Lc/d/b/a/e/a/vh1;

    if-ne p1, v1, :cond_0

    new-instance v1, Lc/d/b/a/e/a/xh1;

    sget-object v2, Lc/d/b/a/e/a/w2;->O3:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v5

    sget-object v2, Lc/d/b/a/e/a/w2;->U3:Lc/d/b/a/e/a/o2;

    .line 4
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    sget-object v2, Lc/d/b/a/e/a/w2;->W3:Lc/d/b/a/e/a/o2;

    .line 6
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 7
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v7

    sget-object v2, Lc/d/b/a/e/a/w2;->Y3:Lc/d/b/a/e/a/o2;

    .line 8
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 9
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/String;

    sget-object v2, Lc/d/b/a/e/a/w2;->Q3:Lc/d/b/a/e/a/o2;

    .line 10
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 11
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    sget-object v2, Lc/d/b/a/e/a/w2;->S3:Lc/d/b/a/e/a/o2;

    .line 12
    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 13
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Ljava/lang/String;

    move-object v2, v1

    move-object v3, p2

    move-object v4, p1

    invoke-direct/range {v2 .. v10}, Lc/d/b/a/e/a/xh1;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/vh1;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_0
    sget-object v1, Lc/d/b/a/e/a/vh1;->c:Lc/d/b/a/e/a/vh1;

    if-ne p1, v1, :cond_1

    new-instance v1, Lc/d/b/a/e/a/xh1;

    sget-object v2, Lc/d/b/a/e/a/w2;->P3:Lc/d/b/a/e/a/o2;

    .line 14
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 15
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v5

    sget-object v2, Lc/d/b/a/e/a/w2;->V3:Lc/d/b/a/e/a/o2;

    .line 16
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 17
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    sget-object v2, Lc/d/b/a/e/a/w2;->X3:Lc/d/b/a/e/a/o2;

    .line 18
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 19
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v7

    sget-object v2, Lc/d/b/a/e/a/w2;->Z3:Lc/d/b/a/e/a/o2;

    .line 20
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 21
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/String;

    sget-object v2, Lc/d/b/a/e/a/w2;->R3:Lc/d/b/a/e/a/o2;

    .line 22
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 23
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    sget-object v2, Lc/d/b/a/e/a/w2;->T3:Lc/d/b/a/e/a/o2;

    .line 24
    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 25
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Ljava/lang/String;

    move-object v2, v1

    move-object v3, p2

    move-object v4, p1

    invoke-direct/range {v2 .. v10}, Lc/d/b/a/e/a/xh1;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/vh1;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    sget-object v1, Lc/d/b/a/e/a/vh1;->d:Lc/d/b/a/e/a/vh1;

    if-ne p1, v1, :cond_2

    new-instance v1, Lc/d/b/a/e/a/xh1;

    sget-object v2, Lc/d/b/a/e/a/w2;->c4:Lc/d/b/a/e/a/o2;

    .line 26
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 27
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v5

    sget-object v2, Lc/d/b/a/e/a/w2;->e4:Lc/d/b/a/e/a/o2;

    .line 28
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 29
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v6

    sget-object v2, Lc/d/b/a/e/a/w2;->f4:Lc/d/b/a/e/a/o2;

    .line 30
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 31
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v7

    sget-object v2, Lc/d/b/a/e/a/w2;->a4:Lc/d/b/a/e/a/o2;

    .line 32
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 33
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/String;

    sget-object v2, Lc/d/b/a/e/a/w2;->b4:Lc/d/b/a/e/a/o2;

    .line 34
    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 35
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    sget-object v2, Lc/d/b/a/e/a/w2;->d4:Lc/d/b/a/e/a/o2;

    .line 36
    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 37
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Ljava/lang/String;

    move-object v2, v1

    move-object v3, p2

    move-object v4, p1

    invoke-direct/range {v2 .. v10}, Lc/d/b/a/e/a/xh1;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/vh1;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    .line 38
    :goto_0
    invoke-direct {v0, v1}, Lc/d/b/a/e/a/sh1;-><init>(Lc/d/b/a/e/a/xh1;)V

    new-instance p2, Lc/d/b/a/e/a/ni1;

    invoke-direct {p2, v0, p3, p4}, Lc/d/b/a/e/a/ni1;-><init>(Lc/d/b/a/e/a/rh1;Lc/d/b/a/e/a/nh1;Lc/d/b/a/e/a/uc1;)V

    new-instance p3, Lc/d/b/a/e/a/di1;

    invoke-direct {p3, v0, p2}, Lc/d/b/a/e/a/di1;-><init>(Lc/d/b/a/e/a/rh1;Lc/d/b/a/e/a/ni1;)V

    iget-object p2, p0, Lc/d/b/a/e/a/ei1;->a:Ljava/util/HashMap;

    invoke-virtual {p2, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p3

    :cond_3
    return-object v0
.end method
