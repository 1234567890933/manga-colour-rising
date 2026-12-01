.class public final Lb/a0/y/s/p;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a0/y/s/p$a;
    }
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Lb/a0/t;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Lb/a0/f;

.field public f:Lb/a0/f;

.field public g:J

.field public h:J

.field public i:J

.field public j:Lb/a0/d;

.field public k:I

.field public l:Lb/a0/a;

.field public m:J

.field public n:J

.field public o:J

.field public p:J

.field public q:Z

.field public r:Lb/a0/q;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkSpec"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lb/a0/y/s/p;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lb/a0/t;->b:Lb/a0/t;

    iput-object v0, p0, Lb/a0/y/s/p;->b:Lb/a0/t;

    sget-object v0, Lb/a0/f;->c:Lb/a0/f;

    iput-object v0, p0, Lb/a0/y/s/p;->e:Lb/a0/f;

    iput-object v0, p0, Lb/a0/y/s/p;->f:Lb/a0/f;

    sget-object v0, Lb/a0/d;->i:Lb/a0/d;

    iput-object v0, p0, Lb/a0/y/s/p;->j:Lb/a0/d;

    sget-object v0, Lb/a0/a;->b:Lb/a0/a;

    iput-object v0, p0, Lb/a0/y/s/p;->l:Lb/a0/a;

    const-wide/16 v0, 0x7530

    iput-wide v0, p0, Lb/a0/y/s/p;->m:J

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lb/a0/y/s/p;->p:J

    sget-object v0, Lb/a0/q;->b:Lb/a0/q;

    iput-object v0, p0, Lb/a0/y/s/p;->r:Lb/a0/q;

    iget-object v0, p1, Lb/a0/y/s/p;->a:Ljava/lang/String;

    iput-object v0, p0, Lb/a0/y/s/p;->a:Ljava/lang/String;

    iget-object v0, p1, Lb/a0/y/s/p;->c:Ljava/lang/String;

    iput-object v0, p0, Lb/a0/y/s/p;->c:Ljava/lang/String;

    iget-object v0, p1, Lb/a0/y/s/p;->b:Lb/a0/t;

    iput-object v0, p0, Lb/a0/y/s/p;->b:Lb/a0/t;

    iget-object v0, p1, Lb/a0/y/s/p;->d:Ljava/lang/String;

    iput-object v0, p0, Lb/a0/y/s/p;->d:Ljava/lang/String;

    new-instance v0, Lb/a0/f;

    iget-object v1, p1, Lb/a0/y/s/p;->e:Lb/a0/f;

    invoke-direct {v0, v1}, Lb/a0/f;-><init>(Lb/a0/f;)V

    iput-object v0, p0, Lb/a0/y/s/p;->e:Lb/a0/f;

    new-instance v0, Lb/a0/f;

    iget-object v1, p1, Lb/a0/y/s/p;->f:Lb/a0/f;

    invoke-direct {v0, v1}, Lb/a0/f;-><init>(Lb/a0/f;)V

    iput-object v0, p0, Lb/a0/y/s/p;->f:Lb/a0/f;

    iget-wide v0, p1, Lb/a0/y/s/p;->g:J

    iput-wide v0, p0, Lb/a0/y/s/p;->g:J

    iget-wide v0, p1, Lb/a0/y/s/p;->h:J

    iput-wide v0, p0, Lb/a0/y/s/p;->h:J

    iget-wide v0, p1, Lb/a0/y/s/p;->i:J

    iput-wide v0, p0, Lb/a0/y/s/p;->i:J

    new-instance v0, Lb/a0/d;

    iget-object v1, p1, Lb/a0/y/s/p;->j:Lb/a0/d;

    invoke-direct {v0, v1}, Lb/a0/d;-><init>(Lb/a0/d;)V

    iput-object v0, p0, Lb/a0/y/s/p;->j:Lb/a0/d;

    iget v0, p1, Lb/a0/y/s/p;->k:I

    iput v0, p0, Lb/a0/y/s/p;->k:I

    iget-object v0, p1, Lb/a0/y/s/p;->l:Lb/a0/a;

    iput-object v0, p0, Lb/a0/y/s/p;->l:Lb/a0/a;

    iget-wide v0, p1, Lb/a0/y/s/p;->m:J

    iput-wide v0, p0, Lb/a0/y/s/p;->m:J

    iget-wide v0, p1, Lb/a0/y/s/p;->n:J

    iput-wide v0, p0, Lb/a0/y/s/p;->n:J

    iget-wide v0, p1, Lb/a0/y/s/p;->o:J

    iput-wide v0, p0, Lb/a0/y/s/p;->o:J

    iget-wide v0, p1, Lb/a0/y/s/p;->p:J

    iput-wide v0, p0, Lb/a0/y/s/p;->p:J

    iget-boolean v0, p1, Lb/a0/y/s/p;->q:Z

    iput-boolean v0, p0, Lb/a0/y/s/p;->q:Z

    iget-object p1, p1, Lb/a0/y/s/p;->r:Lb/a0/q;

    iput-object p1, p0, Lb/a0/y/s/p;->r:Lb/a0/q;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lb/a0/t;->b:Lb/a0/t;

    iput-object v0, p0, Lb/a0/y/s/p;->b:Lb/a0/t;

    sget-object v0, Lb/a0/f;->c:Lb/a0/f;

    iput-object v0, p0, Lb/a0/y/s/p;->e:Lb/a0/f;

    iput-object v0, p0, Lb/a0/y/s/p;->f:Lb/a0/f;

    sget-object v0, Lb/a0/d;->i:Lb/a0/d;

    iput-object v0, p0, Lb/a0/y/s/p;->j:Lb/a0/d;

    sget-object v0, Lb/a0/a;->b:Lb/a0/a;

    iput-object v0, p0, Lb/a0/y/s/p;->l:Lb/a0/a;

    const-wide/16 v0, 0x7530

    iput-wide v0, p0, Lb/a0/y/s/p;->m:J

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lb/a0/y/s/p;->p:J

    sget-object v0, Lb/a0/q;->b:Lb/a0/q;

    iput-object v0, p0, Lb/a0/y/s/p;->r:Lb/a0/q;

    iput-object p1, p0, Lb/a0/y/s/p;->a:Ljava/lang/String;

    iput-object p2, p0, Lb/a0/y/s/p;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()J
    .locals 12

    .line 1
    iget-object v0, p0, Lb/a0/y/s/p;->b:Lb/a0/t;

    sget-object v1, Lb/a0/t;->b:Lb/a0/t;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v0, v1, :cond_0

    iget v0, p0, Lb/a0/y/s/p;->k:I

    if-lez v0, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    if-eqz v0, :cond_3

    .line 2
    iget-object v0, p0, Lb/a0/y/s/p;->l:Lb/a0/a;

    sget-object v1, Lb/a0/a;->c:Lb/a0/a;

    if-ne v0, v1, :cond_1

    move v2, v3

    :cond_1
    iget-wide v0, p0, Lb/a0/y/s/p;->m:J

    if-eqz v2, :cond_2

    iget v2, p0, Lb/a0/y/s/p;->k:I

    int-to-long v2, v2

    mul-long/2addr v0, v2

    goto :goto_1

    :cond_2
    long-to-float v0, v0

    iget v1, p0, Lb/a0/y/s/p;->k:I

    sub-int/2addr v1, v3

    invoke-static {v0, v1}, Ljava/lang/Math;->scalb(FI)F

    move-result v0

    float-to-long v0, v0

    :goto_1
    iget-wide v2, p0, Lb/a0/y/s/p;->n:J

    const-wide/32 v4, 0x112a880

    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    :goto_2
    add-long/2addr v0, v2

    return-wide v0

    :cond_3
    invoke-virtual {p0}, Lb/a0/y/s/p;->c()Z

    move-result v0

    const-wide/16 v4, 0x0

    if-eqz v0, :cond_9

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v6, p0, Lb/a0/y/s/p;->n:J

    cmp-long v8, v6, v4

    if-nez v8, :cond_4

    iget-wide v6, p0, Lb/a0/y/s/p;->g:J

    add-long/2addr v6, v0

    :cond_4
    iget-wide v0, p0, Lb/a0/y/s/p;->i:J

    iget-wide v9, p0, Lb/a0/y/s/p;->h:J

    cmp-long v11, v0, v9

    if-eqz v11, :cond_5

    move v2, v3

    :cond_5
    if-eqz v2, :cond_7

    if-nez v8, :cond_6

    const-wide/16 v2, -0x1

    mul-long v4, v0, v2

    :cond_6
    add-long/2addr v6, v9

    add-long/2addr v6, v4

    return-wide v6

    :cond_7
    if-nez v8, :cond_8

    goto :goto_3

    :cond_8
    move-wide v4, v9

    :goto_3
    add-long/2addr v6, v4

    return-wide v6

    :cond_9
    iget-wide v0, p0, Lb/a0/y/s/p;->n:J

    cmp-long v2, v0, v4

    if-nez v2, :cond_a

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    :cond_a
    iget-wide v2, p0, Lb/a0/y/s/p;->g:J

    goto :goto_2
.end method

.method public b()Z
    .locals 2

    sget-object v0, Lb/a0/d;->i:Lb/a0/d;

    iget-object v1, p0, Lb/a0/y/s/p;->j:Lb/a0/d;

    invoke-virtual {v0, v1}, Lb/a0/d;->equals(Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public c()Z
    .locals 4

    iget-wide v0, p0, Lb/a0/y/s/p;->h:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_15

    const-class v2, Lb/a0/y/s/p;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    if-eq v2, v3, :cond_1

    goto/16 :goto_2

    :cond_1
    check-cast p1, Lb/a0/y/s/p;

    iget-wide v2, p0, Lb/a0/y/s/p;->g:J

    iget-wide v4, p1, Lb/a0/y/s/p;->g:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_2

    return v1

    :cond_2
    iget-wide v2, p0, Lb/a0/y/s/p;->h:J

    iget-wide v4, p1, Lb/a0/y/s/p;->h:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_3

    return v1

    :cond_3
    iget-wide v2, p0, Lb/a0/y/s/p;->i:J

    iget-wide v4, p1, Lb/a0/y/s/p;->i:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_4

    return v1

    :cond_4
    iget v2, p0, Lb/a0/y/s/p;->k:I

    iget v3, p1, Lb/a0/y/s/p;->k:I

    if-eq v2, v3, :cond_5

    return v1

    :cond_5
    iget-wide v2, p0, Lb/a0/y/s/p;->m:J

    iget-wide v4, p1, Lb/a0/y/s/p;->m:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_6

    return v1

    :cond_6
    iget-wide v2, p0, Lb/a0/y/s/p;->n:J

    iget-wide v4, p1, Lb/a0/y/s/p;->n:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_7

    return v1

    :cond_7
    iget-wide v2, p0, Lb/a0/y/s/p;->o:J

    iget-wide v4, p1, Lb/a0/y/s/p;->o:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_8

    return v1

    :cond_8
    iget-wide v2, p0, Lb/a0/y/s/p;->p:J

    iget-wide v4, p1, Lb/a0/y/s/p;->p:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_9

    return v1

    :cond_9
    iget-boolean v2, p0, Lb/a0/y/s/p;->q:Z

    iget-boolean v3, p1, Lb/a0/y/s/p;->q:Z

    if-eq v2, v3, :cond_a

    return v1

    :cond_a
    iget-object v2, p0, Lb/a0/y/s/p;->a:Ljava/lang/String;

    iget-object v3, p1, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b

    return v1

    :cond_b
    iget-object v2, p0, Lb/a0/y/s/p;->b:Lb/a0/t;

    iget-object v3, p1, Lb/a0/y/s/p;->b:Lb/a0/t;

    if-eq v2, v3, :cond_c

    return v1

    :cond_c
    iget-object v2, p0, Lb/a0/y/s/p;->c:Ljava/lang/String;

    iget-object v3, p1, Lb/a0/y/s/p;->c:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    return v1

    :cond_d
    iget-object v2, p0, Lb/a0/y/s/p;->d:Ljava/lang/String;

    if-eqz v2, :cond_e

    iget-object v3, p1, Lb/a0/y/s/p;->d:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    goto :goto_0

    :cond_e
    iget-object v2, p1, Lb/a0/y/s/p;->d:Ljava/lang/String;

    if-eqz v2, :cond_f

    :goto_0
    return v1

    :cond_f
    iget-object v2, p0, Lb/a0/y/s/p;->e:Lb/a0/f;

    iget-object v3, p1, Lb/a0/y/s/p;->e:Lb/a0/f;

    invoke-virtual {v2, v3}, Lb/a0/f;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    return v1

    :cond_10
    iget-object v2, p0, Lb/a0/y/s/p;->f:Lb/a0/f;

    iget-object v3, p1, Lb/a0/y/s/p;->f:Lb/a0/f;

    invoke-virtual {v2, v3}, Lb/a0/f;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    return v1

    :cond_11
    iget-object v2, p0, Lb/a0/y/s/p;->j:Lb/a0/d;

    iget-object v3, p1, Lb/a0/y/s/p;->j:Lb/a0/d;

    invoke-virtual {v2, v3}, Lb/a0/d;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_12

    return v1

    :cond_12
    iget-object v2, p0, Lb/a0/y/s/p;->l:Lb/a0/a;

    iget-object v3, p1, Lb/a0/y/s/p;->l:Lb/a0/a;

    if-eq v2, v3, :cond_13

    return v1

    :cond_13
    iget-object v2, p0, Lb/a0/y/s/p;->r:Lb/a0/q;

    iget-object p1, p1, Lb/a0/y/s/p;->r:Lb/a0/q;

    if-ne v2, p1, :cond_14

    goto :goto_1

    :cond_14
    move v0, v1

    :goto_1
    return v0

    :cond_15
    :goto_2
    return v1
.end method

.method public hashCode()I
    .locals 6

    iget-object v0, p0, Lb/a0/y/s/p;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lb/a0/y/s/p;->b:Lb/a0/t;

    invoke-virtual {v1}, Ljava/lang/Enum;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lb/a0/y/s/p;->c:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lb/a0/y/s/p;->d:Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lb/a0/y/s/p;->e:Lb/a0/f;

    invoke-virtual {v1}, Lb/a0/f;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lb/a0/y/s/p;->f:Lb/a0/f;

    invoke-virtual {v0}, Lb/a0/f;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lb/a0/y/s/p;->g:J

    const/16 v3, 0x20

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lb/a0/y/s/p;->h:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lb/a0/y/s/p;->i:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lb/a0/y/s/p;->j:Lb/a0/d;

    invoke-virtual {v1}, Lb/a0/d;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, Lb/a0/y/s/p;->k:I

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lb/a0/y/s/p;->l:Lb/a0/a;

    invoke-virtual {v0}, Ljava/lang/Enum;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lb/a0/y/s/p;->m:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lb/a0/y/s/p;->n:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lb/a0/y/s/p;->o:J

    ushr-long v4, v1, v3

    xor-long/2addr v1, v4

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lb/a0/y/s/p;->p:J

    ushr-long v3, v1, v3

    xor-long/2addr v1, v3

    long-to-int v1, v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lb/a0/y/s/p;->q:Z

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lb/a0/y/s/p;->r:Lb/a0/q;

    invoke-virtual {v1}, Ljava/lang/Enum;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    const-string v0, "{WorkSpec: "

    invoke-static {v0}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lb/a0/y/s/p;->a:Ljava/lang/String;

    const-string v2, "}"

    invoke-static {v0, v1, v2}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
