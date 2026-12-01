.class public final Lc/d/b/a/e/a/id1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/tp1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/tp1<",
        "Lc/d/b/a/e/a/xr0;",
        "Lc/d/b/a/e/a/kd1;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/ld1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ld1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/id1;->a:Lc/d/b/a/e/a/ld1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param
    .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
    .end annotation

    check-cast p1, Lc/d/b/a/e/a/xr0;

    const-string v0, ""

    .line 1
    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string p1, "Failed to get a cache key, reverting to legacy flow."

    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/id1;->a:Lc/d/b/a/e/a/ld1;

    new-instance v0, Lc/d/b/a/e/a/kd1;

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/ld1;->a()Lc/d/b/a/e/a/ai1;

    move-result-object v1

    const/4 v2, 0x0

    .line 3
    invoke-direct {v0, v2, v1}, Lc/d/b/a/e/a/kd1;-><init>(Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/ai1;)V

    .line 4
    iput-object v0, p1, Lc/d/b/a/e/a/ld1;->e:Lc/d/b/a/e/a/kd1;

    .line 5
    iget-object p1, p0, Lc/d/b/a/e/a/id1;->a:Lc/d/b/a/e/a/ld1;

    .line 6
    iget-object p1, p1, Lc/d/b/a/e/a/ld1;->e:Lc/d/b/a/e/a/kd1;

    return-object p1
.end method
