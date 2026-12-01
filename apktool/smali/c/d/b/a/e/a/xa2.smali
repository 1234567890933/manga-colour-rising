.class public final Lc/d/b/a/e/a/xa2;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/qn1;

.field public final b:Lc/d/b/a/e/a/co1;

.field public final c:Lc/d/b/a/e/a/kb2;

.field public final d:Lc/d/b/a/e/a/wa2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/qn1;Lc/d/b/a/e/a/co1;Lc/d/b/a/e/a/kb2;Lc/d/b/a/e/a/wa2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/xa2;->a:Lc/d/b/a/e/a/qn1;

    iput-object p2, p0, Lc/d/b/a/e/a/xa2;->b:Lc/d/b/a/e/a/co1;

    iput-object p3, p0, Lc/d/b/a/e/a/xa2;->c:Lc/d/b/a/e/a/kb2;

    iput-object p4, p0, Lc/d/b/a/e/a/xa2;->d:Lc/d/b/a/e/a/wa2;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lc/d/b/a/e/a/xa2;->b()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/xa2;->b:Lc/d/b/a/e/a/co1;

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/co1;->g:Lc/d/b/a/g/f;

    iget-object v1, v1, Lc/d/b/a/e/a/co1;->e:Lc/d/b/a/e/a/bo1;

    invoke-interface {v1}, Lc/d/b/a/e/a/bo1;->zza()Lc/d/b/a/e/a/w01;

    move-result-object v1

    .line 2
    invoke-virtual {v2}, Lc/d/b/a/g/f;->c()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Lc/d/b/a/g/f;->b()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/w01;

    .line 3
    :goto_0
    iget-object v2, p0, Lc/d/b/a/e/a/xa2;->a:Lc/d/b/a/e/a/qn1;

    invoke-virtual {v2}, Lc/d/b/a/e/a/qn1;->b()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    move-object v3, v0

    check-cast v3, Ljava/util/HashMap;

    const-string v4, "gai"

    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1}, Lc/d/b/a/e/a/w01;->l0()Ljava/lang/String;

    move-result-object v2

    const-string v4, "did"

    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1}, Lc/d/b/a/e/a/w01;->m0()Lc/d/b/a/e/a/vr0;

    move-result-object v2

    .line 4
    iget v2, v2, Lc/d/b/a/e/a/vr0;->b:I

    .line 5
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v4, "dst"

    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1}, Lc/d/b/a/e/a/w01;->n0()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "doo"

    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final b()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lc/d/b/a/e/a/xa2;->b:Lc/d/b/a/e/a/co1;

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/co1;->h:Lc/d/b/a/g/f;

    iget-object v1, v1, Lc/d/b/a/e/a/co1;->f:Lc/d/b/a/e/a/bo1;

    invoke-interface {v1}, Lc/d/b/a/e/a/bo1;->zza()Lc/d/b/a/e/a/w01;

    move-result-object v1

    .line 2
    invoke-virtual {v2}, Lc/d/b/a/g/f;->c()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Lc/d/b/a/g/f;->b()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/w01;

    .line 3
    :goto_0
    iget-object v2, p0, Lc/d/b/a/e/a/xa2;->a:Lc/d/b/a/e/a/qn1;

    invoke-virtual {v2}, Lc/d/b/a/e/a/qn1;->a()Ljava/lang/String;

    move-result-object v2

    const-string v3, "v"

    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, Lc/d/b/a/e/a/xa2;->a:Lc/d/b/a/e/a/qn1;

    invoke-virtual {v2}, Lc/d/b/a/e/a/qn1;->c()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const-string v3, "gms"

    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1}, Lc/d/b/a/e/a/w01;->k0()Ljava/lang/String;

    move-result-object v1

    const-string v2, "int"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lc/d/b/a/e/a/xa2;->d:Lc/d/b/a/e/a/wa2;

    .line 4
    iget-boolean v1, v1, Lc/d/b/a/e/a/wa2;->a:Z

    .line 5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "up"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Ljava/lang/Throwable;

    invoke-direct {v1}, Ljava/lang/Throwable;-><init>()V

    const-string v2, "t"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method
