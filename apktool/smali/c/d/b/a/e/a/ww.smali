.class public final Lc/d/b/a/e/a/ww;
.super Lc/d/b/a/e/a/f92;
.source ""

# interfaces
.implements Ljava/io/Closeable;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-class v0, Lc/d/b/a/e/a/ww;

    invoke-static {v0}, Lc/d/b/a/e/a/k92;->b(Ljava/lang/Class;)Lc/d/b/a/e/a/k92;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/aq;Lc/d/b/a/e/a/zv;)V
    .locals 4

    invoke-direct {p0}, Lc/d/b/a/e/a/f92;-><init>()V

    .line 1
    iget-object v0, p1, Lc/d/b/a/e/a/aq;->b:Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->limit()I

    move-result v0

    int-to-long v0, v0

    .line 2
    iput-object p1, p0, Lc/d/b/a/e/a/f92;->c:Lc/d/b/a/e/a/aq;

    invoke-virtual {p1}, Lc/d/b/a/e/a/aq;->c()J

    move-result-wide v2

    iput-wide v2, p0, Lc/d/b/a/e/a/f92;->e:J

    invoke-virtual {p1}, Lc/d/b/a/e/a/aq;->c()J

    move-result-wide v2

    add-long/2addr v2, v0

    invoke-virtual {p1, v2, v3}, Lc/d/b/a/e/a/aq;->d(J)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/aq;->c()J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/a/f92;->f:J

    iput-object p2, p0, Lc/d/b/a/e/a/f92;->b:Lc/d/b/a/e/a/zv;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 0

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/f92;->c:Lc/d/b/a/e/a/aq;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x7

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "model("

    const-string v3, ")"

    invoke-static {v2, v1, v0, v3}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
