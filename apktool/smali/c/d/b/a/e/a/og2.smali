.class public final Lc/d/b/a/e/a/og2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/jf2;
.implements Lc/d/b/a/e/a/pf2;


# static fields
.field public static final p:I


# instance fields
.field public final a:Lc/d/b/a/e/a/dk2;

.field public final b:Lc/d/b/a/e/a/dk2;

.field public final c:Lc/d/b/a/e/a/dk2;

.field public final d:Ljava/util/Stack;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Stack<",
            "Lc/d/b/a/e/a/zf2;",
            ">;"
        }
    .end annotation
.end field

.field public e:I

.field public f:I

.field public g:J

.field public h:I

.field public i:Lc/d/b/a/e/a/dk2;

.field public j:I

.field public k:I

.field public l:Lc/d/b/a/e/a/yh2;

.field public m:[Lc/d/b/a/e/a/ng2;

.field public n:J

.field public o:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "qt  "

    invoke-static {v0}, Lc/d/b/a/e/a/hk2;->g(Ljava/lang/String;)I

    move-result v0

    sput v0, Lc/d/b/a/e/a/og2;->p:I

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/dk2;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/dk2;-><init>(I)V

    iput-object v0, p0, Lc/d/b/a/e/a/og2;->c:Lc/d/b/a/e/a/dk2;

    new-instance v0, Ljava/util/Stack;

    invoke-direct {v0}, Ljava/util/Stack;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    new-instance v0, Lc/d/b/a/e/a/dk2;

    sget-object v1, Lc/d/b/a/e/a/ak2;->a:[B

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/dk2;-><init>([B)V

    iput-object v0, p0, Lc/d/b/a/e/a/og2;->a:Lc/d/b/a/e/a/dk2;

    new-instance v0, Lc/d/b/a/e/a/dk2;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/dk2;-><init>(I)V

    iput-object v0, p0, Lc/d/b/a/e/a/og2;->b:Lc/d/b/a/e/a/dk2;

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    iget-wide v0, p0, Lc/d/b/a/e/a/og2;->n:J

    return-wide v0
.end method

.method public final b(JJ)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    invoke-virtual {v0}, Ljava/util/Stack;->clear()V

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/og2;->h:I

    iput v0, p0, Lc/d/b/a/e/a/og2;->j:I

    iput v0, p0, Lc/d/b/a/e/a/og2;->k:I

    const-wide/16 v1, 0x0

    cmp-long p1, p1, v1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/og2;->g()V

    return-void

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/og2;->m:[Lc/d/b/a/e/a/ng2;

    if-eqz p1, :cond_2

    array-length p2, p1

    :goto_0
    if-ge v0, p2, :cond_2

    aget-object v1, p1, v0

    iget-object v2, v1, Lc/d/b/a/e/a/ng2;->b:Lc/d/b/a/e/a/tg2;

    invoke-virtual {v2, p3, p4}, Lc/d/b/a/e/a/tg2;->a(J)I

    move-result v3

    const/4 v4, -0x1

    if-ne v3, v4, :cond_1

    invoke-virtual {v2, p3, p4}, Lc/d/b/a/e/a/tg2;->b(J)I

    move-result v3

    :cond_1
    iput v3, v1, Lc/d/b/a/e/a/ng2;->d:I

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final c(Lc/d/b/a/e/a/yh2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/og2;->l:Lc/d/b/a/e/a/yh2;

    return-void
.end method

.method public final d(Lc/d/b/a/e/a/if2;)Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p1, v0}, Lc/d/b/a/e/a/pg2;->a(Lc/d/b/a/e/a/if2;Z)Z

    move-result p1

    return p1
.end method

.method public final e(Lc/d/b/a/e/a/if2;Lc/d/b/a/e/a/mf2;)I
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    :cond_0
    :goto_0
    iget v3, v0, Lc/d/b/a/e/a/og2;->e:I

    const/4 v4, -0x1

    const/16 v5, 0x8

    const/4 v6, 0x1

    if-eqz v3, :cond_13

    if-eq v3, v6, :cond_b

    const-wide v11, 0x7fffffffffffffffL

    move v5, v4

    const/4 v3, 0x0

    :goto_1
    iget-object v13, v0, Lc/d/b/a/e/a/og2;->m:[Lc/d/b/a/e/a/ng2;

    array-length v14, v13

    if-ge v3, v14, :cond_3

    aget-object v13, v13, v3

    iget v14, v13, Lc/d/b/a/e/a/ng2;->d:I

    iget-object v13, v13, Lc/d/b/a/e/a/ng2;->b:Lc/d/b/a/e/a/tg2;

    iget v10, v13, Lc/d/b/a/e/a/tg2;->a:I

    if-ne v14, v10, :cond_1

    goto :goto_2

    :cond_1
    iget-object v10, v13, Lc/d/b/a/e/a/tg2;->b:[J

    aget-wide v13, v10, v14

    cmp-long v10, v13, v11

    if-gez v10, :cond_2

    move v5, v3

    move-wide v11, v13

    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    if-ne v5, v4, :cond_4

    goto/16 :goto_7

    :cond_4
    aget-object v3, v13, v5

    iget-object v4, v3, Lc/d/b/a/e/a/ng2;->c:Lc/d/b/a/e/a/ni2;

    iget v5, v3, Lc/d/b/a/e/a/ng2;->d:I

    iget-object v10, v3, Lc/d/b/a/e/a/ng2;->b:Lc/d/b/a/e/a/tg2;

    iget-object v11, v10, Lc/d/b/a/e/a/tg2;->b:[J

    aget-wide v12, v11, v5

    iget-object v10, v10, Lc/d/b/a/e/a/tg2;->c:[I

    aget v10, v10, v5

    iget-object v11, v3, Lc/d/b/a/e/a/ng2;->a:Lc/d/b/a/e/a/qg2;

    iget v11, v11, Lc/d/b/a/e/a/qg2;->g:I

    if-ne v11, v6, :cond_5

    const-wide/16 v15, 0x8

    add-long/2addr v12, v15

    add-int/lit8 v10, v10, -0x8

    .line 1
    :cond_5
    iget-wide v6, v1, Lc/d/b/a/e/a/if2;->c:J

    sub-long v6, v12, v6

    .line 2
    iget v11, v0, Lc/d/b/a/e/a/og2;->j:I

    int-to-long v8, v11

    add-long/2addr v6, v8

    const-wide/16 v8, 0x0

    cmp-long v8, v6, v8

    if-ltz v8, :cond_a

    const-wide/32 v8, 0x40000

    cmp-long v8, v6, v8

    if-ltz v8, :cond_6

    goto/16 :goto_6

    :cond_6
    long-to-int v2, v6

    const/4 v6, 0x0

    invoke-virtual {v1, v2, v6}, Lc/d/b/a/e/a/if2;->b(IZ)Z

    iget-object v2, v3, Lc/d/b/a/e/a/ng2;->a:Lc/d/b/a/e/a/qg2;

    iget v2, v2, Lc/d/b/a/e/a/qg2;->k:I

    if-nez v2, :cond_8

    :goto_3
    iget v2, v0, Lc/d/b/a/e/a/og2;->j:I

    if-ge v2, v10, :cond_7

    sub-int v2, v10, v2

    invoke-virtual {v4, v1, v2, v6}, Lc/d/b/a/e/a/ni2;->d(Lc/d/b/a/e/a/if2;IZ)I

    move-result v2

    iget v7, v0, Lc/d/b/a/e/a/og2;->j:I

    add-int/2addr v7, v2

    iput v7, v0, Lc/d/b/a/e/a/og2;->j:I

    iget v7, v0, Lc/d/b/a/e/a/og2;->k:I

    sub-int/2addr v7, v2

    iput v7, v0, Lc/d/b/a/e/a/og2;->k:I

    goto :goto_3

    :cond_7
    move/from16 v19, v10

    goto :goto_5

    :cond_8
    iget-object v7, v0, Lc/d/b/a/e/a/og2;->b:Lc/d/b/a/e/a/dk2;

    iget-object v7, v7, Lc/d/b/a/e/a/dk2;->a:[B

    aput-byte v6, v7, v6

    const/4 v8, 0x1

    aput-byte v6, v7, v8

    const/4 v8, 0x2

    aput-byte v6, v7, v8

    rsub-int/lit8 v7, v2, 0x4

    :goto_4
    iget v8, v0, Lc/d/b/a/e/a/og2;->j:I

    if-ge v8, v10, :cond_7

    iget v8, v0, Lc/d/b/a/e/a/og2;->k:I

    if-nez v8, :cond_9

    iget-object v8, v0, Lc/d/b/a/e/a/og2;->b:Lc/d/b/a/e/a/dk2;

    iget-object v8, v8, Lc/d/b/a/e/a/dk2;->a:[B

    invoke-virtual {v1, v8, v7, v2, v6}, Lc/d/b/a/e/a/if2;->a([BIIZ)Z

    iget-object v8, v0, Lc/d/b/a/e/a/og2;->b:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v8, v6}, Lc/d/b/a/e/a/dk2;->f(I)V

    iget-object v8, v0, Lc/d/b/a/e/a/og2;->b:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v8

    iput v8, v0, Lc/d/b/a/e/a/og2;->k:I

    iget-object v8, v0, Lc/d/b/a/e/a/og2;->a:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v8, v6}, Lc/d/b/a/e/a/dk2;->f(I)V

    iget-object v8, v0, Lc/d/b/a/e/a/og2;->a:Lc/d/b/a/e/a/dk2;

    const/4 v9, 0x4

    invoke-virtual {v4, v8, v9}, Lc/d/b/a/e/a/ni2;->b(Lc/d/b/a/e/a/dk2;I)V

    iget v8, v0, Lc/d/b/a/e/a/og2;->j:I

    add-int/2addr v8, v9

    iput v8, v0, Lc/d/b/a/e/a/og2;->j:I

    add-int/2addr v10, v7

    goto :goto_4

    :cond_9
    invoke-virtual {v4, v1, v8, v6}, Lc/d/b/a/e/a/ni2;->d(Lc/d/b/a/e/a/if2;IZ)I

    move-result v8

    iget v6, v0, Lc/d/b/a/e/a/og2;->j:I

    add-int/2addr v6, v8

    iput v6, v0, Lc/d/b/a/e/a/og2;->j:I

    iget v6, v0, Lc/d/b/a/e/a/og2;->k:I

    sub-int/2addr v6, v8

    iput v6, v0, Lc/d/b/a/e/a/og2;->k:I

    const/4 v6, 0x0

    goto :goto_4

    :goto_5
    iget-object v1, v3, Lc/d/b/a/e/a/ng2;->b:Lc/d/b/a/e/a/tg2;

    iget-object v2, v1, Lc/d/b/a/e/a/tg2;->e:[J

    aget-wide v16, v2, v5

    iget-object v1, v1, Lc/d/b/a/e/a/tg2;->f:[I

    aget v18, v1, v5

    const/16 v20, 0x0

    move-object v15, v4

    invoke-virtual/range {v15 .. v20}, Lc/d/b/a/e/a/ni2;->c(JIILc/d/b/a/e/a/qf2;)V

    iget v1, v3, Lc/d/b/a/e/a/ng2;->d:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, v3, Lc/d/b/a/e/a/ng2;->d:I

    const/4 v1, 0x0

    iput v1, v0, Lc/d/b/a/e/a/og2;->j:I

    iput v1, v0, Lc/d/b/a/e/a/og2;->k:I

    const/4 v4, 0x0

    goto :goto_7

    :cond_a
    :goto_6
    iput-wide v12, v2, Lc/d/b/a/e/a/mf2;->a:J

    const/4 v4, 0x1

    :goto_7
    return v4

    :cond_b
    iget-wide v3, v0, Lc/d/b/a/e/a/og2;->g:J

    iget v6, v0, Lc/d/b/a/e/a/og2;->h:I

    int-to-long v7, v6

    sub-long/2addr v3, v7

    .line 3
    iget-wide v7, v1, Lc/d/b/a/e/a/if2;->c:J

    add-long/2addr v7, v3

    .line 4
    iget-object v9, v0, Lc/d/b/a/e/a/og2;->i:Lc/d/b/a/e/a/dk2;

    if-eqz v9, :cond_10

    iget-object v9, v9, Lc/d/b/a/e/a/dk2;->a:[B

    long-to-int v3, v3

    const/4 v4, 0x0

    invoke-virtual {v1, v9, v6, v3, v4}, Lc/d/b/a/e/a/if2;->a([BIIZ)Z

    iget v3, v0, Lc/d/b/a/e/a/og2;->f:I

    sget v4, Lc/d/b/a/e/a/bg2;->b:I

    if-ne v3, v4, :cond_f

    iget-object v3, v0, Lc/d/b/a/e/a/og2;->i:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v3, v5}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v3}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v4

    sget v5, Lc/d/b/a/e/a/og2;->p:I

    if-ne v4, v5, :cond_c

    goto :goto_8

    :cond_c
    const/4 v4, 0x4

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/dk2;->g(I)V

    :cond_d
    invoke-virtual {v3}, Lc/d/b/a/e/a/dk2;->c()I

    move-result v4

    if-lez v4, :cond_e

    invoke-virtual {v3}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v4

    sget v5, Lc/d/b/a/e/a/og2;->p:I

    if-ne v4, v5, :cond_d

    :goto_8
    const/4 v3, 0x1

    goto :goto_9

    :cond_e
    const/4 v3, 0x0

    :goto_9
    iput-boolean v3, v0, Lc/d/b/a/e/a/og2;->o:Z

    goto :goto_a

    :cond_f
    iget-object v3, v0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    invoke-virtual {v3}, Ljava/util/Stack;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_11

    iget-object v3, v0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    invoke-virtual {v3}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/zf2;

    new-instance v4, Lc/d/b/a/e/a/ag2;

    iget v5, v0, Lc/d/b/a/e/a/og2;->f:I

    iget-object v6, v0, Lc/d/b/a/e/a/og2;->i:Lc/d/b/a/e/a/dk2;

    invoke-direct {v4, v5, v6}, Lc/d/b/a/e/a/ag2;-><init>(ILc/d/b/a/e/a/dk2;)V

    .line 5
    iget-object v3, v3, Lc/d/b/a/e/a/zf2;->Q0:Ljava/util/List;

    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_10
    const-wide/32 v5, 0x40000

    cmp-long v5, v3, v5

    if-gez v5, :cond_12

    long-to-int v3, v3

    const/4 v4, 0x0

    .line 6
    invoke-virtual {v1, v3, v4}, Lc/d/b/a/e/a/if2;->b(IZ)Z

    :cond_11
    :goto_a
    const/4 v14, 0x0

    goto :goto_b

    :cond_12
    iput-wide v7, v2, Lc/d/b/a/e/a/mf2;->a:J

    const/4 v14, 0x1

    :goto_b
    invoke-virtual {v0, v7, v8}, Lc/d/b/a/e/a/og2;->h(J)V

    if-eqz v14, :cond_0

    iget v3, v0, Lc/d/b/a/e/a/og2;->e:I

    const/4 v4, 0x2

    if-eq v3, v4, :cond_0

    const/4 v3, 0x1

    return v3

    :cond_13
    move v3, v6

    iget v6, v0, Lc/d/b/a/e/a/og2;->h:I

    if-nez v6, :cond_15

    iget-object v6, v0, Lc/d/b/a/e/a/og2;->c:Lc/d/b/a/e/a/dk2;

    iget-object v6, v6, Lc/d/b/a/e/a/dk2;->a:[B

    const/4 v7, 0x0

    invoke-virtual {v1, v6, v7, v5, v3}, Lc/d/b/a/e/a/if2;->a([BIIZ)Z

    move-result v6

    if-nez v6, :cond_14

    return v4

    :cond_14
    iput v5, v0, Lc/d/b/a/e/a/og2;->h:I

    iget-object v3, v0, Lc/d/b/a/e/a/og2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v3, v7}, Lc/d/b/a/e/a/dk2;->f(I)V

    iget-object v3, v0, Lc/d/b/a/e/a/og2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/dk2;->k()J

    move-result-wide v3

    iput-wide v3, v0, Lc/d/b/a/e/a/og2;->g:J

    iget-object v3, v0, Lc/d/b/a/e/a/og2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v3

    iput v3, v0, Lc/d/b/a/e/a/og2;->f:I

    :cond_15
    iget-wide v3, v0, Lc/d/b/a/e/a/og2;->g:J

    const-wide/16 v6, 0x1

    cmp-long v3, v3, v6

    if-nez v3, :cond_16

    iget-object v3, v0, Lc/d/b/a/e/a/og2;->c:Lc/d/b/a/e/a/dk2;

    iget-object v3, v3, Lc/d/b/a/e/a/dk2;->a:[B

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v5, v5, v4}, Lc/d/b/a/e/a/if2;->a([BIIZ)Z

    iget v3, v0, Lc/d/b/a/e/a/og2;->h:I

    add-int/2addr v3, v5

    iput v3, v0, Lc/d/b/a/e/a/og2;->h:I

    iget-object v3, v0, Lc/d/b/a/e/a/og2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/dk2;->o()J

    move-result-wide v3

    iput-wide v3, v0, Lc/d/b/a/e/a/og2;->g:J

    :cond_16
    iget v3, v0, Lc/d/b/a/e/a/og2;->f:I

    sget v4, Lc/d/b/a/e/a/bg2;->C:I

    if-eq v3, v4, :cond_1c

    sget v4, Lc/d/b/a/e/a/bg2;->E:I

    if-eq v3, v4, :cond_1c

    sget v4, Lc/d/b/a/e/a/bg2;->F:I

    if-eq v3, v4, :cond_1c

    sget v4, Lc/d/b/a/e/a/bg2;->G:I

    if-eq v3, v4, :cond_1c

    sget v4, Lc/d/b/a/e/a/bg2;->H:I

    if-eq v3, v4, :cond_1c

    sget v4, Lc/d/b/a/e/a/bg2;->Q:I

    if-ne v3, v4, :cond_17

    goto/16 :goto_10

    :cond_17
    sget v4, Lc/d/b/a/e/a/bg2;->S:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->D:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->T:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->U:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->m0:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->n0:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->o0:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->R:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->p0:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->q0:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->r0:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->s0:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->t0:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->P:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->b:I

    if-eq v3, v4, :cond_19

    sget v4, Lc/d/b/a/e/a/bg2;->A0:I

    if-ne v3, v4, :cond_18

    goto :goto_c

    :cond_18
    const/4 v3, 0x0

    iput-object v3, v0, Lc/d/b/a/e/a/og2;->i:Lc/d/b/a/e/a/dk2;

    goto :goto_f

    :cond_19
    :goto_c
    iget v3, v0, Lc/d/b/a/e/a/og2;->h:I

    if-ne v3, v5, :cond_1a

    const/4 v15, 0x1

    goto :goto_d

    :cond_1a
    const/4 v15, 0x0

    :goto_d
    invoke-static {v15}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iget-wide v3, v0, Lc/d/b/a/e/a/og2;->g:J

    const-wide/32 v6, 0x7fffffff

    cmp-long v3, v3, v6

    if-gtz v3, :cond_1b

    const/4 v15, 0x1

    goto :goto_e

    :cond_1b
    const/4 v15, 0x0

    :goto_e
    invoke-static {v15}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    new-instance v3, Lc/d/b/a/e/a/dk2;

    iget-wide v6, v0, Lc/d/b/a/e/a/og2;->g:J

    long-to-int v4, v6

    invoke-direct {v3, v4}, Lc/d/b/a/e/a/dk2;-><init>(I)V

    iput-object v3, v0, Lc/d/b/a/e/a/og2;->i:Lc/d/b/a/e/a/dk2;

    iget-object v4, v0, Lc/d/b/a/e/a/og2;->c:Lc/d/b/a/e/a/dk2;

    iget-object v4, v4, Lc/d/b/a/e/a/dk2;->a:[B

    iget-object v3, v3, Lc/d/b/a/e/a/dk2;->a:[B

    const/4 v6, 0x0

    invoke-static {v4, v6, v3, v6, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :goto_f
    const/4 v3, 0x1

    iput v3, v0, Lc/d/b/a/e/a/og2;->e:I

    goto/16 :goto_0

    .line 7
    :cond_1c
    :goto_10
    iget-wide v3, v1, Lc/d/b/a/e/a/if2;->c:J

    .line 8
    iget-wide v5, v0, Lc/d/b/a/e/a/og2;->g:J

    add-long/2addr v3, v5

    iget v5, v0, Lc/d/b/a/e/a/og2;->h:I

    int-to-long v5, v5

    sub-long/2addr v3, v5

    iget-object v5, v0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    new-instance v6, Lc/d/b/a/e/a/zf2;

    iget v7, v0, Lc/d/b/a/e/a/og2;->f:I

    invoke-direct {v6, v7, v3, v4}, Lc/d/b/a/e/a/zf2;-><init>(IJ)V

    invoke-virtual {v5, v6}, Ljava/util/Stack;->add(Ljava/lang/Object;)Z

    iget-wide v5, v0, Lc/d/b/a/e/a/og2;->g:J

    iget v7, v0, Lc/d/b/a/e/a/og2;->h:I

    int-to-long v7, v7

    cmp-long v5, v5, v7

    if-nez v5, :cond_1d

    invoke-virtual {v0, v3, v4}, Lc/d/b/a/e/a/og2;->h(J)V

    goto/16 :goto_0

    :cond_1d
    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/og2;->g()V

    goto/16 :goto_0
.end method

.method public final f(J)J
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/og2;->m:[Lc/d/b/a/e/a/ng2;

    array-length v1, v0

    const-wide v2, 0x7fffffffffffffffL

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v1, :cond_2

    aget-object v5, v0, v4

    iget-object v5, v5, Lc/d/b/a/e/a/ng2;->b:Lc/d/b/a/e/a/tg2;

    invoke-virtual {v5, p1, p2}, Lc/d/b/a/e/a/tg2;->a(J)I

    move-result v6

    const/4 v7, -0x1

    if-ne v6, v7, :cond_0

    invoke-virtual {v5, p1, p2}, Lc/d/b/a/e/a/tg2;->b(J)I

    move-result v6

    :cond_0
    iget-object v5, v5, Lc/d/b/a/e/a/tg2;->b:[J

    aget-wide v6, v5, v6

    cmp-long v5, v6, v2

    if-gez v5, :cond_1

    move-wide v2, v6

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    return-wide v2
.end method

.method public final g()V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lc/d/b/a/e/a/og2;->e:I

    iput v0, p0, Lc/d/b/a/e/a/og2;->h:I

    return-void
.end method

.method public final h(J)V
    .locals 71

    move-object/from16 v0, p0

    :cond_0
    :goto_0
    iget-object v1, v0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    invoke-virtual {v1}, Ljava/util/Stack;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_89

    iget-object v1, v0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    invoke-virtual {v1}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/zf2;

    iget-wide v3, v1, Lc/d/b/a/e/a/zf2;->P0:J

    cmp-long v1, v3, p1

    if-nez v1, :cond_89

    iget-object v1, v0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    invoke-virtual {v1}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/zf2;

    iget v3, v1, Lc/d/b/a/e/a/bg2;->a:I

    sget v4, Lc/d/b/a/e/a/bg2;->C:I

    if-ne v3, v4, :cond_88

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    new-instance v4, Lc/d/b/a/e/a/lf2;

    invoke-direct {v4}, Lc/d/b/a/e/a/lf2;-><init>()V

    sget v5, Lc/d/b/a/e/a/bg2;->A0:I

    invoke-virtual {v1, v5}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v5

    const/16 v6, 0xc

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v5, :cond_3a

    iget-boolean v12, v0, Lc/d/b/a/e/a/og2;->o:Z

    .line 1
    sget v13, Lc/d/b/a/e/a/gg2;->a:I

    const-string v13, "iTunSMPB"

    if-eqz v12, :cond_1

    goto/16 :goto_18

    :cond_1
    iget-object v5, v5, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    const/16 v12, 0x8

    invoke-virtual {v5, v12}, Lc/d/b/a/e/a/dk2;->f(I)V

    :goto_1
    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->c()I

    move-result v15

    if-lt v15, v12, :cond_35

    .line 2
    iget v15, v5, Lc/d/b/a/e/a/dk2;->b:I

    .line 3
    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v16

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v8

    sget v2, Lc/d/b/a/e/a/bg2;->B0:I

    if-ne v8, v2, :cond_34

    invoke-virtual {v5, v15}, Lc/d/b/a/e/a/dk2;->f(I)V

    add-int v15, v15, v16

    invoke-virtual {v5, v6}, Lc/d/b/a/e/a/dk2;->g(I)V

    .line 4
    :goto_2
    iget v2, v5, Lc/d/b/a/e/a/dk2;->b:I

    if-ge v2, v15, :cond_35

    .line 5
    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v8

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v6

    sget v14, Lc/d/b/a/e/a/bg2;->C0:I

    if-ne v6, v14, :cond_33

    invoke-virtual {v5, v2}, Lc/d/b/a/e/a/dk2;->f(I)V

    add-int/2addr v2, v8

    invoke-virtual {v5, v12}, Lc/d/b/a/e/a/dk2;->g(I)V

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 6
    :goto_3
    iget v8, v5, Lc/d/b/a/e/a/dk2;->b:I

    if-ge v8, v2, :cond_31

    .line 7
    sget v14, Lc/d/b/a/e/a/mg2;->a:I

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v14

    add-int/2addr v14, v8

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v8

    shr-int/lit8 v15, v8, 0x18

    and-int/lit16 v15, v15, 0xff

    const/16 v12, 0xa9

    const-string v9, "TCON"

    const v16, 0xffffff

    const-string v7, "MetadataUtil"

    if-eq v15, v12, :cond_20

    :try_start_0
    sget v12, Lc/d/b/a/e/a/mg2;->m:I

    if-ne v8, v12, :cond_4

    invoke-static {v5}, Lc/d/b/a/e/a/mg2;->d(Lc/d/b/a/e/a/dk2;)I

    move-result v8

    if-lez v8, :cond_2

    sget-object v12, Lc/d/b/a/e/a/mg2;->D:[Ljava/lang/String;

    array-length v15, v12

    const/16 v15, 0x94

    if-gt v8, v15, :cond_2

    add-int/lit8 v8, v8, -0x1

    aget-object v8, v12, v8

    goto :goto_4

    :cond_2
    const/4 v8, 0x0

    :goto_4
    if-eqz v8, :cond_3

    new-instance v7, Lc/d/b/a/e/a/ph2;

    invoke-direct {v7, v9, v8}, Lc/d/b/a/e/a/ph2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_d

    :cond_3
    const-string v8, "Failed to parse standard genre code"

    goto/16 :goto_8

    :cond_4
    sget v9, Lc/d/b/a/e/a/mg2;->o:I

    if-ne v8, v9, :cond_5

    const-string v7, "TPOS"

    goto :goto_5

    :cond_5
    sget v9, Lc/d/b/a/e/a/mg2;->p:I

    if-ne v8, v9, :cond_6

    const-string v7, "TRCK"

    :goto_5
    invoke-static {v8, v7, v5}, Lc/d/b/a/e/a/mg2;->c(ILjava/lang/String;Lc/d/b/a/e/a/dk2;)Lc/d/b/a/e/a/ph2;

    move-result-object v7

    goto/16 :goto_d

    :cond_6
    sget v9, Lc/d/b/a/e/a/mg2;->q:I

    if-ne v8, v9, :cond_7

    const-string v7, "TBPM"

    invoke-static {v8, v7, v5, v10, v11}, Lc/d/b/a/e/a/mg2;->b(ILjava/lang/String;Lc/d/b/a/e/a/dk2;ZZ)Lc/d/b/a/e/a/nh2;

    move-result-object v7

    goto/16 :goto_d

    :cond_7
    sget v9, Lc/d/b/a/e/a/mg2;->r:I

    if-ne v8, v9, :cond_8

    const-string v7, "TCMP"

    invoke-static {v8, v7, v5, v10, v10}, Lc/d/b/a/e/a/mg2;->b(ILjava/lang/String;Lc/d/b/a/e/a/dk2;ZZ)Lc/d/b/a/e/a/nh2;

    move-result-object v7

    goto/16 :goto_d

    :cond_8
    sget v9, Lc/d/b/a/e/a/mg2;->l:I

    if-ne v8, v9, :cond_d

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v8

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v9

    sget v12, Lc/d/b/a/e/a/bg2;->F0:I

    if-ne v9, v12, :cond_c

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v9

    and-int v9, v9, v16

    const/16 v12, 0xd

    const/16 v15, 0xe

    if-ne v9, v12, :cond_9

    const-string v12, "image/jpeg"

    goto :goto_6

    :cond_9
    if-ne v9, v15, :cond_a

    const-string v12, "image/png"

    move v9, v15

    goto :goto_6

    :cond_a
    const/4 v12, 0x0

    :goto_6
    if-nez v12, :cond_b

    new-instance v8, Ljava/lang/StringBuilder;

    const/16 v12, 0x29

    invoke-direct {v8, v12}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v12, "Unrecognized cover art flags: "

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    goto :goto_8

    :cond_b
    const/4 v7, 0x4

    invoke-virtual {v5, v7}, Lc/d/b/a/e/a/dk2;->g(I)V

    add-int/lit8 v8, v8, -0x10

    new-array v7, v8, [B

    .line 8
    iget-object v9, v5, Lc/d/b/a/e/a/dk2;->a:[B

    iget v15, v5, Lc/d/b/a/e/a/dk2;->b:I

    invoke-static {v9, v15, v7, v11, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v9, v5, Lc/d/b/a/e/a/dk2;->b:I

    add-int/2addr v9, v8

    iput v9, v5, Lc/d/b/a/e/a/dk2;->b:I

    .line 9
    new-instance v8, Lc/d/b/a/e/a/kh2;

    invoke-direct {v8, v12, v7}, Lc/d/b/a/e/a/kh2;-><init>(Ljava/lang/String;[B)V

    :goto_7
    move-object v7, v8

    goto/16 :goto_d

    :cond_c
    const-string v8, "Failed to parse cover art attribute"

    :goto_8
    invoke-static {v7, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_e

    :cond_d
    sget v9, Lc/d/b/a/e/a/mg2;->s:I

    if-ne v8, v9, :cond_e

    const-string v7, "TPE2"

    goto :goto_9

    :cond_e
    sget v9, Lc/d/b/a/e/a/mg2;->t:I

    if-ne v8, v9, :cond_f

    const-string v7, "TSOT"

    goto :goto_9

    :cond_f
    sget v9, Lc/d/b/a/e/a/mg2;->u:I

    if-ne v8, v9, :cond_10

    const-string v7, "TSO2"

    goto :goto_9

    :cond_10
    sget v9, Lc/d/b/a/e/a/mg2;->v:I

    if-ne v8, v9, :cond_11

    const-string v7, "TSOA"

    goto :goto_9

    :cond_11
    sget v9, Lc/d/b/a/e/a/mg2;->w:I

    if-ne v8, v9, :cond_12

    const-string v7, "TSOP"

    goto :goto_9

    :cond_12
    sget v9, Lc/d/b/a/e/a/mg2;->x:I

    if-ne v8, v9, :cond_13

    const-string v7, "TSOC"

    goto :goto_9

    :cond_13
    sget v9, Lc/d/b/a/e/a/mg2;->y:I

    if-ne v8, v9, :cond_14

    const-string v7, "ITUNESADVISORY"

    invoke-static {v8, v7, v5, v11, v11}, Lc/d/b/a/e/a/mg2;->b(ILjava/lang/String;Lc/d/b/a/e/a/dk2;ZZ)Lc/d/b/a/e/a/nh2;

    move-result-object v7

    goto/16 :goto_d

    :cond_14
    sget v9, Lc/d/b/a/e/a/mg2;->z:I

    if-ne v8, v9, :cond_15

    const-string v7, "ITUNESGAPLESS"

    invoke-static {v8, v7, v5, v11, v10}, Lc/d/b/a/e/a/mg2;->b(ILjava/lang/String;Lc/d/b/a/e/a/dk2;ZZ)Lc/d/b/a/e/a/nh2;

    move-result-object v7

    goto/16 :goto_d

    :cond_15
    sget v9, Lc/d/b/a/e/a/mg2;->A:I

    if-ne v8, v9, :cond_16

    const-string v7, "TVSHOWSORT"

    goto :goto_9

    :cond_16
    sget v9, Lc/d/b/a/e/a/mg2;->B:I

    if-ne v8, v9, :cond_17

    const-string v7, "TVSHOW"

    :goto_9
    const/16 v11, 0x8

    goto/16 :goto_15

    :cond_17
    sget v9, Lc/d/b/a/e/a/mg2;->C:I

    if-ne v8, v9, :cond_1f

    const/4 v7, -0x1

    const/4 v8, -0x1

    const/4 v9, 0x0

    const/4 v12, 0x0

    .line 10
    :goto_a
    iget v15, v5, Lc/d/b/a/e/a/dk2;->b:I

    if-ge v15, v14, :cond_1c

    .line 11
    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v16

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v11

    const/4 v10, 0x4

    invoke-virtual {v5, v10}, Lc/d/b/a/e/a/dk2;->g(I)V

    sget v10, Lc/d/b/a/e/a/bg2;->D0:I

    if-ne v11, v10, :cond_18

    add-int/lit8 v9, v16, -0xc

    invoke-virtual {v5, v9}, Lc/d/b/a/e/a/dk2;->p(I)Ljava/lang/String;

    move-result-object v9

    goto :goto_c

    :cond_18
    sget v10, Lc/d/b/a/e/a/bg2;->E0:I

    if-ne v11, v10, :cond_19

    add-int/lit8 v10, v16, -0xc

    invoke-virtual {v5, v10}, Lc/d/b/a/e/a/dk2;->p(I)Ljava/lang/String;

    move-result-object v12

    goto :goto_c

    :cond_19
    sget v10, Lc/d/b/a/e/a/bg2;->F0:I

    if-ne v11, v10, :cond_1a

    move/from16 v8, v16

    :cond_1a
    if-eq v11, v10, :cond_1b

    goto :goto_b

    :cond_1b
    move v7, v15

    :goto_b
    add-int/lit8 v10, v16, -0xc

    invoke-virtual {v5, v10}, Lc/d/b/a/e/a/dk2;->g(I)V

    :goto_c
    const/4 v10, 0x1

    const/4 v11, 0x0

    goto :goto_a

    :cond_1c
    const-string v10, "com.apple.iTunes"

    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1e

    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1e

    const/4 v9, -0x1

    if-ne v7, v9, :cond_1d

    goto :goto_e

    :cond_1d
    invoke-virtual {v5, v7}, Lc/d/b/a/e/a/dk2;->f(I)V

    const/16 v7, 0x10

    invoke-virtual {v5, v7}, Lc/d/b/a/e/a/dk2;->g(I)V

    add-int/lit8 v8, v8, -0x10

    invoke-virtual {v5, v8}, Lc/d/b/a/e/a/dk2;->p(I)Ljava/lang/String;

    move-result-object v7

    new-instance v8, Lc/d/b/a/e/a/mh2;

    invoke-direct {v8, v12, v7}, Lc/d/b/a/e/a/mh2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_7

    :goto_d
    const/16 v11, 0x8

    goto/16 :goto_16

    :cond_1e
    :goto_e
    const/16 v11, 0x8

    goto :goto_10

    :cond_1f
    const/16 v11, 0x8

    goto/16 :goto_11

    :cond_20
    and-int v10, v8, v16

    sget v11, Lc/d/b/a/e/a/mg2;->c:I

    if-ne v10, v11, :cond_23

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v9

    invoke-virtual {v5}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v10

    sget v11, Lc/d/b/a/e/a/bg2;->F0:I

    if-ne v10, v11, :cond_21

    const/16 v11, 0x8

    invoke-virtual {v5, v11}, Lc/d/b/a/e/a/dk2;->g(I)V

    add-int/lit8 v9, v9, -0x10

    invoke-virtual {v5, v9}, Lc/d/b/a/e/a/dk2;->p(I)Ljava/lang/String;

    move-result-object v7

    new-instance v8, Lc/d/b/a/e/a/mh2;

    invoke-direct {v8, v7, v7}, Lc/d/b/a/e/a/mh2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    move-object v7, v8

    goto/16 :goto_16

    :cond_21
    const/16 v11, 0x8

    const-string v9, "Failed to parse comment attribute: "

    invoke-static {v8}, Lc/d/b/a/e/a/bg2;->a(I)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v10

    if-eqz v10, :cond_22

    invoke-virtual {v9, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    goto :goto_f

    :cond_22
    new-instance v8, Ljava/lang/String;

    invoke-direct {v8, v9}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_f
    invoke-static {v7, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :goto_10
    const/4 v7, 0x0

    goto/16 :goto_16

    :cond_23
    const/16 v11, 0x8

    sget v12, Lc/d/b/a/e/a/mg2;->a:I

    if-eq v10, v12, :cond_2f

    sget v12, Lc/d/b/a/e/a/mg2;->b:I

    if-ne v10, v12, :cond_24

    goto/16 :goto_14

    :cond_24
    sget v12, Lc/d/b/a/e/a/mg2;->h:I

    if-eq v10, v12, :cond_2e

    sget v12, Lc/d/b/a/e/a/mg2;->i:I

    if-ne v10, v12, :cond_25

    goto :goto_13

    :cond_25
    sget v12, Lc/d/b/a/e/a/mg2;->d:I

    if-ne v10, v12, :cond_26

    const-string v7, "TDRC"

    goto :goto_15

    :cond_26
    sget v12, Lc/d/b/a/e/a/mg2;->e:I

    if-ne v10, v12, :cond_27

    const-string v7, "TPE1"

    goto :goto_15

    :cond_27
    sget v12, Lc/d/b/a/e/a/mg2;->f:I

    if-ne v10, v12, :cond_28

    const-string v7, "TSSE"

    goto :goto_15

    :cond_28
    sget v12, Lc/d/b/a/e/a/mg2;->g:I

    if-ne v10, v12, :cond_29

    const-string v7, "TALB"

    goto :goto_15

    :cond_29
    sget v12, Lc/d/b/a/e/a/mg2;->j:I

    if-ne v10, v12, :cond_2a

    const-string v7, "USLT"

    goto :goto_15

    :cond_2a
    sget v12, Lc/d/b/a/e/a/mg2;->k:I

    if-ne v10, v12, :cond_2b

    invoke-static {v8, v9, v5}, Lc/d/b/a/e/a/mg2;->a(ILjava/lang/String;Lc/d/b/a/e/a/dk2;)Lc/d/b/a/e/a/ph2;

    move-result-object v7

    goto :goto_16

    :cond_2b
    sget v9, Lc/d/b/a/e/a/mg2;->n:I

    if-ne v10, v9, :cond_2c

    const-string v7, "TIT1"

    goto :goto_15

    :cond_2c
    :goto_11
    const-string v9, "Skipped unknown metadata entry: "

    invoke-static {v8}, Lc/d/b/a/e/a/bg2;->a(I)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v10

    if-eqz v10, :cond_2d

    invoke-virtual {v9, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    goto :goto_12

    :cond_2d
    new-instance v8, Ljava/lang/String;

    invoke-direct {v8, v9}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_12
    invoke-static {v7, v8}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v5, v14}, Lc/d/b/a/e/a/dk2;->f(I)V

    const/4 v7, 0x0

    goto :goto_17

    :cond_2e
    :goto_13
    :try_start_1
    const-string v7, "TCOM"

    goto :goto_15

    :cond_2f
    :goto_14
    const-string v7, "TIT2"

    :goto_15
    invoke-static {v8, v7, v5}, Lc/d/b/a/e/a/mg2;->a(ILjava/lang/String;Lc/d/b/a/e/a/dk2;)Lc/d/b/a/e/a/ph2;

    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_16
    invoke-virtual {v5, v14}, Lc/d/b/a/e/a/dk2;->f(I)V

    :goto_17
    if-eqz v7, :cond_30

    .line 12
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_30
    move v12, v11

    const/4 v10, 0x1

    const/4 v11, 0x0

    goto/16 :goto_3

    :catchall_0
    move-exception v0

    .line 13
    invoke-virtual {v5, v14}, Lc/d/b/a/e/a/dk2;->f(I)V

    throw v0

    .line 14
    :cond_31
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_32

    goto :goto_18

    :cond_32
    new-instance v2, Lc/d/b/a/e/a/hh2;

    invoke-direct {v2, v6}, Lc/d/b/a/e/a/hh2;-><init>(Ljava/util/List;)V

    goto :goto_19

    :cond_33
    move v11, v12

    add-int/lit8 v8, v8, -0x8

    invoke-virtual {v5, v8}, Lc/d/b/a/e/a/dk2;->g(I)V

    const/16 v6, 0xc

    const/4 v10, 0x1

    const/4 v11, 0x0

    goto/16 :goto_2

    :cond_34
    move v11, v12

    add-int/lit8 v2, v16, -0x8

    invoke-virtual {v5, v2}, Lc/d/b/a/e/a/dk2;->g(I)V

    const/16 v6, 0xc

    const/4 v10, 0x1

    const/4 v11, 0x0

    goto/16 :goto_1

    :cond_35
    :goto_18
    const/4 v2, 0x0

    :goto_19
    if-eqz v2, :cond_3b

    const/4 v5, 0x0

    .line 15
    :goto_1a
    iget-object v6, v2, Lc/d/b/a/e/a/hh2;->b:[Lc/d/b/a/e/a/gh2;

    array-length v7, v6

    if-ge v5, v7, :cond_3b

    .line 16
    aget-object v6, v6, v5

    .line 17
    instance-of v7, v6, Lc/d/b/a/e/a/mh2;

    if-eqz v7, :cond_38

    check-cast v6, Lc/d/b/a/e/a/mh2;

    iget-object v7, v6, Lc/d/b/a/e/a/mh2;->d:Ljava/lang/String;

    iget-object v6, v6, Lc/d/b/a/e/a/mh2;->e:Ljava/lang/String;

    invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_36

    goto :goto_1b

    :cond_36
    sget-object v7, Lc/d/b/a/e/a/lf2;->c:Ljava/util/regex/Pattern;

    invoke-virtual {v7, v6}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/regex/Matcher;->find()Z

    move-result v7

    if-eqz v7, :cond_38

    const/4 v7, 0x1

    :try_start_2
    invoke-virtual {v6, v7}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v8
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0

    const/16 v7, 0x10

    :try_start_3
    invoke-static {v8, v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result v8

    const/4 v9, 0x2

    invoke-virtual {v6, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result v6

    if-gtz v8, :cond_37

    if-lez v6, :cond_39

    :cond_37
    iput v8, v4, Lc/d/b/a/e/a/lf2;->a:I

    iput v6, v4, Lc/d/b/a/e/a/lf2;->b:I
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_1c

    :catch_0
    :cond_38
    :goto_1b
    const/16 v7, 0x10

    :catch_1
    :cond_39
    add-int/lit8 v5, v5, 0x1

    goto :goto_1a

    :cond_3a
    const/4 v2, 0x0

    :cond_3b
    :goto_1c
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v7, 0x7fffffffffffffffL

    const/4 v9, 0x0

    .line 18
    :goto_1d
    iget-object v10, v1, Lc/d/b/a/e/a/zf2;->R0:Ljava/util/List;

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v10

    if-ge v9, v10, :cond_87

    iget-object v10, v1, Lc/d/b/a/e/a/zf2;->R0:Ljava/util/List;

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lc/d/b/a/e/a/zf2;

    iget v11, v10, Lc/d/b/a/e/a/bg2;->a:I

    sget v12, Lc/d/b/a/e/a/bg2;->E:I

    if-eq v11, v12, :cond_3c

    goto :goto_1e

    :cond_3c
    sget v11, Lc/d/b/a/e/a/bg2;->D:I

    invoke-virtual {v1, v11}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v12

    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v15, 0x0

    iget-boolean v0, v0, Lc/d/b/a/e/a/og2;->o:Z

    move-object v11, v10

    move/from16 v16, v0

    invoke-static/range {v11 .. v16}, Lc/d/b/a/e/a/gg2;->a(Lc/d/b/a/e/a/zf2;Lc/d/b/a/e/a/ag2;JLc/d/b/a/e/a/ff2;Z)Lc/d/b/a/e/a/qg2;

    move-result-object v0

    if-nez v0, :cond_3d

    :goto_1e
    move-object/from16 v16, v1

    move-object/from16 v33, v2

    move-object/from16 v17, v3

    move-object/from16 v41, v4

    move-wide/from16 v25, v5

    move-wide/from16 v18, v7

    move/from16 v34, v9

    const/16 v21, 0x4

    goto/16 :goto_53

    :cond_3d
    sget v11, Lc/d/b/a/e/a/bg2;->F:I

    invoke-virtual {v10, v11}, Lc/d/b/a/e/a/zf2;->c(I)Lc/d/b/a/e/a/zf2;

    move-result-object v10

    sget v11, Lc/d/b/a/e/a/bg2;->G:I

    invoke-virtual {v10, v11}, Lc/d/b/a/e/a/zf2;->c(I)Lc/d/b/a/e/a/zf2;

    move-result-object v10

    sget v11, Lc/d/b/a/e/a/bg2;->H:I

    invoke-virtual {v10, v11}, Lc/d/b/a/e/a/zf2;->c(I)Lc/d/b/a/e/a/zf2;

    move-result-object v10

    .line 19
    sget v11, Lc/d/b/a/e/a/bg2;->q0:I

    invoke-virtual {v10, v11}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v11

    if-eqz v11, :cond_3e

    new-instance v12, Lc/d/b/a/e/a/eg2;

    invoke-direct {v12, v11}, Lc/d/b/a/e/a/eg2;-><init>(Lc/d/b/a/e/a/ag2;)V

    goto :goto_1f

    :cond_3e
    sget v11, Lc/d/b/a/e/a/bg2;->r0:I

    invoke-virtual {v10, v11}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v11

    if-eqz v11, :cond_86

    new-instance v12, Lc/d/b/a/e/a/fg2;

    invoke-direct {v12, v11}, Lc/d/b/a/e/a/fg2;-><init>(Lc/d/b/a/e/a/ag2;)V

    :goto_1f
    invoke-interface {v12}, Lc/d/b/a/e/a/cg2;->zza()I

    move-result v11

    if-nez v11, :cond_3f

    new-instance v10, Lc/d/b/a/e/a/tg2;

    const/4 v11, 0x0

    new-array v12, v11, [J

    new-array v13, v11, [I

    const/16 v26, 0x0

    new-array v14, v11, [J

    new-array v15, v11, [I

    move-object/from16 v23, v10

    move-object/from16 v24, v12

    move-object/from16 v25, v13

    move-object/from16 v27, v14

    move-object/from16 v28, v15

    invoke-direct/range {v23 .. v28}, Lc/d/b/a/e/a/tg2;-><init>([J[II[J[I)V

    move-object/from16 v16, v1

    move-object/from16 v33, v2

    move-object/from16 v17, v3

    move-object/from16 v41, v4

    move-wide/from16 v25, v5

    move-wide/from16 v18, v7

    move/from16 v34, v9

    const/16 v21, 0x4

    move-object v6, v0

    goto/16 :goto_52

    :cond_3f
    sget v13, Lc/d/b/a/e/a/bg2;->s0:I

    invoke-virtual {v10, v13}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v13

    if-nez v13, :cond_40

    sget v13, Lc/d/b/a/e/a/bg2;->t0:I

    invoke-virtual {v10, v13}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v13

    const/4 v14, 0x1

    goto :goto_20

    :cond_40
    const/4 v14, 0x0

    :goto_20
    iget-object v13, v13, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    sget v15, Lc/d/b/a/e/a/bg2;->p0:I

    invoke-virtual {v10, v15}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v15

    iget-object v15, v15, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    move-object/from16 v16, v1

    sget v1, Lc/d/b/a/e/a/bg2;->m0:I

    invoke-virtual {v10, v1}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v1

    iget-object v1, v1, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    move-wide/from16 v18, v7

    sget v7, Lc/d/b/a/e/a/bg2;->n0:I

    invoke-virtual {v10, v7}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v7

    if-eqz v7, :cond_41

    iget-object v7, v7, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    goto :goto_21

    :cond_41
    const/4 v7, 0x0

    :goto_21
    sget v8, Lc/d/b/a/e/a/bg2;->o0:I

    invoke-virtual {v10, v8}, Lc/d/b/a/e/a/zf2;->b(I)Lc/d/b/a/e/a/ag2;

    move-result-object v8

    if-eqz v8, :cond_42

    iget-object v8, v8, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    goto :goto_22

    :cond_42
    const/4 v8, 0x0

    :goto_22
    const/16 v10, 0xc

    .line 20
    invoke-virtual {v13, v10}, Lc/d/b/a/e/a/dk2;->f(I)V

    move-object/from16 v17, v3

    invoke-virtual {v13}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v3

    invoke-virtual {v15, v10}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v15}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v23

    invoke-virtual {v15}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v10

    move-wide/from16 v25, v5

    const/4 v5, 0x1

    if-ne v10, v5, :cond_43

    const/4 v5, 0x1

    goto :goto_23

    :cond_43
    const/4 v5, 0x0

    :goto_23
    const-string v6, "first_chunk must be 1"

    invoke-static {v5, v6}, Lc/d/b/a/e/a/wh1;->p1(ZLjava/lang/Object;)V

    const/16 v5, 0xc

    .line 21
    invoke-virtual {v1, v5}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v1}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v6

    const/4 v10, -0x1

    add-int/2addr v6, v10

    invoke-virtual {v1}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v10

    move/from16 v24, v10

    invoke-virtual {v1}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v10

    if-eqz v8, :cond_44

    invoke-virtual {v8, v5}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v27

    goto :goto_24

    :cond_44
    const/16 v27, 0x0

    :goto_24
    if-eqz v7, :cond_46

    invoke-virtual {v7, v5}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {v7}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v28

    if-lez v28, :cond_45

    invoke-virtual {v7}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v29

    const/16 v20, -0x1

    add-int/lit8 v29, v29, -0x1

    goto :goto_26

    :cond_45
    const/4 v7, 0x0

    goto :goto_25

    :cond_46
    const/16 v28, 0x0

    :goto_25
    const/16 v29, -0x1

    :goto_26
    invoke-interface {v12}, Lc/d/b/a/e/a/cg2;->b()Z

    move-result v30

    const-wide/16 v31, 0x0

    if-eqz v30, :cond_50

    iget-object v5, v0, Lc/d/b/a/e/a/qg2;->f:Lc/d/b/a/e/a/nd2;

    iget-object v5, v5, Lc/d/b/a/e/a/nd2;->g:Ljava/lang/String;

    move-object/from16 v33, v2

    const-string v2, "audio/raw"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_51

    if-nez v6, :cond_51

    if-nez v27, :cond_4f

    if-nez v28, :cond_4f

    new-array v1, v3, [J

    new-array v2, v3, [I

    move-wide/from16 v27, v31

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    :goto_27
    const/4 v8, 0x1

    add-int/2addr v5, v8

    if-ne v5, v3, :cond_47

    const/4 v8, 0x0

    goto :goto_2a

    :cond_47
    if-eqz v14, :cond_48

    .line 22
    invoke-virtual {v13}, Lc/d/b/a/e/a/dk2;->o()J

    move-result-wide v27

    goto :goto_28

    :cond_48
    invoke-virtual {v13}, Lc/d/b/a/e/a/dk2;->k()J

    move-result-wide v27

    :goto_28
    if-ne v5, v6, :cond_4a

    invoke-virtual {v15}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v7

    const/4 v6, 0x4

    invoke-virtual {v15, v6}, Lc/d/b/a/e/a/dk2;->g(I)V

    add-int/lit8 v23, v23, -0x1

    if-lez v23, :cond_49

    invoke-virtual {v15}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v6

    const/4 v8, -0x1

    add-int/2addr v6, v8

    goto :goto_29

    :cond_49
    const/4 v6, -0x1

    :cond_4a
    :goto_29
    const/4 v8, 0x1

    :goto_2a
    if-eqz v8, :cond_4b

    .line 23
    aput-wide v27, v1, v5

    aput v7, v2, v5

    goto :goto_27

    :cond_4b
    invoke-interface {v12}, Lc/d/b/a/e/a/cg2;->a()I

    move-result v5

    int-to-long v6, v10

    const/16 v8, 0x2000

    div-int/2addr v8, v5

    const/4 v10, 0x0

    const/4 v12, 0x0

    :goto_2b
    if-ge v10, v3, :cond_4c

    aget v13, v2, v10

    invoke-static {v13, v8}, Lc/d/b/a/e/a/hk2;->b(II)I

    move-result v13

    add-int/2addr v12, v13

    add-int/lit8 v10, v10, 0x1

    goto :goto_2b

    :cond_4c
    new-array v10, v12, [J

    new-array v13, v12, [I

    new-array v14, v12, [J

    new-array v12, v12, [I

    const/4 v15, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v27, 0x0

    :goto_2c
    if-ge v15, v3, :cond_4e

    aget v28, v2, v15

    aget-wide v34, v1, v15

    move-object/from16 v29, v1

    move/from16 v1, v23

    move-wide/from16 v35, v34

    move/from16 v34, v9

    move/from16 v9, v28

    move/from16 v70, v27

    move-object/from16 v27, v2

    move/from16 v2, v70

    :goto_2d
    if-lez v9, :cond_4d

    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    move-result v23

    aput-wide v35, v10, v24

    move/from16 v28, v8

    mul-int v8, v5, v23

    aput v8, v13, v24

    invoke-static {v1, v8}, Ljava/lang/Math;->max(II)I

    move-result v1

    move-object/from16 v37, v4

    move v8, v5

    int-to-long v4, v2

    mul-long/2addr v4, v6

    aput-wide v4, v14, v24

    const/4 v4, 0x1

    aput v4, v12, v24

    aget v4, v13, v24

    int-to-long v4, v4

    add-long v35, v35, v4

    add-int v2, v2, v23

    sub-int v9, v9, v23

    add-int/lit8 v24, v24, 0x1

    move v5, v8

    move/from16 v8, v28

    move-object/from16 v4, v37

    goto :goto_2d

    :cond_4d
    move-object/from16 v37, v4

    move/from16 v28, v8

    move v8, v5

    add-int/lit8 v15, v15, 0x1

    move/from16 v23, v1

    move/from16 v8, v28

    move-object/from16 v1, v29

    move/from16 v9, v34

    move-object/from16 v70, v27

    move/from16 v27, v2

    move-object/from16 v2, v70

    goto :goto_2c

    :cond_4e
    move-object/from16 v37, v4

    move/from16 v34, v9

    move-object v6, v0

    move/from16 v28, v11

    move-object v15, v12

    move-object v12, v13

    move/from16 v13, v23

    move-wide/from16 v46, v31

    const/16 v21, 0x4

    move-object v11, v10

    goto/16 :goto_40

    :cond_4f
    move-object/from16 v37, v4

    move/from16 v34, v9

    const/4 v6, 0x0

    goto :goto_2e

    :cond_50
    move-object/from16 v33, v2

    :cond_51
    move-object/from16 v37, v4

    move/from16 v34, v9

    :goto_2e
    new-array v2, v11, [J

    new-array v4, v11, [I

    new-array v5, v11, [J

    new-array v9, v11, [I

    move-object/from16 v36, v1

    move/from16 v43, v6

    move/from16 v41, v23

    move/from16 v38, v24

    move/from16 v42, v27

    move/from16 v39, v28

    move/from16 v6, v29

    move-wide/from16 v44, v31

    move-wide/from16 v46, v44

    move-wide/from16 v48, v46

    const/4 v1, 0x0

    const/16 v23, -0x1

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v35, 0x0

    const/16 v40, 0x0

    move-object/from16 v24, v0

    const/4 v0, 0x0

    :goto_2f
    if-ge v0, v11, :cond_5f

    move/from16 v70, v28

    move/from16 v28, v11

    move/from16 v11, v70

    :goto_30
    if-nez v29, :cond_56

    move/from16 v50, v10

    add-int/lit8 v10, v23, 0x1

    if-ne v10, v3, :cond_52

    const/16 v21, 0x4

    const/16 v23, 0x0

    goto :goto_34

    :cond_52
    if-eqz v14, :cond_53

    .line 24
    invoke-virtual {v13}, Lc/d/b/a/e/a/dk2;->o()J

    move-result-wide v44

    goto :goto_31

    :cond_53
    invoke-virtual {v13}, Lc/d/b/a/e/a/dk2;->k()J

    move-result-wide v44

    :goto_31
    if-ne v10, v11, :cond_55

    invoke-virtual {v15}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v40

    const/4 v11, 0x4

    invoke-virtual {v15, v11}, Lc/d/b/a/e/a/dk2;->g(I)V

    add-int/lit8 v41, v41, -0x1

    if-lez v41, :cond_54

    invoke-virtual {v15}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v21

    const/16 v20, -0x1

    add-int/lit8 v21, v21, -0x1

    goto :goto_32

    :cond_54
    const/16 v21, -0x1

    :goto_32
    move/from16 v70, v21

    move/from16 v21, v11

    move/from16 v11, v70

    goto :goto_33

    :cond_55
    const/16 v21, 0x4

    :goto_33
    move-wide/from16 v48, v44

    const/16 v23, 0x1

    .line 25
    :goto_34
    invoke-static/range {v23 .. v23}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    move/from16 v23, v10

    move/from16 v29, v40

    move-wide/from16 v44, v48

    move/from16 v10, v50

    goto :goto_30

    :cond_56
    move/from16 v50, v10

    const/16 v21, 0x4

    if-eqz v8, :cond_59

    :goto_35
    if-nez v27, :cond_58

    if-lez v42, :cond_57

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v27

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    move-result v35

    add-int/lit8 v42, v42, -0x1

    goto :goto_35

    :cond_57
    const/4 v10, -0x1

    const/16 v27, 0x0

    goto :goto_36

    :cond_58
    const/4 v10, -0x1

    :goto_36
    add-int/lit8 v27, v27, -0x1

    :cond_59
    move/from16 v10, v35

    aput-wide v44, v2, v0

    move-object/from16 v35, v2

    invoke-interface {v12}, Lc/d/b/a/e/a/cg2;->a()I

    move-result v2

    aput v2, v4, v0

    if-le v2, v1, :cond_5a

    move/from16 v51, v2

    goto :goto_37

    :cond_5a
    move/from16 v51, v1

    :goto_37
    int-to-long v1, v10

    add-long v1, v46, v1

    aput-wide v1, v5, v0

    if-nez v7, :cond_5b

    const/4 v1, 0x1

    goto :goto_38

    :cond_5b
    const/4 v1, 0x0

    :goto_38
    aput v1, v9, v0

    if-ne v0, v6, :cond_5c

    const/4 v1, 0x1

    aput v1, v9, v0

    add-int/lit8 v39, v39, -0x1

    if-lez v39, :cond_5c

    invoke-virtual {v7}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v1

    const/4 v2, -0x1

    add-int/2addr v1, v2

    move v6, v1

    :cond_5c
    move/from16 v1, v50

    move/from16 v50, v3

    int-to-long v2, v1

    add-long v46, v46, v2

    add-int/lit8 v2, v38, -0x1

    if-nez v2, :cond_5e

    if-lez v43, :cond_5d

    invoke-virtual/range {v36 .. v36}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v1

    invoke-virtual/range {v36 .. v36}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v2

    add-int/lit8 v43, v43, -0x1

    move/from16 v38, v1

    move v1, v2

    goto :goto_39

    :cond_5d
    const/16 v38, 0x0

    goto :goto_39

    :cond_5e
    move/from16 v38, v2

    :goto_39
    aget v2, v4, v0

    int-to-long v2, v2

    add-long v44, v44, v2

    add-int/lit8 v29, v29, -0x1

    add-int/lit8 v0, v0, 0x1

    move-object/from16 v2, v35

    move/from16 v3, v50

    move/from16 v35, v10

    move v10, v1

    move/from16 v1, v51

    move/from16 v70, v28

    move/from16 v28, v11

    move/from16 v11, v70

    goto/16 :goto_2f

    :cond_5f
    move-object/from16 v35, v2

    move/from16 v28, v11

    const/16 v21, 0x4

    if-nez v27, :cond_60

    const/4 v0, 0x1

    goto :goto_3a

    :cond_60
    const/4 v0, 0x0

    :goto_3a
    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->Y(Z)V

    :goto_3b
    if-lez v42, :cond_62

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v0

    if-nez v0, :cond_61

    const/4 v0, 0x1

    goto :goto_3c

    :cond_61
    const/4 v0, 0x0

    :goto_3c
    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->Y(Z)V

    invoke-virtual {v8}, Lc/d/b/a/e/a/dk2;->l()I

    add-int/lit8 v42, v42, -0x1

    goto :goto_3b

    :cond_62
    if-nez v39, :cond_66

    if-nez v38, :cond_65

    if-nez v29, :cond_64

    if-eqz v43, :cond_63

    const/16 v29, 0x0

    goto :goto_3d

    :cond_63
    move-object/from16 v6, v24

    goto :goto_3f

    :cond_64
    :goto_3d
    move-object/from16 v6, v24

    move/from16 v3, v29

    const/4 v0, 0x0

    const/4 v2, 0x0

    goto :goto_3e

    :cond_65
    move-object/from16 v6, v24

    move/from16 v3, v29

    move/from16 v2, v38

    const/4 v0, 0x0

    goto :goto_3e

    :cond_66
    move-object/from16 v6, v24

    move/from16 v3, v29

    move/from16 v2, v38

    move/from16 v0, v39

    :goto_3e
    iget v7, v6, Lc/d/b/a/e/a/qg2;->a:I

    new-instance v8, Ljava/lang/StringBuilder;

    const/16 v10, 0xd7

    invoke-direct {v8, v10}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v10, "Inconsistent stbl box for track "

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, ": remainingSynchronizationSamples "

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", remainingSamplesAtTimestampDelta "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", remainingSamplesInChunk "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", remainingTimestampDeltaChanges "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v0, v43

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "AtomParsers"

    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :goto_3f
    move v13, v1

    move-object v12, v4

    move-object v14, v5

    move-object v15, v9

    move-object/from16 v11, v35

    :goto_40
    iget-object v0, v6, Lc/d/b/a/e/a/qg2;->i:[J

    if-eqz v0, :cond_7f

    move-object/from16 v1, v37

    .line 26
    iget v2, v1, Lc/d/b/a/e/a/lf2;->a:I

    const/4 v3, -0x1

    if-eq v2, v3, :cond_67

    iget v2, v1, Lc/d/b/a/e/a/lf2;->b:I

    if-eq v2, v3, :cond_67

    const/4 v2, 0x1

    goto :goto_41

    :cond_67
    const/4 v2, 0x0

    :goto_41
    if-eqz v2, :cond_68

    move-object/from16 v41, v1

    move-object v10, v11

    move-object v1, v12

    move/from16 v24, v13

    goto/16 :goto_51

    .line 27
    :cond_68
    array-length v2, v0

    const/4 v3, 0x1

    if-ne v2, v3, :cond_6b

    iget v2, v6, Lc/d/b/a/e/a/qg2;->b:I

    if-ne v2, v3, :cond_6b

    array-length v2, v14

    const/4 v3, 0x2

    if-lt v2, v3, :cond_6b

    iget-object v3, v6, Lc/d/b/a/e/a/qg2;->j:[J

    const/4 v4, 0x0

    aget-wide v7, v3, v4

    aget-wide v35, v0, v4

    iget-wide v9, v6, Lc/d/b/a/e/a/qg2;->c:J

    iget-wide v4, v6, Lc/d/b/a/e/a/qg2;->d:J

    move-wide/from16 v37, v9

    move-wide/from16 v39, v4

    invoke-static/range {v35 .. v40}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v3

    add-long/2addr v3, v7

    const/4 v0, 0x0

    aget-wide v9, v14, v0

    cmp-long v0, v9, v7

    if-gtz v0, :cond_6b

    const/4 v0, 0x1

    aget-wide v23, v14, v0

    cmp-long v0, v7, v23

    if-gez v0, :cond_6b

    add-int/lit8 v2, v2, -0x1

    aget-wide v23, v14, v2

    cmp-long v0, v23, v3

    if-gez v0, :cond_6b

    cmp-long v0, v3, v46

    if-gtz v0, :cond_6b

    sub-long v35, v7, v9

    iget-object v0, v6, Lc/d/b/a/e/a/qg2;->f:Lc/d/b/a/e/a/nd2;

    iget v0, v0, Lc/d/b/a/e/a/nd2;->t:I

    int-to-long v7, v0

    iget-wide v9, v6, Lc/d/b/a/e/a/qg2;->c:J

    move-wide/from16 v37, v7

    move-wide/from16 v39, v9

    invoke-static/range {v35 .. v40}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v7

    sub-long v35, v46, v3

    iget-object v0, v6, Lc/d/b/a/e/a/qg2;->f:Lc/d/b/a/e/a/nd2;

    iget v0, v0, Lc/d/b/a/e/a/nd2;->t:I

    int-to-long v2, v0

    iget-wide v4, v6, Lc/d/b/a/e/a/qg2;->c:J

    move-wide/from16 v37, v2

    move-wide/from16 v39, v4

    invoke-static/range {v35 .. v40}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v2

    cmp-long v0, v7, v31

    if-nez v0, :cond_69

    cmp-long v0, v2, v31

    if-eqz v0, :cond_6b

    :cond_69
    const-wide/32 v4, 0x7fffffff

    cmp-long v0, v7, v4

    if-gtz v0, :cond_6b

    cmp-long v0, v2, v4

    if-lez v0, :cond_6a

    goto :goto_42

    :cond_6a
    long-to-int v0, v7

    iput v0, v1, Lc/d/b/a/e/a/lf2;->a:I

    long-to-int v0, v2

    iput v0, v1, Lc/d/b/a/e/a/lf2;->b:I

    iget-wide v2, v6, Lc/d/b/a/e/a/qg2;->c:J

    invoke-static {v14, v2, v3}, Lc/d/b/a/e/a/hk2;->f([JJ)V

    new-instance v0, Lc/d/b/a/e/a/tg2;

    move-object v10, v0

    invoke-direct/range {v10 .. v15}, Lc/d/b/a/e/a/tg2;-><init>([J[II[J[I)V

    goto :goto_44

    :cond_6b
    :goto_42
    iget-object v0, v6, Lc/d/b/a/e/a/qg2;->i:[J

    array-length v2, v0

    const/4 v3, 0x1

    if-ne v2, v3, :cond_6d

    const/16 v22, 0x0

    aget-wide v2, v0, v22

    cmp-long v0, v2, v31

    if-nez v0, :cond_6d

    move/from16 v0, v22

    :goto_43
    array-length v2, v14

    if-ge v0, v2, :cond_6c

    aget-wide v2, v14, v0

    iget-object v4, v6, Lc/d/b/a/e/a/qg2;->j:[J

    aget-wide v7, v4, v22

    sub-long v35, v2, v7

    const-wide/32 v37, 0xf4240

    iget-wide v2, v6, Lc/d/b/a/e/a/qg2;->c:J

    move-wide/from16 v39, v2

    invoke-static/range {v35 .. v40}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v2

    aput-wide v2, v14, v0

    add-int/lit8 v0, v0, 0x1

    const/16 v22, 0x0

    goto :goto_43

    :cond_6c
    new-instance v0, Lc/d/b/a/e/a/tg2;

    move-object v10, v0

    invoke-direct/range {v10 .. v15}, Lc/d/b/a/e/a/tg2;-><init>([J[II[J[I)V

    :goto_44
    move-object/from16 v41, v1

    goto/16 :goto_52

    :cond_6d
    iget v0, v6, Lc/d/b/a/e/a/qg2;->b:I

    const/4 v2, 0x1

    if-ne v0, v2, :cond_6e

    const/4 v0, 0x1

    goto :goto_45

    :cond_6e
    const/4 v0, 0x0

    :goto_45
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_46
    iget-object v7, v6, Lc/d/b/a/e/a/qg2;->i:[J

    array-length v8, v7

    const-wide/16 v9, -0x1

    if-ge v2, v8, :cond_71

    iget-object v8, v6, Lc/d/b/a/e/a/qg2;->j:[J

    move-object/from16 v23, v12

    move/from16 v24, v13

    aget-wide v12, v8, v2

    cmp-long v8, v12, v9

    if-eqz v8, :cond_70

    aget-wide v35, v7, v2

    iget-wide v7, v6, Lc/d/b/a/e/a/qg2;->c:J

    iget-wide v9, v6, Lc/d/b/a/e/a/qg2;->d:J

    move-wide/from16 v37, v7

    move-wide/from16 v39, v9

    invoke-static/range {v35 .. v40}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v7

    const/4 v9, 0x1

    invoke-static {v14, v12, v13, v9, v9}, Lc/d/b/a/e/a/hk2;->d([JJZZ)I

    move-result v10

    add-long/2addr v12, v7

    const/4 v7, 0x0

    invoke-static {v14, v12, v13, v0, v7}, Lc/d/b/a/e/a/hk2;->d([JJZZ)I

    move-result v8

    sub-int v7, v8, v10

    add-int/2addr v7, v3

    if-eq v4, v10, :cond_6f

    const/4 v3, 0x1

    goto :goto_47

    :cond_6f
    const/4 v3, 0x0

    :goto_47
    or-int/2addr v3, v5

    move v5, v3

    move v3, v7

    move v4, v8

    :cond_70
    add-int/lit8 v2, v2, 0x1

    move-object/from16 v12, v23

    move/from16 v13, v24

    goto :goto_46

    :cond_71
    move-object/from16 v23, v12

    move/from16 v24, v13

    move/from16 v2, v28

    if-eq v3, v2, :cond_72

    const/4 v2, 0x1

    goto :goto_48

    :cond_72
    const/4 v2, 0x0

    :goto_48
    or-int/2addr v2, v5

    if-eqz v2, :cond_73

    new-array v4, v3, [J

    goto :goto_49

    :cond_73
    move-object v4, v11

    :goto_49
    if-eqz v2, :cond_74

    new-array v5, v3, [I

    goto :goto_4a

    :cond_74
    move-object/from16 v5, v23

    :goto_4a
    const/4 v7, 0x1

    if-ne v7, v2, :cond_75

    const/16 v24, 0x0

    :cond_75
    if-eqz v2, :cond_76

    new-array v7, v3, [I

    goto :goto_4b

    :cond_76
    move-object v7, v15

    :goto_4b
    new-array v3, v3, [J

    move/from16 v38, v24

    const/4 v8, 0x0

    const/4 v12, 0x0

    :goto_4c
    iget-object v13, v6, Lc/d/b/a/e/a/qg2;->i:[J

    array-length v9, v13

    if-ge v8, v9, :cond_7b

    iget-object v9, v6, Lc/d/b/a/e/a/qg2;->j:[J

    move-object/from16 v24, v3

    move-object v10, v4

    aget-wide v3, v9, v8

    aget-wide v45, v13, v8

    const-wide/16 v27, -0x1

    cmp-long v9, v3, v27

    if-eqz v9, :cond_7a

    move v13, v8

    iget-wide v8, v6, Lc/d/b/a/e/a/qg2;->c:J

    move-object/from16 v47, v10

    move-object/from16 v29, v11

    iget-wide v10, v6, Lc/d/b/a/e/a/qg2;->d:J

    move-wide/from16 v39, v45

    move-wide/from16 v41, v8

    move-wide/from16 v43, v10

    invoke-static/range {v39 .. v44}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v8

    const/4 v10, 0x1

    invoke-static {v14, v3, v4, v10, v10}, Lc/d/b/a/e/a/hk2;->d([JJZZ)I

    move-result v11

    add-long/2addr v8, v3

    const/4 v10, 0x0

    invoke-static {v14, v8, v9, v0, v10}, Lc/d/b/a/e/a/hk2;->d([JJZZ)I

    move-result v8

    if-eqz v2, :cond_77

    sub-int v9, v8, v11

    move-object/from16 v10, v29

    move/from16 v29, v0

    move-object/from16 v0, v47

    invoke-static {v10, v11, v0, v12, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object/from16 v41, v1

    move-object/from16 v1, v23

    invoke-static {v1, v11, v5, v12, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-static {v15, v11, v7, v12, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_4d

    :cond_77
    move-object/from16 v41, v1

    move-object/from16 v1, v23

    move-object/from16 v10, v29

    move/from16 v29, v0

    move-object/from16 v0, v47

    :goto_4d
    move/from16 v9, v38

    :goto_4e
    if-ge v11, v8, :cond_79

    const-wide/32 v37, 0xf4240

    move-object/from16 v23, v7

    move/from16 v42, v8

    iget-wide v7, v6, Lc/d/b/a/e/a/qg2;->d:J

    move-wide/from16 v35, v31

    move-wide/from16 v39, v7

    invoke-static/range {v35 .. v40}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v7

    aget-wide v35, v14, v11

    sub-long v47, v35, v3

    const-wide/32 v49, 0xf4240

    move-wide/from16 v35, v3

    iget-wide v3, v6, Lc/d/b/a/e/a/qg2;->c:J

    move-wide/from16 v51, v3

    invoke-static/range {v47 .. v52}, Lc/d/b/a/e/a/hk2;->e(JJJ)J

    move-result-wide v3

    add-long/2addr v7, v3

    aput-wide v7, v24, v12

    if-eqz v2, :cond_78

    aget v3, v5, v12

    if-le v3, v9, :cond_78

    aget v9, v1, v11

    :cond_78
    add-int/lit8 v12, v12, 0x1

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v7, v23

    move-wide/from16 v3, v35

    move/from16 v8, v42

    goto :goto_4e

    :cond_79
    move-object/from16 v23, v7

    move/from16 v38, v9

    goto :goto_4f

    :cond_7a
    move/from16 v29, v0

    move-object/from16 v41, v1

    move v13, v8

    move-object v0, v10

    move-object v10, v11

    move-object/from16 v1, v23

    move-object/from16 v23, v7

    :goto_4f
    add-long v31, v31, v45

    add-int/lit8 v8, v13, 0x1

    move-object v4, v0

    move-object v11, v10

    move-object/from16 v7, v23

    move-object/from16 v3, v24

    move-wide/from16 v9, v27

    move/from16 v0, v29

    move-object/from16 v23, v1

    move-object/from16 v1, v41

    goto/16 :goto_4c

    :cond_7b
    move-object/from16 v41, v1

    move-object/from16 v24, v3

    move-object v0, v4

    move-object v15, v7

    const/4 v1, 0x0

    const/4 v11, 0x0

    :goto_50
    array-length v2, v15

    if-ge v11, v2, :cond_7c

    if-nez v1, :cond_7d

    aget v1, v15, v11

    const/4 v2, 0x1

    and-int/2addr v1, v2

    add-int/lit8 v11, v11, 0x1

    goto :goto_50

    :cond_7c
    if-eqz v1, :cond_7e

    :cond_7d
    new-instance v10, Lc/d/b/a/e/a/tg2;

    move-object/from16 v35, v10

    move-object/from16 v36, v0

    move-object/from16 v37, v5

    move-object/from16 v39, v24

    move-object/from16 v40, v15

    invoke-direct/range {v35 .. v40}, Lc/d/b/a/e/a/tg2;-><init>([J[II[J[I)V

    goto :goto_52

    :cond_7e
    new-instance v0, Lc/d/b/a/e/a/qd2;

    const-string v1, "The edited sample sequence does not contain a sync sample."

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/qd2;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7f
    move-object v10, v11

    move-object v1, v12

    move/from16 v24, v13

    move-object/from16 v41, v37

    :goto_51
    iget-wide v2, v6, Lc/d/b/a/e/a/qg2;->c:J

    invoke-static {v14, v2, v3}, Lc/d/b/a/e/a/hk2;->f([JJ)V

    new-instance v0, Lc/d/b/a/e/a/tg2;

    move-object/from16 v35, v10

    move-object v10, v0

    move-object/from16 v11, v35

    move-object v12, v1

    move/from16 v13, v24

    invoke-direct/range {v10 .. v15}, Lc/d/b/a/e/a/tg2;-><init>([J[II[J[I)V

    .line 28
    :goto_52
    iget v0, v10, Lc/d/b/a/e/a/tg2;->a:I

    if-nez v0, :cond_80

    :goto_53
    move-object/from16 v7, v17

    move-wide/from16 v3, v25

    move-object/from16 v2, v33

    move-object/from16 v0, v41

    const/4 v5, 0x0

    goto/16 :goto_56

    :cond_80
    new-instance v0, Lc/d/b/a/e/a/ng2;

    move-object/from16 v1, p0

    iget-object v2, v1, Lc/d/b/a/e/a/og2;->l:Lc/d/b/a/e/a/yh2;

    iget v3, v6, Lc/d/b/a/e/a/qg2;->b:I

    move/from16 v4, v34

    invoke-virtual {v2, v4, v3}, Lc/d/b/a/e/a/yh2;->o(II)Lc/d/b/a/e/a/ni2;

    move-result-object v2

    invoke-direct {v0, v6, v10, v2}, Lc/d/b/a/e/a/ng2;-><init>(Lc/d/b/a/e/a/qg2;Lc/d/b/a/e/a/tg2;Lc/d/b/a/e/a/ni2;)V

    iget v2, v10, Lc/d/b/a/e/a/tg2;->d:I

    iget-object v3, v6, Lc/d/b/a/e/a/qg2;->f:Lc/d/b/a/e/a/nd2;

    add-int/lit8 v2, v2, 0x1e

    move/from16 v48, v2

    .line 29
    new-instance v5, Lc/d/b/a/e/a/nd2;

    move-object/from16 v42, v5

    iget-object v7, v3, Lc/d/b/a/e/a/nd2;->b:Ljava/lang/String;

    move-object/from16 v43, v7

    iget-object v8, v3, Lc/d/b/a/e/a/nd2;->f:Ljava/lang/String;

    move-object/from16 v44, v8

    iget-object v9, v3, Lc/d/b/a/e/a/nd2;->g:Ljava/lang/String;

    move-object/from16 v45, v9

    iget-object v11, v3, Lc/d/b/a/e/a/nd2;->d:Ljava/lang/String;

    move-object/from16 v46, v11

    iget v12, v3, Lc/d/b/a/e/a/nd2;->c:I

    move/from16 v47, v12

    iget v13, v3, Lc/d/b/a/e/a/nd2;->k:I

    move/from16 v49, v13

    iget v14, v3, Lc/d/b/a/e/a/nd2;->l:I

    move/from16 v50, v14

    iget v15, v3, Lc/d/b/a/e/a/nd2;->m:F

    move/from16 v51, v15

    iget v1, v3, Lc/d/b/a/e/a/nd2;->n:I

    move/from16 v52, v1

    iget v4, v3, Lc/d/b/a/e/a/nd2;->o:F

    move/from16 v53, v4

    move-object/from16 v23, v10

    iget-object v10, v3, Lc/d/b/a/e/a/nd2;->q:[B

    move-object/from16 v54, v10

    move-object/from16 v24, v0

    iget v0, v3, Lc/d/b/a/e/a/nd2;->p:I

    move/from16 v55, v0

    move/from16 v27, v0

    iget-object v0, v3, Lc/d/b/a/e/a/nd2;->r:Lc/d/b/a/e/a/kk2;

    move-object/from16 v56, v0

    move-object/from16 v28, v0

    iget v0, v3, Lc/d/b/a/e/a/nd2;->s:I

    move/from16 v57, v0

    move/from16 v29, v0

    iget v0, v3, Lc/d/b/a/e/a/nd2;->t:I

    move/from16 v58, v0

    move/from16 v31, v0

    iget v0, v3, Lc/d/b/a/e/a/nd2;->u:I

    move/from16 v59, v0

    move/from16 v32, v0

    iget v0, v3, Lc/d/b/a/e/a/nd2;->v:I

    move/from16 v60, v0

    iget v0, v3, Lc/d/b/a/e/a/nd2;->w:I

    move/from16 v61, v0

    iget v0, v3, Lc/d/b/a/e/a/nd2;->y:I

    move/from16 v62, v0

    move/from16 v35, v0

    iget-object v0, v3, Lc/d/b/a/e/a/nd2;->z:Ljava/lang/String;

    move-object/from16 v63, v0

    move-object/from16 v36, v0

    iget v0, v3, Lc/d/b/a/e/a/nd2;->A:I

    move/from16 v64, v0

    move/from16 v38, v0

    move/from16 v37, v1

    iget-wide v0, v3, Lc/d/b/a/e/a/nd2;->x:J

    move-wide/from16 v65, v0

    move-wide/from16 v39, v0

    iget-object v0, v3, Lc/d/b/a/e/a/nd2;->i:Ljava/util/List;

    move-object/from16 v67, v0

    iget-object v0, v3, Lc/d/b/a/e/a/nd2;->j:Lc/d/b/a/e/a/ff2;

    move-object/from16 v68, v0

    iget-object v0, v3, Lc/d/b/a/e/a/nd2;->e:Lc/d/b/a/e/a/hh2;

    move-object/from16 v69, v0

    invoke-direct/range {v42 .. v69}, Lc/d/b/a/e/a/nd2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFIF[BILc/d/b/a/e/a/kk2;IIIIIILjava/lang/String;IJLjava/util/List;Lc/d/b/a/e/a/ff2;Lc/d/b/a/e/a/hh2;)V

    .line 30
    iget v0, v6, Lc/d/b/a/e/a/qg2;->b:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_83

    move-object/from16 v0, v41

    .line 31
    iget v3, v0, Lc/d/b/a/e/a/lf2;->a:I

    const/4 v1, -0x1

    move-object/from16 v20, v6

    if-eq v3, v1, :cond_81

    iget v6, v0, Lc/d/b/a/e/a/lf2;->b:I

    if-eq v6, v1, :cond_81

    const/4 v6, 0x1

    goto :goto_54

    :cond_81
    const/4 v6, 0x0

    :goto_54
    if-eqz v6, :cond_82

    .line 32
    iget v6, v0, Lc/d/b/a/e/a/lf2;->b:I

    move/from16 v61, v6

    .line 33
    new-instance v6, Lc/d/b/a/e/a/nd2;

    move-object/from16 v42, v6

    iget-object v1, v5, Lc/d/b/a/e/a/nd2;->i:Ljava/util/List;

    move-object/from16 v67, v1

    iget-object v1, v5, Lc/d/b/a/e/a/nd2;->j:Lc/d/b/a/e/a/ff2;

    move-object/from16 v68, v1

    iget-object v1, v5, Lc/d/b/a/e/a/nd2;->e:Lc/d/b/a/e/a/hh2;

    move-object/from16 v69, v1

    move-object/from16 v43, v7

    move-object/from16 v44, v8

    move-object/from16 v45, v9

    move-object/from16 v46, v11

    move/from16 v47, v12

    move/from16 v48, v2

    move/from16 v49, v13

    move/from16 v50, v14

    move/from16 v51, v15

    move/from16 v52, v37

    move/from16 v53, v4

    move-object/from16 v54, v10

    move/from16 v55, v27

    move-object/from16 v56, v28

    move/from16 v57, v29

    move/from16 v58, v31

    move/from16 v59, v32

    move/from16 v60, v3

    move/from16 v62, v35

    move-object/from16 v63, v36

    move/from16 v64, v38

    move-wide/from16 v65, v39

    invoke-direct/range {v42 .. v69}, Lc/d/b/a/e/a/nd2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIFIF[BILc/d/b/a/e/a/kk2;IIIIIILjava/lang/String;IJLjava/util/List;Lc/d/b/a/e/a/ff2;Lc/d/b/a/e/a/hh2;)V

    move-object v5, v6

    :cond_82
    move-object/from16 v2, v33

    if-eqz v33, :cond_84

    .line 34
    invoke-virtual {v5, v2}, Lc/d/b/a/e/a/nd2;->f(Lc/d/b/a/e/a/hh2;)Lc/d/b/a/e/a/nd2;

    move-result-object v5

    goto :goto_55

    :cond_83
    move-object/from16 v20, v6

    move-object/from16 v2, v33

    move-object/from16 v0, v41

    :cond_84
    :goto_55
    move-object/from16 v1, v24

    iget-object v3, v1, Lc/d/b/a/e/a/ng2;->c:Lc/d/b/a/e/a/ni2;

    invoke-virtual {v3, v5}, Lc/d/b/a/e/a/ni2;->a(Lc/d/b/a/e/a/nd2;)V

    move-object/from16 v3, v20

    iget-wide v3, v3, Lc/d/b/a/e/a/qg2;->e:J

    move-wide/from16 v5, v25

    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    move-object/from16 v7, v17

    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v10, v23

    iget-object v1, v10, Lc/d/b/a/e/a/tg2;->b:[J

    const/4 v5, 0x0

    aget-wide v8, v1, v5

    cmp-long v1, v8, v18

    if-gez v1, :cond_85

    move-wide/from16 v18, v8

    :cond_85
    :goto_56
    add-int/lit8 v9, v34, 0x1

    move-wide v5, v3

    move-object v3, v7

    move-object/from16 v1, v16

    move-wide/from16 v7, v18

    move-object v4, v0

    move-object/from16 v0, p0

    goto/16 :goto_1d

    .line 35
    :cond_86
    new-instance v0, Lc/d/b/a/e/a/qd2;

    const-string v1, "Track has no sample table size information"

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/qd2;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_87
    move-object v7, v3

    .line 36
    iput-wide v5, v0, Lc/d/b/a/e/a/og2;->n:J

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v1, v1, [Lc/d/b/a/e/a/ng2;

    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lc/d/b/a/e/a/ng2;

    iput-object v1, v0, Lc/d/b/a/e/a/og2;->m:[Lc/d/b/a/e/a/ng2;

    iget-object v1, v0, Lc/d/b/a/e/a/og2;->l:Lc/d/b/a/e/a/yh2;

    invoke-virtual {v1}, Lc/d/b/a/e/a/yh2;->p()V

    iget-object v1, v0, Lc/d/b/a/e/a/og2;->l:Lc/d/b/a/e/a/yh2;

    .line 37
    iput-object v0, v1, Lc/d/b/a/e/a/yh2;->q:Lc/d/b/a/e/a/pf2;

    iget-object v2, v1, Lc/d/b/a/e/a/yh2;->n:Landroid/os/Handler;

    iget-object v1, v1, Lc/d/b/a/e/a/yh2;->l:Ljava/lang/Runnable;

    invoke-virtual {v2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 38
    iget-object v1, v0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    invoke-virtual {v1}, Ljava/util/Stack;->clear()V

    const/4 v1, 0x2

    iput v1, v0, Lc/d/b/a/e/a/og2;->e:I

    goto/16 :goto_0

    :cond_88
    move-object/from16 v16, v1

    iget-object v1, v0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    invoke-virtual {v1}, Ljava/util/Stack;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, v0, Lc/d/b/a/e/a/og2;->d:Ljava/util/Stack;

    invoke-virtual {v1}, Ljava/util/Stack;->peek()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/zf2;

    .line 39
    iget-object v1, v1, Lc/d/b/a/e/a/zf2;->R0:Ljava/util/List;

    move-object/from16 v2, v16

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 40
    :cond_89
    iget v0, v0, Lc/d/b/a/e/a/og2;->e:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_8a

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/og2;->g()V

    :cond_8a
    return-void
.end method

.method public final zza()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
