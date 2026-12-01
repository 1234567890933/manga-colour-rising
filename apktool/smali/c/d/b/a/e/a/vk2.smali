.class public final Lc/d/b/a/e/a/vk2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:J

.field public final synthetic d:Lc/d/b/a/e/a/al2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/al2;IJ)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/vk2;->d:Lc/d/b/a/e/a/al2;

    iput p2, p0, Lc/d/b/a/e/a/vk2;->b:I

    iput-wide p3, p0, Lc/d/b/a/e/a/vk2;->c:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/vk2;->d:Lc/d/b/a/e/a/al2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/al2;->b:Lc/d/b/a/e/a/bl2;

    .line 2
    iget v1, p0, Lc/d/b/a/e/a/vk2;->b:I

    check-cast v0, Lc/d/b/a/e/a/yp;

    .line 3
    iget v2, v0, Lc/d/b/a/e/a/yp;->n:I

    add-int/2addr v2, v1

    iput v2, v0, Lc/d/b/a/e/a/yp;->n:I

    return-void
.end method
