.class public final Lc/d/b/a/e/a/u10;
.super Lc/d/b/a/e/a/d92;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ty;


# instance fields
.field public j:I

.field public k:Ljava/util/Date;

.field public l:Ljava/util/Date;

.field public m:J

.field public n:J

.field public o:D

.field public p:F

.field public q:Lc/d/b/a/e/a/l92;

.field public r:J


# direct methods
.method public constructor <init>()V
    .locals 2

    const-string v0, "mvhd"

    .line 1
    invoke-direct {p0, v0}, Lc/d/b/a/e/a/d92;-><init>(Ljava/lang/String;)V

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    iput-wide v0, p0, Lc/d/b/a/e/a/u10;->o:D

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lc/d/b/a/e/a/u10;->p:F

    sget-object v0, Lc/d/b/a/e/a/l92;->j:Lc/d/b/a/e/a/l92;

    iput-object v0, p0, Lc/d/b/a/e/a/u10;->q:Lc/d/b/a/e/a/l92;

    return-void
.end method


# virtual methods
.method public final e(Ljava/nio/ByteBuffer;)V
    .locals 23

    move-object/from16 v0, p0

    .line 1
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    move-result v1

    if-gez v1, :cond_0

    add-int/lit16 v1, v1, 0x100

    :cond_0
    iput v1, v0, Lc/d/b/a/e/a/u10;->j:I

    invoke-static/range {p1 .. p1}, Lb/v/c;->E0(Ljava/nio/ByteBuffer;)I

    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->get()B

    .line 2
    iget-boolean v1, v0, Lc/d/b/a/e/a/d92;->c:Z

    if-nez v1, :cond_1

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/d92;->f()V

    :cond_1
    iget v1, v0, Lc/d/b/a/e/a/u10;->j:I

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    .line 3
    invoke-static/range {p1 .. p1}, Lb/v/c;->b1(Ljava/nio/ByteBuffer;)J

    move-result-wide v3

    invoke-static {v3, v4}, Lc/d/b/a/e/a/wh1;->I(J)Ljava/util/Date;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/u10;->k:Ljava/util/Date;

    invoke-static/range {p1 .. p1}, Lb/v/c;->b1(Ljava/nio/ByteBuffer;)J

    move-result-wide v3

    invoke-static {v3, v4}, Lc/d/b/a/e/a/wh1;->I(J)Ljava/util/Date;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/u10;->l:Ljava/util/Date;

    invoke-static/range {p1 .. p1}, Lb/v/c;->h0(Ljava/nio/ByteBuffer;)J

    move-result-wide v3

    iput-wide v3, v0, Lc/d/b/a/e/a/u10;->m:J

    invoke-static/range {p1 .. p1}, Lb/v/c;->b1(Ljava/nio/ByteBuffer;)J

    move-result-wide v3

    goto :goto_0

    :cond_2
    invoke-static/range {p1 .. p1}, Lb/v/c;->h0(Ljava/nio/ByteBuffer;)J

    move-result-wide v3

    invoke-static {v3, v4}, Lc/d/b/a/e/a/wh1;->I(J)Ljava/util/Date;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/u10;->k:Ljava/util/Date;

    invoke-static/range {p1 .. p1}, Lb/v/c;->h0(Ljava/nio/ByteBuffer;)J

    move-result-wide v3

    invoke-static {v3, v4}, Lc/d/b/a/e/a/wh1;->I(J)Ljava/util/Date;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/u10;->l:Ljava/util/Date;

    invoke-static/range {p1 .. p1}, Lb/v/c;->h0(Ljava/nio/ByteBuffer;)J

    move-result-wide v3

    iput-wide v3, v0, Lc/d/b/a/e/a/u10;->m:J

    invoke-static/range {p1 .. p1}, Lb/v/c;->h0(Ljava/nio/ByteBuffer;)J

    move-result-wide v3

    :goto_0
    iput-wide v3, v0, Lc/d/b/a/e/a/u10;->n:J

    invoke-static/range {p1 .. p1}, Lb/v/c;->i1(Ljava/nio/ByteBuffer;)D

    move-result-wide v3

    iput-wide v3, v0, Lc/d/b/a/e/a/u10;->o:D

    const/4 v1, 0x2

    new-array v1, v1, [B

    move-object/from16 v3, p1

    invoke-virtual {v3, v1}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    const/4 v4, 0x0

    aget-byte v4, v1, v4

    shl-int/lit8 v4, v4, 0x8

    const v5, 0xff00

    and-int/2addr v4, v5

    int-to-short v4, v4

    aget-byte v1, v1, v2

    and-int/lit16 v1, v1, 0xff

    or-int/2addr v1, v4

    int-to-short v1, v1

    int-to-float v1, v1

    const/high16 v2, 0x43800000    # 256.0f

    div-float/2addr v1, v2

    iput v1, v0, Lc/d/b/a/e/a/u10;->p:F

    invoke-static/range {p1 .. p1}, Lb/v/c;->E0(Ljava/nio/ByteBuffer;)I

    invoke-static/range {p1 .. p1}, Lb/v/c;->h0(Ljava/nio/ByteBuffer;)J

    invoke-static/range {p1 .. p1}, Lb/v/c;->h0(Ljava/nio/ByteBuffer;)J

    .line 4
    invoke-static/range {p1 .. p1}, Lb/v/c;->i1(Ljava/nio/ByteBuffer;)D

    move-result-wide v5

    invoke-static/range {p1 .. p1}, Lb/v/c;->i1(Ljava/nio/ByteBuffer;)D

    move-result-wide v7

    invoke-static/range {p1 .. p1}, Lb/v/c;->l1(Ljava/nio/ByteBuffer;)D

    move-result-wide v13

    invoke-static/range {p1 .. p1}, Lb/v/c;->i1(Ljava/nio/ByteBuffer;)D

    move-result-wide v9

    invoke-static/range {p1 .. p1}, Lb/v/c;->i1(Ljava/nio/ByteBuffer;)D

    move-result-wide v11

    invoke-static/range {p1 .. p1}, Lb/v/c;->l1(Ljava/nio/ByteBuffer;)D

    move-result-wide v15

    invoke-static/range {p1 .. p1}, Lb/v/c;->i1(Ljava/nio/ByteBuffer;)D

    move-result-wide v19

    invoke-static/range {p1 .. p1}, Lb/v/c;->i1(Ljava/nio/ByteBuffer;)D

    move-result-wide v21

    invoke-static/range {p1 .. p1}, Lb/v/c;->l1(Ljava/nio/ByteBuffer;)D

    move-result-wide v17

    new-instance v1, Lc/d/b/a/e/a/l92;

    move-object v4, v1

    invoke-direct/range {v4 .. v22}, Lc/d/b/a/e/a/l92;-><init>(DDDDDDDDD)V

    .line 5
    iput-object v1, v0, Lc/d/b/a/e/a/u10;->q:Lc/d/b/a/e/a/l92;

    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    invoke-static/range {p1 .. p1}, Lb/v/c;->h0(Ljava/nio/ByteBuffer;)J

    move-result-wide v1

    iput-wide v1, v0, Lc/d/b/a/e/a/u10;->r:J

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    const-string v0, "MovieHeaderBox[creationTime="

    invoke-static {v0}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/u10;->k:Ljava/util/Date;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ";modificationTime="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/d/b/a/e/a/u10;->l:Ljava/util/Date;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ";timescale="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lc/d/b/a/e/a/u10;->m:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ";duration="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lc/d/b/a/e/a/u10;->n:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ";rate="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lc/d/b/a/e/a/u10;->o:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ";volume="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lc/d/b/a/e/a/u10;->p:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ";matrix="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/d/b/a/e/a/u10;->q:Lc/d/b/a/e/a/l92;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ";nextTrackId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lc/d/b/a/e/a/u10;->r:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
