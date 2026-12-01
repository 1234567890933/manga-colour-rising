.class public Lb/a0/y/t/c;
.super Lb/a0/y/t/d;
.source ""


# instance fields
.field public final synthetic c:Lb/a0/y/l;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Z


# direct methods
.method public constructor <init>(Lb/a0/y/l;Ljava/lang/String;Z)V
    .locals 0

    iput-object p1, p0, Lb/a0/y/t/c;->c:Lb/a0/y/l;

    iput-object p2, p0, Lb/a0/y/t/c;->d:Ljava/lang/String;

    iput-boolean p3, p0, Lb/a0/y/t/c;->e:Z

    invoke-direct {p0}, Lb/a0/y/t/d;-><init>()V

    return-void
.end method


# virtual methods
.method public c()V
    .locals 4

    iget-object v0, p0, Lb/a0/y/t/c;->c:Lb/a0/y/l;

    .line 1
    iget-object v0, v0, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    invoke-virtual {v0}, Lb/s/f;->c()V

    :try_start_0
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v1

    iget-object v2, p0, Lb/a0/y/t/c;->d:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v1, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v1, v2}, Lb/a0/y/s/r;->g(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v1, Ljava/util/ArrayList;

    :try_start_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Lb/a0/y/t/c;->c:Lb/a0/y/l;

    invoke-virtual {p0, v3, v2}, Lb/a0/y/t/d;->a(Lb/a0/y/l;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lb/s/f;->k()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v0}, Lb/s/f;->g()V

    iget-boolean v0, p0, Lb/a0/y/t/c;->e:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lb/a0/y/t/c;->c:Lb/a0/y/l;

    invoke-virtual {p0, v0}, Lb/a0/y/t/d;->b(Lb/a0/y/l;)V

    :cond_1
    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Lb/s/f;->g()V

    throw v1
.end method
