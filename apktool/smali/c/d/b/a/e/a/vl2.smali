.class public final Lc/d/b/a/e/a/vl2;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:Z

.field public final e:Lc/d/b/a/e/a/lm2;

.field public final f:Lc/d/b/a/e/a/rm2;

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/d/b/a/e/a/hm2;",
            ">;"
        }
    .end annotation
.end field

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/String;


# direct methods
.method public constructor <init>(IIIIIIIZ)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/vl2;->g:Ljava/lang/Object;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/vl2;->h:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/vl2;->i:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/vl2;->j:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/vl2;->k:I

    iput v0, p0, Lc/d/b/a/e/a/vl2;->l:I

    iput v0, p0, Lc/d/b/a/e/a/vl2;->m:I

    const-string v0, ""

    iput-object v0, p0, Lc/d/b/a/e/a/vl2;->o:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/e/a/vl2;->p:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/e/a/vl2;->q:Ljava/lang/String;

    iput p1, p0, Lc/d/b/a/e/a/vl2;->a:I

    iput p2, p0, Lc/d/b/a/e/a/vl2;->b:I

    iput p3, p0, Lc/d/b/a/e/a/vl2;->c:I

    iput-boolean p8, p0, Lc/d/b/a/e/a/vl2;->d:Z

    new-instance p1, Lc/d/b/a/e/a/lm2;

    invoke-direct {p1, p4}, Lc/d/b/a/e/a/lm2;-><init>(I)V

    iput-object p1, p0, Lc/d/b/a/e/a/vl2;->e:Lc/d/b/a/e/a/lm2;

    new-instance p1, Lc/d/b/a/e/a/rm2;

    invoke-direct {p1, p5, p6, p7}, Lc/d/b/a/e/a/rm2;-><init>(III)V

    iput-object p1, p0, Lc/d/b/a/e/a/vl2;->f:Lc/d/b/a/e/a/rm2;

    return-void
.end method

.method public static final d(Ljava/util/ArrayList;I)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;I)",
            "Ljava/lang/String;"
        }
    .end annotation

    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p0, ""

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :cond_1
    const/16 v3, 0x64

    if-ge v2, v0, :cond_2

    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v4, 0x20

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    if-le v4, v3, :cond_1

    :cond_2
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result p0

    add-int/lit8 p0, p0, -0x1

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->deleteCharAt(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    if-ge p1, v3, :cond_3

    return-object p0

    :cond_3
    invoke-virtual {p0, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;ZFFFF)V
    .locals 0

    invoke-virtual/range {p0 .. p6}, Lc/d/b/a/e/a/vl2;->c(Ljava/lang/String;ZFFFF)V

    iget-object p1, p0, Lc/d/b/a/e/a/vl2;->g:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget p2, p0, Lc/d/b/a/e/a/vl2;->m:I

    if-gez p2, :cond_0

    const-string p2, "ActivityContent: negative number of WebViews."

    invoke-static {p2}, Lb/v/c;->h1(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/vl2;->b()V

    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final b()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/vl2;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lc/d/b/a/e/a/vl2;->k:I

    iget v2, p0, Lc/d/b/a/e/a/vl2;->l:I

    .line 1
    iget-boolean v3, p0, Lc/d/b/a/e/a/vl2;->d:Z

    if-eqz v3, :cond_0

    iget v1, p0, Lc/d/b/a/e/a/vl2;->b:I

    goto :goto_0

    :cond_0
    iget v3, p0, Lc/d/b/a/e/a/vl2;->a:I

    mul-int/2addr v1, v3

    iget v3, p0, Lc/d/b/a/e/a/vl2;->b:I

    mul-int/2addr v2, v3

    add-int/2addr v1, v2

    .line 2
    :goto_0
    iget v2, p0, Lc/d/b/a/e/a/vl2;->n:I

    if-le v1, v2, :cond_2

    iput v1, p0, Lc/d/b/a/e/a/vl2;->n:I

    .line 3
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 4
    invoke-virtual {v2}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v2, Lc/d/b/a/a/v/b/y0;

    :try_start_1
    invoke-virtual {v2}, Lc/d/b/a/a/v/b/y0;->e()Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, p0, Lc/d/b/a/e/a/vl2;->e:Lc/d/b/a/e/a/lm2;

    iget-object v3, p0, Lc/d/b/a/e/a/vl2;->h:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/lm2;->a(Ljava/util/ArrayList;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lc/d/b/a/e/a/vl2;->o:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/vl2;->e:Lc/d/b/a/e/a/lm2;

    iget-object v3, p0, Lc/d/b/a/e/a/vl2;->i:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Lc/d/b/a/e/a/lm2;->a(Ljava/util/ArrayList;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lc/d/b/a/e/a/vl2;->p:Ljava/lang/String;

    .line 5
    :cond_1
    iget-object v1, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 6
    invoke-virtual {v1}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v1, Lc/d/b/a/a/v/b/y0;

    :try_start_2
    invoke-virtual {v1}, Lc/d/b/a/a/v/b/y0;->g()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, Lc/d/b/a/e/a/vl2;->f:Lc/d/b/a/e/a/rm2;

    iget-object v2, p0, Lc/d/b/a/e/a/vl2;->i:Ljava/util/ArrayList;

    iget-object v3, p0, Lc/d/b/a/e/a/vl2;->j:Ljava/util/ArrayList;

    invoke-virtual {v1, v2, v3}, Lc/d/b/a/e/a/rm2;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/vl2;->q:Ljava/lang/String;

    :cond_2
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method

.method public final c(Ljava/lang/String;ZFFFF)V
    .locals 7

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    iget v1, p0, Lc/d/b/a/e/a/vl2;->c:I

    if-ge v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/vl2;->g:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/vl2;->h:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v1, p0, Lc/d/b/a/e/a/vl2;->k:I

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    add-int/2addr v1, v2

    iput v1, p0, Lc/d/b/a/e/a/vl2;->k:I

    if-eqz p2, :cond_1

    iget-object p2, p0, Lc/d/b/a/e/a/vl2;->i:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lc/d/b/a/e/a/vl2;->j:Ljava/util/ArrayList;

    new-instance p2, Lc/d/b/a/e/a/hm2;

    iget-object v1, p0, Lc/d/b/a/e/a/vl2;->i:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v6, v1, -0x1

    move-object v1, p2

    move v2, p3

    move v3, p4

    move v4, p5

    move v5, p6

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/hm2;-><init>(FFFFI)V

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_2
    :goto_0
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lc/d/b/a/e/a/vl2;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x1

    if-ne p1, p0, :cond_1

    return v0

    :cond_1
    check-cast p1, Lc/d/b/a/e/a/vl2;

    iget-object p1, p1, Lc/d/b/a/e/a/vl2;->o:Ljava/lang/String;

    if-eqz p1, :cond_2

    iget-object v2, p0, Lc/d/b/a/e/a/vl2;->o:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    return v1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/vl2;->o:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 14

    iget v0, p0, Lc/d/b/a/e/a/vl2;->l:I

    iget v1, p0, Lc/d/b/a/e/a/vl2;->n:I

    iget v2, p0, Lc/d/b/a/e/a/vl2;->k:I

    iget-object v3, p0, Lc/d/b/a/e/a/vl2;->h:Ljava/util/ArrayList;

    const/16 v4, 0x64

    invoke-static {v3, v4}, Lc/d/b/a/e/a/vl2;->d(Ljava/util/ArrayList;I)Ljava/lang/String;

    move-result-object v3

    iget-object v5, p0, Lc/d/b/a/e/a/vl2;->i:Ljava/util/ArrayList;

    invoke-static {v5, v4}, Lc/d/b/a/e/a/vl2;->d(Ljava/util/ArrayList;I)Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lc/d/b/a/e/a/vl2;->o:Ljava/lang/String;

    iget-object v6, p0, Lc/d/b/a/e/a/vl2;->p:Ljava/lang/String;

    iget-object v7, p0, Lc/d/b/a/e/a/vl2;->q:Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v11

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v12

    new-instance v13, Ljava/lang/StringBuilder;

    add-int/lit16 v8, v8, 0xa5

    add-int/2addr v8, v9

    add-int/2addr v8, v10

    add-int/2addr v8, v11

    add-int/2addr v8, v12

    invoke-direct {v13, v8}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v8, "ActivityContent fetchId: "

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " score:"

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " total_length:"

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "\n text: "

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\n viewableText"

    const-string v1, "\n signture: "

    invoke-static {v13, v0, v4, v1, v5}, Lc/a/a/a/a;->k(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "\n viewableSignture: "

    const-string v1, "\n viewableSignatureForVertical: "

    invoke-static {v13, v0, v6, v1, v7}, Lc/a/a/a/a;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
