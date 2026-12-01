.class public final Lc/d/b/a/e/a/im1;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static d:Lc/d/b/a/e/a/im1;


# instance fields
.field public a:F

.field public b:Lc/d/b/a/e/a/zl1;

.field public c:Lc/d/b/a/e/a/bm1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/am1;Lc/d/b/a/e/a/yl1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput p1, p0, Lc/d/b/a/e/a/im1;->a:F

    return-void
.end method

.method public static a()Lc/d/b/a/e/a/im1;
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/im1;->d:Lc/d/b/a/e/a/im1;

    if-nez v0, :cond_0

    new-instance v0, Lc/d/b/a/e/a/yl1;

    invoke-direct {v0}, Lc/d/b/a/e/a/yl1;-><init>()V

    new-instance v1, Lc/d/b/a/e/a/am1;

    invoke-direct {v1}, Lc/d/b/a/e/a/am1;-><init>()V

    new-instance v2, Lc/d/b/a/e/a/im1;

    invoke-direct {v2, v1, v0}, Lc/d/b/a/e/a/im1;-><init>(Lc/d/b/a/e/a/am1;Lc/d/b/a/e/a/yl1;)V

    sput-object v2, Lc/d/b/a/e/a/im1;->d:Lc/d/b/a/e/a/im1;

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/im1;->d:Lc/d/b/a/e/a/im1;

    return-object v0
.end method
