.class public final Lc/d/b/a/f/b/a4;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/f/b/b4;

.field public final c:I

.field public final d:Ljava/lang/Throwable;

.field public final e:[B

.field public final f:Ljava/lang/String;

.field public final g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc/d/b/a/f/b/b4;ILjava/lang/Throwable;[BLjava/util/Map;Lc/d/b/a/f/b/y3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string p7, "null reference"

    .line 2
    invoke-static {p2, p7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Lc/d/b/a/f/b/a4;->b:Lc/d/b/a/f/b/b4;

    iput p3, p0, Lc/d/b/a/f/b/a4;->c:I

    iput-object p4, p0, Lc/d/b/a/f/b/a4;->d:Ljava/lang/Throwable;

    iput-object p5, p0, Lc/d/b/a/f/b/a4;->e:[B

    iput-object p1, p0, Lc/d/b/a/f/b/a4;->f:Ljava/lang/String;

    iput-object p6, p0, Lc/d/b/a/f/b/a4;->g:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/f/b/a4;->b:Lc/d/b/a/f/b/b4;

    iget-object v1, p0, Lc/d/b/a/f/b/a4;->f:Ljava/lang/String;

    iget v2, p0, Lc/d/b/a/f/b/a4;->c:I

    iget-object v3, p0, Lc/d/b/a/f/b/a4;->d:Ljava/lang/Throwable;

    iget-object v4, p0, Lc/d/b/a/f/b/a4;->e:[B

    iget-object v5, p0, Lc/d/b/a/f/b/a4;->g:Ljava/util/Map;

    invoke-interface/range {v0 .. v5}, Lc/d/b/a/f/b/b4;->a(Ljava/lang/String;ILjava/lang/Throwable;[BLjava/util/Map;)V

    return-void
.end method
