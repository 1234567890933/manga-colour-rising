.class public Lb/a0/y/f;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "Schedulers"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/f;->a:Ljava/lang/String;

    return-void
.end method

.method public static a(Lb/a0/c;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/a0/c;",
            "Landroidx/work/impl/WorkDatabase;",
            "Ljava/util/List<",
            "Lb/a0/y/e;",
            ">;)V"
        }
    .end annotation

    if-eqz p2, :cond_7

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v0

    invoke-virtual {p1}, Lb/s/f;->c()V

    .line 1
    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x17

    if-ne v1, v2, :cond_1

    iget p0, p0, Lb/a0/c;->h:I

    div-int/lit8 p0, p0, 0x2

    goto :goto_0

    :cond_1
    iget p0, p0, Lb/a0/c;->h:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    :goto_0
    check-cast v0, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v0, p0}, Lb/a0/y/s/r;->c(I)Ljava/util/List;

    move-result-object p0

    const/16 v1, 0xc8

    invoke-virtual {v0, v1}, Lb/a0/y/s/r;->b(I)Ljava/util/List;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast p0, Ljava/util/ArrayList;

    :try_start_2
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lez v2, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb/a0/y/s/p;

    iget-object v5, v5, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-virtual {v0, v5, v2, v3}, Lb/a0/y/s/r;->l(Ljava/lang/String;J)I

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Lb/s/f;->k()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {p1}, Lb/s/f;->g()V

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-lez p1, :cond_4

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p1

    new-array p1, p1, [Lb/a0/y/s/p;

    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Lb/a0/y/s/p;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_3
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/a0/y/e;

    invoke-interface {v0}, Lb/a0/y/e;->f()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0, p0}, Lb/a0/y/e;->c([Lb/a0/y/s/p;)V

    goto :goto_2

    :cond_4
    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result p0

    if-lez p0, :cond_6

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result p0

    new-array p0, p0, [Lb/a0/y/s/p;

    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Lb/a0/y/s/p;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_5
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lb/a0/y/e;

    invoke-interface {p2}, Lb/a0/y/e;->f()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-interface {p2, p0}, Lb/a0/y/e;->c([Lb/a0/y/s/p;)V

    goto :goto_3

    :cond_6
    return-void

    :catchall_0
    move-exception p0

    invoke-virtual {p1}, Lb/s/f;->g()V

    throw p0

    :cond_7
    :goto_4
    return-void
.end method
